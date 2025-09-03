import java.util.Arrays;

public class Parcial {
    public static void main(String[] args) {
        int [] A = {4, 1, 3, 2, 1};


        int i=1;
        while(i<A.length){
            int find= 0;
            for(int j=0; j<A.length; j++){
                if(i==A[j]){
                    find++;
                }
                if(find>1){
                    System.out.println("Repetido: "+i);
                    System.exit(0);
                }
            }
            i++;
        }
         /*
        Arrays.sort(A);
        System.out.println(Arrays.toString(A));
        for(int i=0; i<A.length-1; i++){
            if(A[i]==A[i+1])
                System.out.println("Repetido: "+A[i]);
        }

         */
    }
}
