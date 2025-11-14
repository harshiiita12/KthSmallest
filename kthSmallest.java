public class kthSmallest {

        static int kthSmallest(int[] arr, int low, int high, int k) {

            int pivotIndex = partition(arr, low, high);

            if (pivotIndex == k - 1) {
                return arr[pivotIndex];
            }
            if (pivotIndex > k - 1) {
                return kthSmallest(arr, low, pivotIndex - 1, k);
            }

            return kthSmallest(arr, pivotIndex + 1, high, k);
        }

        static int partition(int[] arr, int low, int high) {
            int pivot = arr[high];
            int i = low - 1;
            for (int j = low; j < high; j++) {
                if (arr[j] <= pivot) {
                    i++;
                    int t = arr[i]; arr[i] = arr[j]; arr[j] = t;
                }
            }

            int t = arr[i + 1];
            arr[i + 1] = arr[high];
            arr[high] = t;

            return i + 1;
        }

        public static void main(String[] args) {
            int[] arr = {7, 10, 4, 3, 20, 15};
            int k = 3;

            System.out.println(kthSmallest(arr, 0, arr.length - 1, k));
        }
    }


