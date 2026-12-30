

class Explicit2
{

    public static void main(String args[])
    {
        int x=20;
        byte b=(int)(short)(int)(long)(float)x;
       System.out.println(b);
    }

}