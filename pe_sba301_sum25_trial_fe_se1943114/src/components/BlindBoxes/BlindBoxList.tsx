import React, { useState, useEffect } from 'react';
import { Container, Alert, Spinner } from 'react-bootstrap';
import type { BlindBox, BlindBoxRequest } from '../../type';
import { blindBoxService } from '../../services';
import { useAuth } from '../../contexts';
import { BlindBoxItem } from './BlindBoxItem';
import { BlindBoxForm } from './BlindBoxForm';
import { DeleteConfirmation } from './DeleteConfirmation';
import axios from 'axios';

interface Category {
  categoryID: number;
  categoryName: string;
}

export const BlindBoxList: React.FC = () => {
  const [blindBoxes, setBlindBoxes] = useState<BlindBox[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [showDeleteModal, setShowDeleteModal] = useState(false);
  const [selectedBox, setSelectedBox] = useState<BlindBox | null>(null);
  const { isAdmin } = useAuth();

  const categories: Category[] = Array.from(
    new Set(blindBoxes.map((box) => ({ categoryID: box.categoryID, categoryName: box.categoryName })))
  ).filter((cat, index, self) => 
    index === self.findIndex((c) => c.categoryID === cat.categoryID)
  );

  const fetchBlindBoxes = async () => {
    try {
      setLoading(true);
      const data = await blindBoxService.getAll();
      setBlindBoxes(data);
      setError('');
    } catch (err) {
      if (axios.isAxiosError(err)) {
        setError(err.response?.data?.message || 'Failed to fetch blind boxes');
      } else if (err instanceof Error) {
        setError(err.message);
      } else {
        setError('Failed to fetch blind boxes');
      }
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    fetchBlindBoxes();
  }, []);

  const handleDelete = (id: number) => {
    const box = blindBoxes.find((b) => b.blindBoxID === id);
    if (box) {
      setSelectedBox(box);
      setShowDeleteModal(true);
    }
  };

  const confirmDelete = async () => {
    if (!selectedBox) return;

    try {
      await blindBoxService.delete(selectedBox.blindBoxID);
      setBlindBoxes((prev) => prev.filter((box) => box.blindBoxID !== selectedBox.blindBoxID));
      setShowDeleteModal(false);
      setSelectedBox(null);
    } catch (err) {
      if (axios.isAxiosError(err)) {
        setError(err.response?.data?.message || 'Failed to delete blind box');
      } else if (err instanceof Error) {
        setError(err.message);
      } else {
        setError('Failed to delete blind box');
      }
      setShowDeleteModal(false);
    }
  };

  const handleCreate = async (data: BlindBoxRequest) => {
      await blindBoxService.create(data);
      await fetchBlindBoxes();
  };

  if (loading) {
    return (
      <Container className="text-center mt-5">
        <Spinner animation="border" role="status">
          <span className="visually-hidden">Loading...</span>
        </Spinner>
      </Container>
    );
  }

  return (
    <Container className="mt-4">
      <h2 className="mb-4">Blind Boxes Management</h2>

      {error && <Alert variant="danger">{error}</Alert>}

      {isAdmin && <BlindBoxForm onSubmit={handleCreate} categories={categories} />}

      <div>
        {blindBoxes.map((box) => (
          <BlindBoxItem
            key={box.blindBoxID}
            blindBox={box}
            onDelete={isAdmin ? handleDelete : undefined}
            isAdmin={isAdmin}
          />
        ))}
      </div>

      {selectedBox && (
        <DeleteConfirmation
          show={showDeleteModal}
          onHide={() => setShowDeleteModal(false)}
          onConfirm={confirmDelete}
          itemName={selectedBox.name}
        />
      )}
    </Container>
  );
};