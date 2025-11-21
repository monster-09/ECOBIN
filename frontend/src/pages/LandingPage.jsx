import React from 'react'
import { Link } from 'react-router-dom'
import { ArrowRightIcon, CheckIcon, CubeIcon, LeafIcon, TruckIcon } from '@heroicons/react/24/outline'

const LandingPage = () => {
  return (
    <div className="bg-white">
      {/* Hero Section */}
      <div className="relative bg-gradient-to-r from-primary-600 to-secondary-600">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="flex flex-col items-center justify-center py-20 lg:py-32">
            <h1 className="text-4xl md:text-6xl font-bold text-white text-center">
              Smart E-Waste
              <span className="block text-primary-200">Management System</span>
            </h1>
            <p className="mt-6 text-lg md:text-xl text-primary-100 text-center max-w-3xl">
              Submit e-waste collection requests, track pickups in real-time, and contribute to environmental sustainability with EcoBin's comprehensive waste management platform.
            </p>
            <div className="mt-10 flex flex-col sm:flex-row gap-4">
              <Link
                to="/register"
                className="btn btn-lg bg-white text-primary-600 hover:bg-gray-50 shadow-lg hover:shadow-xl transition-all duration-200"
              >
                Get Started
                <ArrowRightIcon className="ml-2 h-5 w-5" />
              </Link>
              <Link
                to="/login"
                className="btn btn-lg border-2 border-white text-white hover:bg-white hover:text-primary-600 transition-all duration-200"
              >
                Sign In
              </Link>
            </div>
          </div>
        </div>
      </div>

      {/* Features Section */}
      <div className="py-20 bg-gray-50">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-3xl md:text-4xl font-bold text-gray-900">
              Why Choose EcoBin?
            </h2>
            <p className="mt-4 text-lg text-gray-600 max-w-2xl mx-auto">
              Our comprehensive platform makes e-waste management simple, efficient, and environmentally friendly.
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-8">
            <div className="card card-hover p-6">
              <div className="w-12 h-12 bg-primary-100 rounded-lg flex items-center justify-center mb-4">
                <CubeIcon className="h-6 w-6 text-primary-600" />
              </div>
              <h3 className="text-xl font-semibold text-gray-900 mb-2">
                Easy Request Submission
              </h3>
              <p className="text-gray-600">
                Submit e-waste collection requests through our intuitive multi-step form with image uploads and detailed item specifications.
              </p>
            </div>

            <div className="card card-hover p-6">
              <div className="w-12 h-12 bg-secondary-100 rounded-lg flex items-center justify-center mb-4">
                <TruckIcon className="h-6 w-6 text-secondary-600" />
              </div>
              <h3 className="text-xl font-semibold text-gray-900 mb-2">
                Real-Time Tracking
              </h3>
              <p className="text-gray-600">
                Track your e-waste pickups in real-time with live updates, GPS tracking, and instant notifications.
              </p>
            </div>

            <div className="card card-hover p-6">
              <div className="w-12 h-12 bg-green-100 rounded-lg flex items-center justify-center mb-4">
                <LeafIcon className="h-6 w-6 text-green-600" />
              </div>
              <h3 className="text-xl font-semibold text-gray-900 mb-2">
                Environmental Impact
              </h3>
              <p className="text-gray-600">
                Contribute to environmental sustainability with detailed impact tracking and achievement certificates for active users.
              </p>
            </div>
          </div>
        </div>
      </div>

      {/* How It Works */}
      <div className="py-20 bg-white">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center mb-16">
            <h2 className="text-3xl md:text-4xl font-bold text-gray-900">
              How It Works
            </h2>
            <p className="mt-4 text-lg text-gray-600 max-w-2xl mx-auto">
              Getting started with EcoBin is simple and straightforward.
            </p>
          </div>

          <div className="grid grid-cols-1 md:grid-cols-4 gap-8">
            <div className="text-center">
              <div className="w-16 h-16 bg-primary-600 rounded-full flex items-center justify-center mx-auto mb-4 text-white text-2xl font-bold">
                1
              </div>
              <h3 className="text-lg font-semibold text-gray-900 mb-2">
                Create Account
              </h3>
              <p className="text-gray-600">
                Sign up for a free account and provide your basic information.
              </p>
            </div>

            <div className="text-center">
              <div className="w-16 h-16 bg-primary-600 rounded-full flex items-center justify-center mx-auto mb-4 text-white text-2xl font-bold">
                2
              </div>
              <h3 className="text-lg font-semibold text-gray-900 mb-2">
                Submit Request
              </h3>
              <p className="text-gray-600">
                Fill out our detailed form with e-waste item information and upload images.
              </p>
            </div>

            <div className="text-center">
              <div className="w-16 h-16 bg-primary-600 rounded-full flex items-center justify-center mx-auto mb-4 text-white text-2xl font-bold">
                3
              </div>
              <h3 className="text-lg font-semibold text-gray-900 mb-2">
                Schedule Pickup
              </h3>
              <p className="text-gray-600">
                Our team reviews your request and schedules a convenient pickup time.
              </p>
            </div>

            <div className="text-center">
              <div className="w-16 h-16 bg-primary-600 rounded-full flex items-center justify-center mx-auto mb-4 text-white text-2xl font-bold">
                4
              </div>
              <h3 className="text-lg font-semibold text-gray-900 mb-2">
                Get Rewarded
              </h3>
              <p className="text-gray-600">
                Earn certificates and track your environmental impact contributions.
              </p>
            </div>
          </div>
        </div>
      </div>

      {/* Stats Section */}
      <div className="py-20 bg-primary-600">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center">
            <h2 className="text-3xl md:text-4xl font-bold text-white mb-12">
              Making a Difference Together
            </h2>
            <div className="grid grid-cols-2 md:grid-cols-4 gap-8">
              <div className="text-center">
                <div className="text-4xl md:text-5xl font-bold text-primary-200 mb-2">
                  10,000+
                </div>
                <p className="text-primary-100">Items Recycled</p>
              </div>
              <div className="text-center">
                <div className="text-4xl md:text-5xl font-bold text-primary-200 mb-2">
                  5,000+
                </div>
                <p className="text-primary-100">Happy Users</p>
              </div>
              <div className="text-center">
                <div className="text-4xl md:text-5xl font-bold text-primary-200 mb-2">
                  50+
                </div>
                <p className="text-primary-100">Cities Covered</p>
              </div>
              <div className="text-center">
                <div className="text-4xl md:text-5xl font-bold text-primary-200 mb-2">
                  100%
                </div>
                <p className="text-primary-100">Eco-Friendly</p>
              </div>
            </div>
          </div>
        </div>
      </div>

      {/* CTA Section */}
      <div className="py-20 bg-gray-50">
        <div className="max-w-4xl mx-auto px-4 sm:px-6 lg:px-8 text-center">
          <h2 className="text-3xl md:text-4xl font-bold text-gray-900 mb-4">
            Ready to Start Recycling?
          </h2>
          <p className="text-lg text-gray-600 mb-8">
            Join thousands of users who are making a positive impact on the environment through responsible e-waste management.
          </p>
          <Link
            to="/register"
            className="btn btn-lg bg-primary-600 text-white hover:bg-primary-700 shadow-lg hover:shadow-xl transition-all duration-200"
          >
            Get Started Today
            <ArrowRightIcon className="ml-2 h-5 w-5" />
          </Link>
        </div>
      </div>

      {/* Footer */}
      <footer className="bg-gray-900 text-white py-12">
        <div className="max-w-7xl mx-auto px-4 sm:px-6 lg:px-8">
          <div className="text-center">
            <div className="flex justify-center mb-4">
              <div className="w-12 h-12 bg-primary-600 rounded-full flex items-center justify-center">
                <LeafIcon className="w-7 h-7 text-white" />
              </div>
            </div>
            <h3 className="text-2xl font-bold mb-2">EcoBin</h3>
            <p className="text-gray-400 mb-4">Smart E-Waste Management System</p>
            <p className="text-sm text-gray-500">
              © 2024 EcoBin. All rights reserved.
            </p>
          </div>
        </div>
      </footer>
    </div>
  )
}

export default LandingPage