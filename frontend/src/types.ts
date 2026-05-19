export interface Rider {
  id?: number;
  name: string;
  phone: string;
  city: string;
  location: string;
}

export interface Driver {
  id?: number;
  name: string;
  vehicleNumber: string;
  city: string;
  availabilityStatus?: string;
}

export interface DriverEarnings {
  id: number;
  name: string;
  totalEarnings: number;
}

export interface Ride {
  id?: number;
  riderId: number;
  driverId?: number;
  distance: number;
  fare?: number;
  status?: string;
}