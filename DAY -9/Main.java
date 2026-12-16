class Main
{
    static int i;
    public void display(){
        i +=1;
        System.out.println(i);
    }
    public static void main(String[]args){
        Main m1=new Main();
        Main m2=new Main();
        m1.display();
        m2.display();
    }
}