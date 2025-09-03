public class preparcial {
    public static void main(String [] args){
        int [] A = {1, 3, 15, 11, 2};
        int [] B = {23,127,235,19,8};
        int maxDif=Math.abs(A[0]-B[0]), minDif=maxDif;
        for(int i=0; i<A.length; i++){
            for (int j=0; j<B.length; j++){
                if (Math.abs(A[i]-B[j])>maxDif){
                    maxDif = Math.abs(A[i]-B[j]);
                }
                if (Math.abs(A[i]-B[j])<minDif){
                    minDif = Math.abs(A[i]-B[j]);
                }
            }
        }
        System.out.println("Máxima diferencia: "+maxDif);
        System.out.println("Mínima diferencia: "+minDif);
    }
}