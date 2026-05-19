import { useState } from 'react';
import { api } from './services/api';
import type { Rider, Driver, DriverEarnings, Ride } from './types';
import './App.css';

function App() {
  const [activeTab, setActiveTab] = useState<'riders' | 'drivers' | 'rides' | 'earnings'>('riders');
  const [riders, setRiders] = useState<Rider[]>([]);
  const [drivers, setDrivers] = useState<Driver[]>([]);
  const [rides, setRides] = useState<Ride[]>([]);
  const [earnings, setEarnings] = useState<DriverEarnings[]>([]);
  const [loading, setLoading] = useState(false);
  const [message, setMessage] = useState('');

  const [riderForm, setRiderForm] = useState<Rider>({ name: '', phone: '', city: '', location: '' });
  const [driverForm, setDriverForm] = useState<Driver>({ name: '', vehicleNumber: '', city: '' });
  const [rideForm, setRideForm] = useState({ riderId: 0, distance: 0 });

  const loadData = async () => {
    try {
      const [ridersRes, driversRes, ridesRes, earningsRes] = await Promise.all([
        api.getRiders(),
        api.getDrivers(),
        api.getRides(),
        api.getDriverEarnings()
      ]);
      setRiders(ridersRes.data);
      setDrivers(driversRes.data);
      setRides(ridesRes.data);
      setEarnings(earningsRes.data);
    } catch (error) {
      console.error(error);
    }
  };

  const handleCreateRider = async () => {
    try {
      await api.createRider(riderForm);
      setMessage('Rider created successfully');
      setRiderForm({ name: '', phone: '', city: '', location: '' });
      loadData();
    } catch (error: any) {
      setMessage(error.response?.data || 'Error creating rider');
    }
  };

  const handleCreateDriver = async () => {
    try {
      await api.createDriver(driverForm);
      setMessage('Driver created successfully');
      setDriverForm({ name: '', vehicleNumber: '', city: '' });
      loadData();
    } catch (error: any) {
      setMessage(error.response?.data || 'Error creating driver');
    }
  };

  const handleRequestRide = async () => {
    setLoading(true);
    try {
      await api.requestRide(rideForm);
      setMessage('Ride requested successfully');
      setRideForm({ riderId: 0, distance: 0 });
      loadData();
    } catch (error: any) {
      setMessage(error.response?.data || 'No available driver');
    } finally {
      setLoading(false);
    }
  };

  const handleUpdateRideStatus = async (rideId: number, status: string) => {
    try {
      await api.updateRideStatus(rideId, status);
      setMessage(`Ride status updated to ${status}`);
      loadData();
    } catch (error: any) {
      setMessage(error.response?.data || 'Error updating ride status');
    }
  };

  const handleCancelRide = async (rideId: number) => {
    try {
      await api.cancelRide(rideId);
      setMessage('Ride cancelled');
      loadData();
    } catch (error: any) {
      setMessage(error.response?.data || 'Error cancelling ride');
    }
  };

  const handleUpdateDriverStatus = async (driverId: number, status: string) => {
    try {
      await api.updateDriverStatus(driverId, status);
      setMessage(`Driver status updated to ${status}`);
      loadData();
    } catch (error: any) {
      setMessage(error.response?.data || 'Error updating driver status');
    }
  };

  return (
    <div className="App">
      <h1>Rider-Driver System</h1>
      
      {message && <div className="message">{message}</div>}
      
      <div className="tabs">
        <button onClick={() => { setActiveTab('riders'); loadData(); }}>Riders</button>
        <button onClick={() => { setActiveTab('drivers'); loadData(); }}>Drivers</button>
        <button onClick={() => { setActiveTab('rides'); loadData(); }}>Rides</button>
        <button onClick={() => { setActiveTab('earnings'); loadData(); }}>Earnings</button>
      </div>

      {activeTab === 'riders' && (
        <div className="section">
          <h2>Create Rider</h2>
          <div className="form">
            <input placeholder="Name" value={riderForm.name} onChange={e => setRiderForm({...riderForm, name: e.target.value})} />
            <input placeholder="Phone" value={riderForm.phone} onChange={e => setRiderForm({...riderForm, phone: e.target.value})} />
            <input placeholder="City" value={riderForm.city} onChange={e => setRiderForm({...riderForm, city: e.target.value})} />
            <input placeholder="Location" value={riderForm.location} onChange={e => setRiderForm({...riderForm, location: e.target.value})} />
            <button onClick={handleCreateRider}>Create Rider</button>
          </div>
          <h3>Riders List</h3>
          <ul>
            {riders.map(r => <li key={r.id}>{r.name} - {r.city}</li>)}
          </ul>
        </div>
      )}

      {activeTab === 'drivers' && (
        <div className="section">
          <h2>Create Driver</h2>
          <div className="form">
            <input placeholder="Name" value={driverForm.name} onChange={e => setDriverForm({...driverForm, name: e.target.value})} />
            <input placeholder="Vehicle Number" value={driverForm.vehicleNumber} onChange={e => setDriverForm({...driverForm, vehicleNumber: e.target.value})} />
            <input placeholder="City" value={driverForm.city} onChange={e => setDriverForm({...driverForm, city: e.target.value})} />
            <button onClick={handleCreateDriver}>Create Driver</button>
          </div>
          <h3>Drivers List</h3>
          <ul>
            {drivers.map(d => (
              <li key={d.id}>
                {d.name} - {d.availabilityStatus}
                <button onClick={() => handleUpdateDriverStatus(d.id!, 'AVAILABLE')}>Avail</button>
                <button onClick={() => handleUpdateDriverStatus(d.id!, 'BUSY')}>Busy</button>
              </li>
            ))}
          </ul>
        </div>
      )}

      {activeTab === 'rides' && (
        <div className="section">
          <h2>Request Ride</h2>
          <div className="form">
            <input type="number" placeholder="Rider ID" value={rideForm.riderId || ''} onChange={e => setRideForm({...rideForm, riderId: +e.target.value})} />
            <input type="number" placeholder="Distance" value={rideForm.distance || ''} onChange={e => setRideForm({...rideForm, distance: +e.target.value})} />
            <button onClick={handleRequestRide} disabled={loading}>Request Ride</button>
          </div>
          <h3>Rides List</h3>
          <ul>
            {rides.map(r => (
              <li key={r.id}>
                {r.status} - Fare: ${r.fare?.toFixed(2)} - Driver: {r.driverId}
                {r.status === 'Requested' && <button onClick={() => handleUpdateRideStatus(r.id!, 'Accepted')}>Accept</button>}
                {r.status === 'Accepted' && <button onClick={() => handleUpdateRideStatus(r.id!, 'Ongoing')}>Start</button>}
                {r.status === 'Ongoing' && <button onClick={() => handleUpdateRideStatus(r.id!, 'Completed')}>Complete</button>}
                {r.status !== 'Completed' && r.status !== 'Ongoing' && <button onClick={() => handleCancelRide(r.id!)}>Cancel</button>}
              </li>
            ))}
          </ul>
        </div>
      )}

      {activeTab === 'earnings' && (
        <div className="section">
          <h2>Driver Earnings</h2>
          <table>
            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Total Earnings</th>
              </tr>
            </thead>
            <tbody>
              {earnings.map(e => (
                <tr key={e.id}>
                  <td>{e.id}</td>
                  <td>{e.name}</td>
                  <td>${e.totalEarnings.toFixed(2)}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      )}
    </div>
  );
}

export default App;