import React, { useState } from 'react';
import { Link, useLocation } from 'react-router-dom';

const Navbar = () => {
    const location = useLocation();
    const [isMenuOpen, setIsMenuOpen] = useState(false);

    const isActive = (path) => {
        return location.pathname === path ? 'bg-blue-700' : 'hover:bg-blue-600';
    };

    const toggleMenu = () => {
        setIsMenuOpen(!isMenuOpen);
    };

    return (
        <nav className="bg-blue-800 text-white shadow-lg">
            <div className="container mx-auto px-4">
                <div className="flex items-center justify-between h-16">
                    <div className="flex items-center">
                        <Link to="/" className="text-lg sm:text-xl font-bold">
                            Library Management
                        </Link>
                    </div>

                    {/* Desktop Navigation */}
                    <div className="hidden md:flex items-center space-x-4">
                        <Link
                            to="/"
                            className={`px-3 py-2 rounded-md text-sm font-medium transition-colors ${isActive('/')}`}
                        >
                            Home
                        </Link>
                        <Link
                            to="/books"
                            className={`px-3 py-2 rounded-md text-sm font-medium transition-colors ${isActive('/books')}`}
                        >
                            Books
                        </Link>
                        <Link
                            to="/users"
                            className={`px-3 py-2 rounded-md text-sm font-medium transition-colors ${isActive('/users')}`}
                        >
                            Users
                        </Link>
                        <Link
                            to="/transactions"
                            className={`px-3 py-2 rounded-md text-sm font-medium transition-colors ${isActive('/transactions')}`}
                        >
                            Transactions
                        </Link>
                    </div>

                    {/* Mobile menu button */}
                    <div className="md:hidden">
                        <button
                            onClick={toggleMenu}
                            className="text-white hover:text-gray-300 focus:outline-none focus:text-gray-300"
                        >
                            <svg className="h-6 w-6 fill-current" viewBox="0 0 24 24">
                                {isMenuOpen ? (
                                    <path fillRule="evenodd" d="M18.278 16.864a1 1 0 0 1-1.414 1.414l-4.829-4.828-4.828 4.828a1 1 0 0 1-1.414-1.414l4.828-4.829-4.828-4.828a1 1 0 0 1 1.414-1.414l4.829 4.828 4.828-4.828a1 1 0 0 1 1.414 1.414l-4.828 4.829 4.828 4.828z" />
                                ) : (
                                    <path fillRule="evenodd" d="M4 5h16a1 1 0 0 1 0 2H4a1 1 0 1 1 0-2zm0 6h16a1 1 0 0 1 0 2H4a1 1 0 0 1 0-2zm0 6h16a1 1 0 0 1 0 2H4a1 1 0 0 1 0-2z" />
                                )}
                            </svg>
                        </button>
                    </div>
                </div>

                {/* Mobile Navigation Menu */}
                {isMenuOpen && (
                    <div className="md:hidden">
                        <div className="px-2 pt-2 pb-3 space-y-1 bg-blue-800 border-t border-blue-700">
                            <Link
                                to="/"
                                className={`block px-3 py-2 rounded-md text-base font-medium transition-colors ${isActive('/')}`}
                                onClick={() => setIsMenuOpen(false)}
                            >
                                Home
                            </Link>
                            <Link
                                to="/books"
                                className={`block px-3 py-2 rounded-md text-base font-medium transition-colors ${isActive('/books')}`}
                                onClick={() => setIsMenuOpen(false)}
                            >
                                Books
                            </Link>
                            <Link
                                to="/users"
                                className={`block px-3 py-2 rounded-md text-base font-medium transition-colors ${isActive('/users')}`}
                                onClick={() => setIsMenuOpen(false)}
                            >
                                Users
                            </Link>
                            <Link
                                to="/transactions"
                                className={`block px-3 py-2 rounded-md text-base font-medium transition-colors ${isActive('/transactions')}`}
                                onClick={() => setIsMenuOpen(false)}
                            >
                                Transactions
                            </Link>
                        </div>
                    </div>
                )}
            </div>
        </nav>
    );
};

export default Navbar;