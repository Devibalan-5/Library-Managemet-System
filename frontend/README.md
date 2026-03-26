# Library Management System - Frontend

A modern React frontend application for managing library operations, built with Vite.js and styled with Tailwind CSS.

## Features

- **Books Management**: Add, view, and delete books from the library collection
- **Users Management**: Manage library members and their information
- **Transactions Management**: Track book borrowing and returning activities
- **Responsive Design**: Modern UI that works on all devices
- **API Integration**: Connects to Spring Boot backend via REST APIs

## Tech Stack

- **React 18** - Modern React with hooks
- **Vite.js** - Fast build tool and development server
- **React Router** - Client-side routing
- **Axios** - HTTP client for API calls
- **Tailwind CSS** - Utility-first CSS framework

## Getting Started

### Prerequisites

- Node.js (v16 or higher)
- npm or yarn

### Installation

1. Navigate to the frontend directory:
   ```bash
   cd frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm run dev
   ```

4. Open your browser and visit `http://localhost:3000`

### Build for Production

```bash
npm run build
```

## API Configuration

The frontend is configured to proxy API requests to the Spring Boot backend running on port 8081. Make sure your backend is running before using the frontend.

## Project Structure

```
frontend/
├── src/
│   ├── components/
│   │   └── Navbar.jsx          # Navigation component
│   ├── pages/
│   │   ├── Home.jsx            # Home page
│   │   ├── Books.jsx           # Books management page
│   │   ├── Users.jsx           # Users management page
│   │   └── Transactions.jsx    # Transactions management page
│   ├── App.jsx                 # Main app component with routing
│   ├── main.jsx                # App entry point
│   └── index.css               # Global styles with Tailwind
├── public/
├── index.html
├── package.json
├── vite.config.js
├── tailwind.config.js
└── postcss.config.js
```

## Available Scripts

- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build
- `npm run lint` - Run ESLint

## Backend Integration

This frontend expects a Spring Boot backend running on `http://localhost:8081` with the following endpoints:

- `GET /api/books` - Get all books
- `POST /api/books` - Add a new book
- `DELETE /api/books/{id}` - Delete a book
- `GET /api/users` - Get all users
- `POST /api/users` - Add a new user
- `DELETE /api/users/{id}` - Delete a user
- `GET /api/transactions` - Get all transactions
- `POST /api/transactions` - Add a new transaction
- `DELETE /api/transactions/{id}` - Delete a transaction