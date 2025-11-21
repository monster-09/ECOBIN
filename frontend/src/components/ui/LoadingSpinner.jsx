import React from 'react'
import { cn } from '@/utils/cn'

const LoadingSpinner = ({ size = 'md', className = '' }) => {
  const sizeClasses = {
    xs: 'w-4 h-4',
    sm: 'w-6 h-6',
    md: 'w-8 h-8',
    lg: 'w-12 h-12',
    xl: 'w-16 h-16',
  }

  return (
    <div
      className={cn(
        'spinner inline-block',
        sizeClasses[size],
        className
      )}
      aria-label="Loading..."
    />
  )
}

export default LoadingSpinner