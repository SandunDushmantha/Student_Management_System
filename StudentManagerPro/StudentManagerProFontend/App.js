import * as React from 'react';
import { NavigationContainer } from '@react-navigation/native';
import { createStackNavigator } from '@react-navigation/stack';

import { ThemeProvider, useTheme } from './src/context/ThemeContext';

import HomeScreen from './src/screens/HomeScreen';
import AddStudentScreen from './src/screens/AddStudentScreen';
import StudentListScreen from './src/screens/StudentListScreen';
import SettingsScreen from './src/screens/SettingsScreen';

const Stack = createStackNavigator();

function AppNavigator() {
  const { isDarkMode, background, text, card } = useTheme();

  return (
    <Stack.Navigator 
      screenOptions={{
        headerStyle: { 
          backgroundColor: card, 
          elevation: 0, 
          shadowOpacity: 0 
        },
        headerTintColor: text,
        headerTitleStyle: { fontWeight: 'bold' }
      }}
    >
      <Stack.Screen name="Home" component={HomeScreen} options={{ title: 'Student Manager' }} />
      <Stack.Screen name="AddStudent" component={AddStudentScreen} options={{ title: 'Add Student' }} />
      <Stack.Screen name="StudentList" component={StudentListScreen} options={{ title: 'All Students' }} />
      <Stack.Screen name="Settings" component={SettingsScreen} options={{ title: 'Settings' }} />
    </Stack.Navigator>
  );
}

export default function App() {
  return (
    <ThemeProvider>
      <NavigationContainer>
        <AppNavigator />
      </NavigationContainer>
    </ThemeProvider>
  );
}