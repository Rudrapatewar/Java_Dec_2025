package InterviewPractice;

public class  LargestGoodInteger {

    public static String largestGoodInteger(String num) {
        int temp =0;
        String result =null;
        String str = null;
        int count=0;
        for(int i =0;i<num.length();i++) {
//            if (num.charAt(i) == num.charAt(i + 1) && num.charAt(i) == num.charAt(i + 2) && num.charAt(i + 1) == num.charAt(i + 2)) {
//                return String.valueOf(num.charAt(i))+String.valueOf(num.charAt(i + 1))+  String.valueOf(num.charAt(i + 2));
//            }
                for (int j=1 ; j<num.length() ; j++){

                    if (num.charAt(i) == num.charAt(j)){
                        count++;
                    }
                }

                if (count > temp){
                    str = String.valueOf(num.charAt(i));
                }
            }
            for (int i=1 ;i<=count ; i++){
                result += str;
            }
            return result;
    }

    public static void main(String[] args) {
        System.out.println(largestGoodInteger("123444567778888"));    }
}