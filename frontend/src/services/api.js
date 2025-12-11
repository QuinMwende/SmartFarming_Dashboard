import axios from 'axios';

const API_BASE_URL = 'http://localhost:8080/api';

const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Farm endpoints
export const fetchFarms = () => api.get('/farms');
export const fetchFarmById = (id) => api.get(`/farms/${id}`);

// Sensor endpoints
export const fetchSensors = () => api.get('/sensors');
export const fetchSensorReadings = (sensorId, days = 1) => 
  api.get(`/sensors/${sensorId}/readings?days=${days}`);

export default api;
