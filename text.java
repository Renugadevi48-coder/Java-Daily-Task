import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int lastSpace = 0;

        for(int i = 0; i < str.length(); i++){
            if(str.charAt(i) == ' '){
                lastSpace = i;
            }
        }
        for(int i = 0; i < lastSpace; i++){
            System.out.print(str.charAt(i));
        }
        sc.close();
    }
}