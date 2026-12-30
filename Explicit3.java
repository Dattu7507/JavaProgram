

class Explicit3
{

    public static void main(String args[])
    {
        int x=20;
        byte b=(byte)(int)(short)(int)(long)(float)x;
       System.out.println(b);
    }

}