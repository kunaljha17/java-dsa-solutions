//Approach 
// here  i have calculated for each element that how many time they appears be smaller element  in Subarray
// for this we have calculated that left Smaller and Right Smaller 
// then  make leftCount and RightCount for 
// calculating total number of subarrys contain with that specific element 
// after this multiply by arr[i] element So for total Sum we have with that element conataing subarray

//i already know that how to calculate nextSmaller for each element that is right smaller
//Similarly previousSmaller for each that is left Smaller



// <<<<<<<<<<<<<<-------------->>>>>>>>>>>>>>>>>
// Calculate the Previous Smaller Element (PSE) for every element. It tells us the nearest smaller element on the left.
// Calculate the Next Smaller Element (NSE) for every element. It tells us the nearest smaller element on the right.
// Calculate:
// - leftCount = i - left[i]
// - rightCount = right[i] - i
// Multiply both counts to calculate the number of subarrays in which arr[i] is the minimum element.
// Multiply that count by arr[i] to calculate the total contribution of that element to the answer.
// Add the contributions of all elements.
// <<<<<<<<<<<<<<-------------->>>>>>>>>>>>>>>>>

class Solution {

    public int[] NextSmallerE(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = arr.length;
        int[] right = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] > arr[i]) {
                stack.pop();
            }
            right[i] = stack.isEmpty() ? n : stack.peek();
            stack.push(i);
        }
        return right;
    }

    public int[] PreviousSmallerE(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = arr.length;
        int[] left = new int[n];

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return left;
    }

    public int sumSubarrayMins(int[] arr) {
        final int MOD = 1_000_000_007;
        int n = arr.length;

        int []left = PreviousSmallerE(arr);
        int []right = NextSmallerE(arr);

        long ans = 0;
        for (int i = 0; i < n; i++) {
            long leftCount = i - left[i];
            long rightCount = right[i] - i;
            ans = (ans + ((arr[i] * leftCount) % MOD * rightCount) % MOD) % MOD;
        }

        return (int) ans;
    }
}
