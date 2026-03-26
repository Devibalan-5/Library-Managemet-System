import React from 'react';

const Home = () => {
    return (
        <div className="text-center mobile-container">
            <h1 className="text-2xl sm:text-3xl lg:text-4xl font-bold text-gray-900 mb-6 sm:mb-8">
                Welcome to Library Management System
            </h1>
            <p className="text-lg sm:text-xl text-gray-600 mb-8 sm:mb-12 px-4">
                Manage your library's books, users, and transactions efficiently
            </p>
            <div className="mobile-grid mt-8 sm:mt-12">
                <div className="mobile-card">
                    <h2 className="text-xl sm:text-2xl font-semibold text-blue-800 mb-3 sm:mb-4">Books</h2>
                    <p className="text-gray-600 text-sm sm:text-base">
                        Manage your library's book collection. Add, update, and remove books.
                    </p>
                </div>
                <div className="mobile-card">
                    <h2 className="text-xl sm:text-2xl font-semibold text-green-800 mb-3 sm:mb-4">Users</h2>
                    <p className="text-gray-600 text-sm sm:text-base">
                        Keep track of library members and their information.
                    </p>
                </div>
                <div className="mobile-card">
                    <h2 className="text-xl sm:text-2xl font-semibold text-purple-800 mb-3 sm:mb-4">Transactions</h2>
                    <p className="text-gray-600 text-sm sm:text-base">
                        Monitor book borrowing and returning activities.
                    </p>
                </div>
            </div>
        </div>
    );
};

export default Home;