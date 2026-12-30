

class PreIncremet3
{
    public static void main(String args[])
    {

        int x=5 , y=6 , z=8;
        int o=x++ + --y + y-- + z++ + ++z;


        System.out.println(o);//33
        System.out.println(x);//6
        System.out.println(y);//4
        System.out.println(z);//10



    }
}