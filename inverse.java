import java.util.Scanner;
class Inverse{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        int a[][]= new int[2][2];

            for(int i=0;i<2;i++){
                for(int j=0;j<2;j++){
                    a[i][j]= sc.nextInt();
                }
            }
            int det= a[0][0]*a[1][1]-a[0][1]*a[1][0];
            if(det !=0){

                System.out.println(a[1][1]/(double)det + "" +(-a[0][1])/(double)det);

                System.out.println(-a[1][0]/(double)det + "" +a[0][0]/(double)det);
            }
            else{
                System.out.println("Inverse not possible");
            }
    }
}