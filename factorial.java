package loops;

public class factorial {
    public static void main(String[] args) {
        int i,n=5,f=1;
        for(i=n;i>0;i--){
           f=i*f;

        }
        System.out.println(f);
    }
}
