public class Lesson11 {
    public class BinarySearch {
        public static void main(String[] args) {
            int[] arr = {1, 2, 3, 4, 5};
        }

        private static int leftBinSearch(int[] arr, int target) {
            int l = 0;
            int r = arr.length - 1;

            while (l + 1 < r) {
                int mid = (l + r) / 2;
                if (arr[mid] < target) {
                    l = mid;
                } else {
                    r = mid;
                }
            }

            if (arr[l] == target) {
                return l;
            }
            if (arr[r] == target) {
                return r;
            }
            return -1;
        }

        private static int rightBinSearch(int[] arr, int target) {
            int l = 0;
            int r = arr.length - 1;

            while (l + 1 < r) {
                int mid = (l + r) / 2;
                if (arr[mid] <= target) {
                    l = mid;
                } else {
                    r = mid;
                }
            }

            if (arr[r] == target) {
                return r;
            }
            if (arr[l] == target) {
                return l;
            }
            return -1;
        }

    }
}