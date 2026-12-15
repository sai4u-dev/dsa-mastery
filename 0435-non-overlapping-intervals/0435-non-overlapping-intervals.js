/**
 * @param {number[][]} intervals
 * @return {number}
 */
var eraseOverlapIntervals = function (intervals) {
    intervals.sort((a, b) => a[1] - b[1]);

    let count = 0;
    let lastEnd = -Infinity;

    for (let [s, e] of intervals) {

        if (s >= lastEnd) {
            lastEnd = e;
        } else {
            count++;
        }
    }

    return count;
};