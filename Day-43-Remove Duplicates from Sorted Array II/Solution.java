class Solution {
    public int removeDuplicates(int[] nums) {

        // Agar array mein 2 ya usse kam elements hain
        // toh sabhi elements valid hain
        if (nums.length <= 2) {
            return nums.length;
        }

        // index batayega ki next valid element
        // kis position par store karna hai
        int index = 2;

        // Array ko third element se traverse karenge
        for (int i = 2; i < nums.length; i++) {

            // Current element ko uske 2 positions
            // pehle wale element se compare karo
            if (nums[i] != nums[index - 2]) {

                // Agar different hai toh current element
                // valid hai, ise correct position par rakho
                nums[index] = nums[i];

                // Next valid element ke liye index badhao
                index++;
            }
        }

        // Unique elements ki total count return karo
        return index;
    }
}
