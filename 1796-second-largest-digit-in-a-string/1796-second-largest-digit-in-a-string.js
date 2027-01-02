/**
 * @param {string} s
 * @return {number}
 */
var secondHighest = function (s) {
    const set = new Set();

    for (let i = 0; i < s.length; i++) {
        if (s[i] >= '0' && s[i] <= '9') {
            set.add(Number(s[i]));
        }
    }

    const arr = [...set].sort((a, b) => b - a);

    return arr.length >= 2 ? arr[1] : -1;
};