class DecimalToHexadecimal {
    static void convert(int n) {
    String res ="";
    char[] hex = {'0','1','2','3','4','5','6','7','8','9','A','B','C','D','E','F'};

    while(n>0){
        int rem = n %16;
        res = hex[rem]+ res;
        n=n/16;
    }
    System.out.println(res);
    }
    public static void main(String[] args) {
        int n = 14;
        convert(n);
    }
}
