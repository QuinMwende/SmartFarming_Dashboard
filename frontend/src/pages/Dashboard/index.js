import React, { useState, useEffect } from 'react';
import { Box, Grid, Paper, Typography, Card, CardContent, Alert, AlertTitle } from '@mui/material';
import { Line, Bar } from 'react-chartjs-2';
import {
  Chart as ChartJS,
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
  Title,
  Tooltip,
  Legend,
  TimeScale,
} from 'chart.js';
import 'chartjs-adapter-date-fns';
import { fetchSensors, fetchSensorReadings } from '../../services/api';

// Register ChartJS components
ChartJS.register(
  CategoryScale,
  LinearScale,
  PointElement,
  LineElement,
  BarElement,
  Title,
  Tooltip,
  Legend,
  TimeScale
);

const Dashboard = () => {
  const [sensors, setSensors] = useState([]);
  const [alerts, setAlerts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);

  // Mock data for demonstration
  const mockSensors = [
    { id: 1, name: 'Soil Moisture', type: 'moisture', unit: '%', min: 0, max: 100 },
    { id: 2, name: 'Temperature', type: 'temperature', unit: '°C', min: -10, max: 50 },
    { id: 3, name: 'Humidity', type: 'humidity', unit: '%', min: 0, max: 100 },
  ];

  // Mock alerts
  const mockAlerts = [
    { id: 1, message: 'High temperature detected in Farm A', severity: 'warning', timestamp: '2025-12-12T10:30:00' },
    { id: 2, message: 'Low soil moisture in Field 3', severity: 'error', timestamp: '2025-12-12T09:15:00' },
  ];

  useEffect(() => {
    const loadData = async () => {
      try {
        // In a real app, you would fetch this from the API
        // const sensorsData = await fetchSensors();
        // setSensors(sensorsData.data);
        
        // For now, use mock data
        setSensors(mockSensors);
        setAlerts(mockAlerts);
        
        // Generate mock chart data for each sensor
        const sensorsWithData = mockSensors.map(sensor => ({
          ...sensor,
          data: generateMockSensorData(sensor, 24) // Last 24 hours
        }));
        
        setSensors(sensorsWithData);
      } catch (err) {
        console.error('Error loading dashboard data:', err);
        setError('Failed to load dashboard data');
      } finally {
        setLoading(false);
      }
    };

    loadData();
  }, []);

  // Generate mock sensor data
  const generateMockSensorData = (sensor, hours) => {
    const data = [];
    const now = new Date();
    
    for (let i = hours; i >= 0; i--) {
      const timestamp = new Date(now.getTime() - i * 60 * 60 * 1000);
      let value;
      
      // Generate different patterns based on sensor type
      switch(sensor.type) {
        case 'temperature':
          // Daily temperature pattern
          value = 20 + 10 * Math.sin((i / 24) * Math.PI * 2) + (Math.random() * 4 - 2);
          break;
        case 'humidity':
          // Humidity pattern
          value = 50 + 30 * Math.sin((i / 12) * Math.PI) + (Math.random() * 5 - 2.5);
          break;
        case 'moisture':
          // Soil moisture pattern (decreases during day, increases at night)
          const hour = timestamp.getHours();
          const isDay = hour > 6 && hour < 20;
          value = isDay 
            ? 60 - (hour - 6) * 2 + (Math.random() * 5 - 2.5)
            : 30 + (hour - 20) * 3 + (Math.random() * 5 - 2.5);
          break;
        default:
          value = Math.random() * (sensor.max - sensor.min) + sensor.min;
      }
      
      // Ensure value stays within sensor range
      value = Math.max(sensor.min, Math.min(sensor.max, value));
      
      data.push({
        timestamp: timestamp.toISOString(),
        value: parseFloat(value.toFixed(2)),
        sensorId: sensor.id
      });
    }
    
    return data;
  };

  // Prepare chart data for a sensor
  const getChartData = (sensor) => {
    if (!sensor.data) return { labels: [], datasets: [] };
    
    const labels = sensor.data.map(reading => 
      new Date(reading.timestamp).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' })
    );
    
    const data = sensor.data.map(reading => reading.value);
    
    // Define colors based on sensor type
    const getChartColors = (type) => {
      switch(type) {
        case 'temperature': return { border: 'rgb(255, 99, 132)', background: 'rgba(255, 99, 132, 0.5)' };
        case 'humidity': return { border: 'rgb(54, 162, 235)', background: 'rgba(54, 162, 235, 0.5)' };
        case 'moisture': return { border: 'rgb(75, 192, 192)', background: 'rgba(75, 192, 192, 0.5)' };
        default: return { border: 'rgb(201, 203, 207)', background: 'rgba(201, 203, 207, 0.5)' };
      }
    };
    
    const colors = getChartColors(sensor.type);
    
    return {
      labels,
      datasets: [
        {
          label: `${sensor.name} (${sensor.unit})`,
          data,
          borderColor: colors.border,
          backgroundColor: colors.background,
          tension: 0.4,
          fill: true,
        },
      ],
    };
  };

  const chartOptions = {
    responsive: true,
    plugins: {
      legend: {
        position: 'top',
      },
      tooltip: {
        callbacks: {
          label: (context) => {
            const label = context.dataset.label || '';
            const value = context.parsed.y;
            return `${label.split(' (')[0]}: ${value} ${label.match(/\((.*?)\)/)[1]}`;
          },
        },
      },
    },
    scales: {
      x: {
        title: {
          display: true,
          text: 'Time',
        },
      },
      y: {
        title: {
          display: true,
          text: 'Value',
        },
      },
    },
  };

  if (loading) {
    return (
      <Box display="flex" justifyContent="center" alignItems="center" minHeight="60vh">
        <Typography>Loading dashboard...</Typography>
      </Box>
    );
  }

  if (error) {
    return (
      <Alert severity="error" sx={{ mt: 2 }}>
        {error}
      </Alert>
    );
  }

  return (
    <Box>
      <Typography variant="h4" gutterBottom>
        Farm Dashboard
      </Typography>
      
      {/* Alerts Section */}
      {alerts.length > 0 && (
        <Box mb={4}>
          <Typography variant="h6" gutterBottom>
            Active Alerts
          </Typography>
          <Grid container spacing={2}>
            {alerts.map((alert) => (
              <Grid item xs={12} key={alert.id}>
                <Alert 
                  severity={alert.severity} 
                  sx={{ 
                    '& .MuiAlert-message': { width: '100%' },
                    '& .MuiAlert-action': { alignItems: 'center' }
                  }}
                >
                  <Box display="flex" justifyContent="space-between" width="100%">
                    <Box>
                      <AlertTitle>{alert.severity === 'error' ? 'Critical' : 'Warning'}</AlertTitle>
                      {alert.message}
                    </Box>
                    <Typography variant="caption" color="text.secondary">
                      {new Date(alert.timestamp).toLocaleString()}
                    </Typography>
                  </Box>
                </Alert>
              </Grid>
            ))}
          </Grid>
        </Box>
      )}
      
      {/* Sensor Charts */}
      <Typography variant="h6" gutterBottom sx={{ mt: 4 }}>
        Sensor Data (Last 24 Hours)
      </Typography>
      <Grid container spacing={3}>
        {sensors.map((sensor) => (
          <Grid item xs={12} md={6} lg={4} key={sensor.id}>
            <Paper elevation={2} sx={{ p: 2, height: '100%' }}>
              <Typography variant="subtitle1" gutterBottom>
                {sensor.name}
              </Typography>
              <Box sx={{ height: 250, position: 'relative' }}>
                {sensor.data && (
                  <Line
                    data={getChartData(sensor)}
                    options={{
                      ...chartOptions,
                      maintainAspectRatio: false,
                      plugins: {
                        ...chartOptions.plugins,
                        title: {
                          display: true,
                          text: `${sensor.name} (${sensor.unit})`,
                        },
                      },
                    }}
                  />
                )}
              </Box>
              <Box mt={1} display="flex" justifyContent="space-between">
                <Typography variant="caption" color="text.secondary">
                  Current: {sensor.data?.[sensor.data.length - 1]?.value || 'N/A'} {sensor.unit}
                </Typography>
                <Typography 
                  variant="caption" 
                  color={sensor.data?.[sensor.data.length - 1]?.value > sensor.max * 0.8 ? 'error.main' : 'success.main'}
                  fontWeight="bold"
                >
                  {sensor.data?.[sensor.data.length - 1]?.value > sensor.max * 0.8 ? 'High' : 'Normal'}
                </Typography>
              </Box>
            </Paper>
          </Grid>
        ))}
      </Grid>
      
      {/* Farm Summary */}
      <Grid container spacing={3} sx={{ mt: 1 }}>
        <Grid item xs={12} md={6}>
          <Paper elevation={2} sx={{ p: 3, height: '100%' }}>
            <Typography variant="h6" gutterBottom>
              Farm Status
            </Typography>
            <Box>
              <Typography>Active Farms: 3</Typography>
              <Typography>Active Sensors: 12</Typography>
              <Typography>Alerts Today: {alerts.length}</Typography>
            </Box>
          </Paper>
        </Grid>
        <Grid item xs={12} md={6}>
          <Paper elevation={2} sx={{ p: 3, height: '100%' }}>
            <Typography variant="h6" gutterBottom>
              Weather Forecast
            </Typography>
            <Typography>Sunny, 28°C</Typography>
            <Typography>Humidity: 65%</Typography>
            <Typography>Wind: 12 km/h</Typography>
          </Paper>
        </Grid>
      </Grid>
    </Box>
  );
};

export default Dashboard;
