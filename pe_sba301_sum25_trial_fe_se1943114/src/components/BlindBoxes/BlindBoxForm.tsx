import React, { useState, useActionState, useEffect, useRef } from 'react';
import { Form, Button, Card, Alert } from 'react-bootstrap';
import type { BlindBoxRequest } from '../../type';

interface BlindBoxFormProps {
  onSubmit: (data: BlindBoxRequest) => Promise<void>;
  categories: { categoryID: number; categoryName: string }[];
}

interface FormState {
  success: boolean;
  errors: string[];
}

export const BlindBoxForm: React.FC<BlindBoxFormProps> = ({ onSubmit, categories }) => {
  const [errors, setErrors] = useState<string[]>([]);
  const formRef = useRef<HTMLFormElement>(null);

  const validate = (formData: FormData): { isValid: boolean; errors: string[] } => {
    const newErrors: string[] = [];
    
    const name = formData.get('name') as string;
    const categoryID = parseInt(formData.get('categoryID') as string);
    const rarity = formData.get('rarity') as string;
    const price = parseFloat(formData.get('price') as string);
    const stock = parseInt(formData.get('stock') as string);

    if (!name || name.length <= 10) {
      newErrors.push('Name must be greater than 10 characters');
    }
    if (!categoryID || categoryID === 0) {
      newErrors.push('Category is required');
    }
    if (!rarity) {
      newErrors.push('Rarity is required');
    }
    if (!price || price <= 0) {
      newErrors.push('Price is required and must be greater than 0');
    }
    if (!stock || stock < 1 || stock > 100) {
      newErrors.push('Stock must be between 1 and 100');
    }

    return { isValid: newErrors.length === 0, errors: newErrors };
  };

  const handleSubmit = async (prevState: FormState, formData: FormData): Promise<FormState> => {
    const validation = validate(formData);
    
    if (!validation.isValid) {
      setErrors(validation.errors);
      return { success: false, errors: validation.errors };
    }

    const requestData: BlindBoxRequest = {
      name: formData.get('name') as string,
      categoryID: parseInt(formData.get('categoryID') as string),
      rarity: formData.get('rarity') as string,
      price: parseFloat(formData.get('price') as string),
      stock: parseInt(formData.get('stock') as string),
    };

    try {
      await onSubmit(requestData);
      setErrors([]);
      return { success: true, errors: [] };
    } catch (error) {
      const errorMessage = error instanceof Error 
        ? error.message 
        : 'Failed to create blind box';
      setErrors([errorMessage]);
      return { success: false, errors: [errorMessage] };
    }
  };

  const [state, formAction, isPending] = useActionState(handleSubmit, { 
    success: false, 
    errors: [] 
  });

  useEffect(() => {
    if (state.success && formRef.current) {
      formRef.current.reset();
    }
  }, [state.success]);

  return (
    <Card className="mb-4">
      <Card.Body>
        <Card.Title>Create New Blind Box</Card.Title>
        {errors.length > 0 && (
          <Alert variant="danger">
            <ul className="mb-0">
              {errors.map((error, index) => (
                <li key={index}>{error}</li>
              ))}
            </ul>
          </Alert>
        )}
        <Form action={formAction} ref={formRef}>
          <Form.Group className="mb-3">
            <Form.Label>Name</Form.Label>
            <Form.Control
              type="text"
              name="name"
              placeholder="Enter blind box name (more than 10 characters)"
            />
          </Form.Group>

          <Form.Group className="mb-3">
            <Form.Label>Category</Form.Label>
            <Form.Select name="categoryID" defaultValue={0}>
              <option value={0}>Select a category</option>
              {categories.map((cat) => (
                <option key={cat.categoryID} value={cat.categoryID}>
                  {cat.categoryName}
                </option>
              ))}
            </Form.Select>
          </Form.Group>

          <Form.Group className="mb-3">
            <Form.Label>Rarity</Form.Label>
            <Form.Control
              type="text"
              name="rarity"
              placeholder="e.g., Common, Rare, Epic"
            />
          </Form.Group>

          <Form.Group className="mb-3">
            <Form.Label>Price</Form.Label>
            <Form.Control
              type="number"
              name="price"
              step="0.01"
              placeholder="Enter price"
            />
          </Form.Group>

          <Form.Group className="mb-3">
            <Form.Label>Stock (1-100)</Form.Label>
            <Form.Control
              type="number"
              name="stock"
              defaultValue={1}
              min="1"
              max="100"
              placeholder="Enter stock quantity"
            />
          </Form.Group>

          <Button variant="primary" type="submit" disabled={isPending}>
            {isPending ? 'Creating...' : 'Create Blind Box'}
          </Button>
        </Form>
      </Card.Body>
    </Card>
  );
};