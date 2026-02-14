import React from 'react';
import { Card, Button, Badge } from 'react-bootstrap';
import type { BlindBox } from '../../type';
import { formatPrice, formatDate } from '../../utils/helpers';

interface BlindBoxItemProps {
  blindBox: BlindBox;
  onDelete?: (id: number) => void;
  isAdmin: boolean;
}

export const BlindBoxItem: React.FC<BlindBoxItemProps> = ({ blindBox, onDelete, isAdmin }) => {
  return (
    <Card className="mb-3">
      <Card.Body>
        <div className="d-flex justify-content-between align-items-start">
          <div>
            <Card.Title>{blindBox.name}</Card.Title>
            <Card.Subtitle className="mb-2 text-muted">
              Category: {blindBox.categoryName}
            </Card.Subtitle>
            <div className="mb-2">
              <Badge bg="info" className="me-2">
                {blindBox.rarity}
              </Badge>
              <Badge bg="success">{formatPrice(blindBox.price)}</Badge>
            </div>
            <Card.Text>
              <small className="text-muted">
                Release Date: {formatDate(blindBox.releaseDate)} | Stock: {blindBox.stock}
              </small>
            </Card.Text>
          </div>
          {isAdmin && onDelete && (
            <Button
              variant="danger"
              size="sm"
              onClick={() => onDelete(blindBox.blindBoxID)}
            >
              Delete
            </Button>
          )}
        </div>
      </Card.Body>
    </Card>
  );
};