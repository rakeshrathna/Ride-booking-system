import axios from 'axios';
import type { Rider, Driver, DriverEarnings, Ride } from '../types';

const API_BASE = 'http://localhost:8080/api';

export const api = {
  // Riders
  createRider: (rider: Rider) => axios.post<Rider>(`${API_BASE}/riders`, rider),
  getRiders: () => axios.get<Rider[]>(`${API_BASE}/riders`),

  // Drivers
  createDriver: (driver: Driver) => axios.post<Driver>(`${API_BASE}/drivers`, driver),
  getDrivers: () => axios.get<Driver[]>(`${API_BASE}/drivers`),
  updateDriverStatus: (id: number, status: string) => 
    axios.patch<Driver>(`${API_BASE}/drivers/${id}?status=${status}`),
  getDriverEarnings: () => axios.get<DriverEarnings[]>(`${API_BASE}/drivers/earnings`),

  // Rides
  requestRide: (ride: { riderId: number; distance: number }) => 
    axios.post<Ride>(`${API_BASE}/rides`, ride),
  getRides: () => axios.get<Ride[]>(`${API_BASE}/rides`),
  updateRideStatus: (id: number, status: string) => 
    axios.patch<Ride>(`${API_BASE}/rides/${id}?status=${status}`),
  cancelRide: (id: number) => 
    axios.patch<Ride>(`${API_BASE}/rides/cancel/${id}`),
};