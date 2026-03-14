public class JAVA_TEST_0004{
    public static void main(String[] args) {
        
        int a=4;
        int s=2*a-1;

        for(int i=0; i< s; i++){
            for(int j=0; j<s; j++){
                int t=i;
                int l=j;
                int b=s-1-i;
                int r= s-1-j;

                int min =t;

                if(l<min){
                    min=l;
                }

                if(b<min){
                    min=b;
                }

                if(r<min){
                    min=r;
                }

                System.out.print((a-min)+" ");
            }
            System.out.println();
        }
    }
}