class Solution {
    public String capitalizeTitle(String title) {
        char[] arr = title.toCharArray();
        int n = arr.length;
        int i = 0;

        while (i < n) {
            int start = i;

            // find word end
            while (i < n && arr[i] != ' ') i++;
            int len = i - start;

            if (len <= 2) {
                for (int j = start; j < i; j++) {
                    arr[j] = Character.toLowerCase(arr[j]);
                }
            } else {
                arr[start] = Character.toUpperCase(arr[start]);
                for (int j = start + 1; j < i; j++) {
                    arr[j] = Character.toLowerCase(arr[j]);
                }
            }

            i++; // skip space
        }

        return new String(arr);
    }
}
