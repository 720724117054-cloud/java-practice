class Main1
{
    int i;
    public void display(){
        i +=1;
        System.out.println(i);
    }
    public static void main(String[]args){
        Main1 m1=new Main1();
        Main1 m2=new Main1();
        m1.display();
        m2.display();
    }
}