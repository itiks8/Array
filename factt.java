package loops;

public class factt
{
    public static void main(String[] args) {
        int n;

        for(n=3;n<=7;n++)
        {
            int f=1;
            for( int i=n;i>0;i--){
                f=i*f;

            }
            System.out.println("f="+f);
        }
        System.out.println();
    }
}
