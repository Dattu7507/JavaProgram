

class PreIncremet2
{
    public static void main(String args[])
    {
        int a=3  ,b=4 , c=5;
        int d=++a + b++ +  ++a + c--;

        System.out.println(a);//5
        System.out.println(b);//5
        System.out.println(c);//4
        System.out.println(d);//18



    }
}