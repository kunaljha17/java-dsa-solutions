//appraoch is similar to previously solved (minimum subarray sum ) in this we return sum of minimum element

//Here i am finding Sum of Largest and Smallest of all Subarrays .. then do largest - smallest

//After this we get our ans 

// here I use Next Greater Element ,Next Smaller Element ,Previous Greater element , previous smaller element

// by these  i get index where curr element is greater or smaller then , i count possible subarrays .. by doing (leftCount * rightCount ) in both smallest and largest

//Here make sure that integer overflow things .. So use Long everywhere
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

    public int[] NextGreaterE(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = arr.length;
        int[] right = new int[n];

        for (int i = n - 1; i >= 0; i--) {
            while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {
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

    public int[] PreviousGreaterE(int[] arr) {
        Deque<Integer> stack = new ArrayDeque<>();
        int n = arr.length;
        int[] left = new int[n];

        for (int i = 0; i < n; i++) {
            while (!stack.isEmpty() && arr[stack.peek()] <= arr[i]) {
                stack.pop();
            }
            left[i] = stack.isEmpty() ? -1 : stack.peek();
            stack.push(i);
        }
        return left;
    }


public long Smallest(int[] arr) {
    int n = arr.length;

    int[] left = PreviousSmallerE(arr);
    int[] right = NextSmallerE(arr);

    long ans = 0;
    for (int i = 0; i < n; i++) {
        long leftCount = i - left[i];
        long rightCount = right[i] - i;
        ans += (long)arr[i] * leftCount * rightCount;
    }

    return ans;
}

public long Greater(int[] arr) {
    int n = arr.length;

    int[] left = PreviousGreaterE(arr);
    int[] right = NextGreaterE(arr);

    long ans = 0;
    for (int i = 0; i < n; i++) {
        long leftCount = i - left[i];
        long rightCount = right[i] - i;
        ans  += (long)arr[i] * leftCount * rightCount;
    }

    return   ans;
}

    public long subArrayRanges(int[] nums) {
        long Smaller = Smallest(nums);
        long Greater = Greater(nums);

        return Greater - Smaller;
    }
}


