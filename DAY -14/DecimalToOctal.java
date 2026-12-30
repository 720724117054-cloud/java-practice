class DecimalToOctal{
    static void convert(int n){a
        String res = "";
        while(n>0){
            int rem = n % 8;
            res = rem + res;
            n = n / 8;
        }
        System.out.println(res);
    }
    public static void main(String [] args){
        int n = 10;
        convert(n);
    }
}