import React, { useState, useEffect } from 'react';
import { useAuth } from '../context/AuthContext';
import api from '../services/api';
import toast from 'react-hot-toast';
import {
  Box, AppBar, Toolbar, Typography, Drawer, List, ListItem, ListItemIcon, ListItemText,
  Grid, Card, CardContent, Button, Table, TableBody, TableCell, TableContainer,
  TableHead, TableRow, Paper, IconButton, Chip
} from '@mui/material';
import {
  Dashboard, School, People, Book, Assignment, Assessment, Payment, Notifications,
  Add, Edit, Delete, Logout
} from '@mui/icons-material';

const drawerWidth = 240;

const AdminDashboard = () => {
  const { user, logout } = useAuth();
  const [activeModule, setActiveModule] = useState('dashboard');
  const [departments, setDepartments] = useState([]);
  const [students, setStudents] = useState([]);
  const [faculty, setFaculty] = useState([]);
  const [courses, setCourses] = useState([]);

  useEffect(() => {
    fetchData();
  }, [activeModule]);

  const fetchData = async () => {
    try {
      if (activeModule === 'departments') {
        const res = await api.get('/api/departments');
        setDepartments(res.data);
      } else if (activeModule === 'students') {
        const res = await api.get('/api/students');
        setStudents(res.data);
      } else if (activeModule === 'faculty') {
        const res = await api.get('/api/faculty');
        setFaculty(res.data);
      } else if (activeModule === 'courses') {
        const res = await api.get('/api/courses');
        setCourses(res.data);
      }
    } catch (error) {
      console.error('Error fetching data:', error);
    }
  };

  const handleLogout = () => {
    logout();
    toast.success('Logged out successfully');
  };

  const menuItems = [
    { text: 'Dashboard', icon: <Dashboard />, module: 'dashboard' },
    { text: 'Departments', icon: <School />, module: 'departments' },
    { text: 'Students', icon: <People />, module: 'students' },
    { text: 'Faculty', icon: <People />, module: 'faculty' },
    { text: 'Courses', icon: <Book />, module: 'courses' },
    { text: 'Attendance', icon: <Assignment />, module: 'attendance' },
    { text: 'Exams', icon: <Assessment />, module: 'exams' },
    { text: 'Fees', icon: <Payment />, module: 'fees' },
    { text: 'Notifications', icon: <Notifications />, module: 'notifications' },
  ];

  const renderDashboard = () => (
    <Grid container spacing={3}>
      <Grid item xs={12} md={4}>
        <Card sx={{ bgcolor: '#1976d2', color: 'white' }}>
          <CardContent>
            <Typography variant="h6">Total Students</Typography>
            <Typography variant="h3">{students.length || 0}</Typography>
          </CardContent>
        </Card>
      </Grid>
      <Grid item xs={12} md={4}>
        <Card sx={{ bgcolor: '#388e3c', color: 'white' }}>
          <CardContent>
            <Typography variant="h6">Total Faculty</Typography>
            <Typography variant="h3">{faculty.length || 0}</Typography>
          </CardContent>
        </Card>
      </Grid>
      <Grid item xs={12} md={4}>
        <Card sx={{ bgcolor: '#d32f2f', color: 'white' }}>
          <CardContent>
            <Typography variant="h6">Total Courses</Typography>
            <Typography variant="h3">{courses.length || 0}</Typography>
          </CardContent>
        </Card>
      </Grid>
      <Grid item xs={12} md={6}>
        <Card>
          <CardContent>
            <Typography variant="h6" gutterBottom>Departments</Typography>
            <Typography variant="h4">{departments.length || 0}</Typography>
          </CardContent>
        </Card>
      </Grid>
    </Grid>
  );

  const renderDepartments = () => (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 2 }}>
        <Typography variant="h5">Departments Management</Typography>
        <Button variant="contained" startIcon={<Add />}>Add Department</Button>
      </Box>
      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow sx={{ bgcolor: '#f5f5f5' }}>
              <TableCell><strong>ID</strong></TableCell>
              <TableCell><strong>Name</strong></TableCell>
              <TableCell><strong>Code</strong></TableCell>
              <TableCell><strong>Head</strong></TableCell>
              <TableCell><strong>Actions</strong></TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {departments.map((dept) => (
              <TableRow key={dept.departmentId}>
                <TableCell>{dept.departmentId}</TableCell>
                <TableCell>{dept.departmentName}</TableCell>
                <TableCell>{dept.departmentCode}</TableCell>
                <TableCell>{dept.headOfDepartment || 'N/A'}</TableCell>
                <TableCell>
                  <IconButton size="small" color="primary"><Edit /></IconButton>
                  <IconButton size="small" color="error"><Delete /></IconButton>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>
    </Box>
  );

  const renderStudents = () => (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 2 }}>
        <Typography variant="h5">Students Management</Typography>
        <Button variant="contained" startIcon={<Add />}>Add Student</Button>
      </Box>
      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow sx={{ bgcolor: '#f5f5f5' }}>
              <TableCell><strong>Enrollment No</strong></TableCell>
              <TableCell><strong>Name</strong></TableCell>
              <TableCell><strong>Email</strong></TableCell>
              <TableCell><strong>Department</strong></TableCell>
              <TableCell><strong>Actions</strong></TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {students.map((student) => (
              <TableRow key={student.studentId}>
                <TableCell>{student.enrollmentNumber}</TableCell>
                <TableCell>{student.firstName} {student.lastName}</TableCell>
                <TableCell>{student.email}</TableCell>
                <TableCell>{student.departmentName}</TableCell>
                <TableCell>
                  <IconButton size="small" color="primary"><Edit /></IconButton>
                  <IconButton size="small" color="error"><Delete /></IconButton>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>
    </Box>
  );

  const renderFaculty = () => (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 2 }}>
        <Typography variant="h5">Faculty Management</Typography>
        <Button variant="contained" startIcon={<Add />}>Add Faculty</Button>
      </Box>
      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow sx={{ bgcolor: '#f5f5f5' }}>
              <TableCell><strong>Employee ID</strong></TableCell>
              <TableCell><strong>Name</strong></TableCell>
              <TableCell><strong>Email</strong></TableCell>
              <TableCell><strong>Department</strong></TableCell>
              <TableCell><strong>Designation</strong></TableCell>
              <TableCell><strong>Actions</strong></TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {faculty.map((f) => (
              <TableRow key={f.facultyId}>
                <TableCell>{f.employeeId}</TableCell>
                <TableCell>{f.firstName} {f.lastName}</TableCell>
                <TableCell>{f.email}</TableCell>
                <TableCell>{f.departmentName}</TableCell>
                <TableCell>{f.designation}</TableCell>
                <TableCell>
                  <IconButton size="small" color="primary"><Edit /></IconButton>
                  <IconButton size="small" color="error"><Delete /></IconButton>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>
    </Box>
  );

  const renderCourses = () => (
    <Box>
      <Box sx={{ display: 'flex', justifyContent: 'space-between', mb: 2 }}>
        <Typography variant="h5">Course Management</Typography>
        <Button variant="contained" startIcon={<Add />}>Add Course</Button>
      </Box>
      <TableContainer component={Paper}>
        <Table>
          <TableHead>
            <TableRow sx={{ bgcolor: '#f5f5f5' }}>
              <TableCell><strong>Course Code</strong></TableCell>
              <TableCell><strong>Course Name</strong></TableCell>
              <TableCell><strong>Department</strong></TableCell>
              <TableCell><strong>Credits</strong></TableCell>
              <TableCell><strong>Semester</strong></TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {courses.map((course) => (
              <TableRow key={course.courseId}>
                <TableCell>{course.courseCode}</TableCell>
                <TableCell>{course.courseName}</TableCell>
                <TableCell>{course.departmentName}</TableCell>
                <TableCell>{course.credits}</TableCell>
                <TableCell>{course.semester}</TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
      </TableContainer>
    </Box>
  );

  const renderContent = () => {
    switch (activeModule) {
      case 'dashboard': return renderDashboard();
      case 'departments': return renderDepartments();
      case 'students': return renderStudents();
      case 'faculty': return renderFaculty();
      case 'courses': return renderCourses();
      default:
        return (
          <Box sx={{ textAlign: 'center', mt: 4 }}>
            <Typography variant="h5" color="text.secondary">
              Module under development
            </Typography>
          </Box>
        );
    }
  };

  return (
    <Box sx={{ display: 'flex' }}>
      <AppBar position="fixed" sx={{ zIndex: (theme) => theme.zIndex.drawer + 1 }}>
        <Toolbar>
          <Typography variant="h6" noWrap sx={{ flexGrow: 1 }}>
            University ERP - Admin Dashboard
          </Typography>
          <Chip label={user?.email || 'Admin'} sx={{ mr: 2, bgcolor: 'rgba(255,255,255,0.2)' }} />
          <Button color="inherit" startIcon={<Logout />} onClick={handleLogout}>
            Logout
          </Button>
        </Toolbar>
      </AppBar>
      <Drawer
        variant="permanent"
        sx={{
          width: drawerWidth,
          flexShrink: 0,
          '& .MuiDrawer-paper': { width: drawerWidth, boxSizing: 'border-box' },
        }}
      >
        <Toolbar />
        <Box sx={{ overflow: 'auto' }}>
          <List>
            {menuItems.map((item) => (
              <ListItem
                button
                key={item.text}
                onClick={() => setActiveModule(item.module)}
                selected={activeModule === item.module}
                sx={{
                  '&.Mui-selected': { bgcolor: 'primary.light', color: 'white' },
                  '&.Mui-selected:hover': { bgcolor: 'primary.main' }
                }}
              >
                <ListItemIcon sx={{ color: activeModule === item.module ? 'white' : 'inherit' }}>
                  {item.icon}
                </ListItemIcon>
                <ListItemText primary={item.text} />
              </ListItem>
            ))}
          </List>
        </Box>
      </Drawer>
      <Box component="main" sx={{ flexGrow: 1, p: 3 }}>
        <Toolbar />
        {renderContent()}
      </Box>
    </Box>
  );
};

export default AdminDashboard;

