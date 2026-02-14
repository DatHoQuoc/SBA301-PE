export interface BlindBox {
  blindBoxID: number;
  name: string;
  categoryID: number;
  categoryName: string;
  rarity: string;
  price: number;
  releaseDate: string;
  stock: number;
}

export interface BlindBoxRequest {
  name: string;
  categoryID: number;
  rarity: string;
  price: number;
  stock: number;
}