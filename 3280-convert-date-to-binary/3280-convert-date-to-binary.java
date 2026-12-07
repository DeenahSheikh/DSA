class Solution {
    public String convertDateToBinary(String date) {
        String[] arr=date.split("-");
        for(int i=0; i<arr.length;i++) {
            arr[i]= Integer.toBinaryString(Integer.parseInt(arr[i]));
        }

        return String.join("-", arr);
    }
}