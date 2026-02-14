import api from './api';
import type { BlindBox, BlindBoxRequest } from '../type';


export const blindBoxService = {
    getAll: async (): Promise<BlindBox[]> => {
        const response = await api.get<BlindBox[]>('/blindboxes/list');
        return response.data;
    },

    create: async (data: BlindBoxRequest): Promise<BlindBox> => {
        const response = await api.post<BlindBox>('/blindboxes', data);
        return response.data;
    },
    
    delete: async (id: number): Promise<void> => {
        await api.delete(`/blindboxes/${id}`);
    },
};