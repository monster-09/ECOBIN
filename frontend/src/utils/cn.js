import { clsx } from 'clsx'
import { twMerge } from 'tailwind-merge'

/**
 * Utility function to merge Tailwind CSS classes with clsx and tailwind-merge
 * This helps resolve class conflicts and conditional class rendering
 *
 * @param {...any} inputs - Class names to merge
 * @returns {string} Merged class names
 *
 * Example:
 * cn('px-4 py-2', isActive && 'bg-blue-500', { 'text-white': isActive })
 */
export function cn(...inputs) {
  return twMerge(clsx(inputs))
}

export default cn