import React, { useState, useActionState, useEffect, useRef } from 'react';
import { Modal, Button, Form, Alert } from 'react-bootstrap';
import { useAuth } from '../../contexts';

interface LoginDialogProps {
  show: boolean;
  onHide: () => void;
}

interface FormState {
  success: boolean;
}

export const LoginnDialog: React.FC<LoginDialogProps> = ({ show, onHide }) => {
  const [error, setError] = useState('');
  const { login } = useAuth();
  const formRef = useRef<HTMLFormElement>(null);

  const handleSubmit = async (prevState: FormState, formData: FormData): Promise<FormState> => {
    setError('');

    const email = formData.get('email') as string;
    const password = formData.get('password') as string;

    try {
      await login({ email, password });
      onHide();
      return { success: true };
    } catch (err) {
      if (err instanceof Error) {
        setError(err.message);
      } else {
        setError('Login failed. Please check your credentials.');
      }
      return { success: false };
    }
  };

  const [state, formAction, isPending] = useActionState(handleSubmit, { success: false });

  useEffect(() => {
    if (state.success && formRef.current) {
      formRef.current.reset();
    }
  }, [state.success]);

  return (
    <Modal show={show} onHide={onHide} centered>
      <Modal.Header closeButton>
        <Modal.Title>Login to Blind Boxes Management System</Modal.Title>
      </Modal.Header>
      <Modal.Body>
        {error && <Alert variant="danger">{error}</Alert>}
        <Form action={formAction} ref={formRef}>
          <Form.Group className="mb-3">
            <Form.Label>Email</Form.Label>
            <Form.Control
              type="email"
              name="email"
              placeholder="Enter email"
              required
            />
          </Form.Group>

          <Form.Group className="mb-3">
            <Form.Label>Password</Form.Label>
            <Form.Control
              type="password"
              name="password"
              placeholder="Enter password"
              required
            />
          </Form.Group>

          <Button variant="primary" type="submit" className="w-100" disabled={isPending}>
            {isPending ? 'Logging in...' : 'Login'}
          </Button>
        </Form>
      </Modal.Body>
    </Modal>
  );
};