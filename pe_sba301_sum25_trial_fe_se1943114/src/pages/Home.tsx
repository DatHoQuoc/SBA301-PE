import React from 'react';
import { Container, Card } from 'react-bootstrap';

export const Home: React.FC = () => {
  return (
    <Container className="mt-5">
      <Card>
        <Card.Body>
          <Card.Title>Welcome to Blind Boxes Management System</Card.Title>
          <Card.Text>
            This system allows you to manage blind box collectibles. Use the navigation menu to access different features.
          </Card.Text>
        </Card.Body>
      </Card>
    </Container>
  );
};