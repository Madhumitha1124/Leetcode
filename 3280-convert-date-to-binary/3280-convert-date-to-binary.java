class Solution {
    public String convertDateToBinary(String date) {
        String[]da=date.split("-");
        String year=Integer.toBinaryString(Integer.parseInt(da[0]));
        String month=Integer.toBinaryString(Integer.parseInt(da[1]));
        String days=Integer.toBinaryString(Integer.parseInt(da[2]));
        return year+"-"+month+"-"+days;
        
    }
}