
/**
 * @param {number[]} customers
 * @param {number[]} grumpy
 * @param {number} minutes
 * @return {number}
 */
var maxSatisfied = function(customers, grumpy, minutes) {
    let satisfied = 0;
    
    for (let i = 0; i < customers.length; i++) {
        if (grumpy[i] === 0) {
            satisfied += customers[i];
        }
    }

    let windowSum = 0;
    let maxWindow = 0;
    for (let i = 0; i < minutes; i++) {
        if (grumpy[i] === 1) {
            windowSum += customers[i];
        }
    }

    maxWindow = windowSum;

    // Sliding window
    for (let i = minutes; i < customers.length; i++) {
        // Remove the element leaving the window
        if (grumpy[i - minutes] === 1) {
            windowSum -= customers[i - minutes];
        }

        // Add the new element
        if (grumpy[i] === 1) {
            windowSum += customers[i];
        }

        maxWindow = Math.max(maxWindow, windowSum);
    }

    return satisfied + maxWindow;
};
