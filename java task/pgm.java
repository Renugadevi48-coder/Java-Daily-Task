import java.util.Scanner;
public class Number{
    static int factorial(int n){
        if(n == 0 || n == 1)
        return 1;
        return n*factorial(n-1);
    
}
public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.print("Enter a number: ");

    int n = sc.nextInt();
    int temp =n;
    int sum =0;
    int reverse =0;
    int count =0;

    while(temp>0){
        int digit=temp%10;

        sum = sum+digit;
        reverse = reverse * 10+digit;
        count++;
        temp = temp/10;
    }
    boolean palindrome =(n == reverse);

    temp = n;
    int armstrong = 0;

    while(temp>0){
        int digit = temp % 10;
        armstrong = armstrong+(int)Math.pow(digit, count);
        temp = temp / 10;
    }
    boolean isArmstrong = (n == armstrong);
    boolean prime = true;

    if(n <= 1)
       prime = false;
    for(int i = 2; i <= n /2; i++){
        if(n % i== 0){
            prime = false;
            break;

        }
    }   
    // Factorial of digit sum
    int fact = factorial(sum);

    System.out.println("\n=====NUMBER ANALYSIS =====");
     System.out.println("Original Number: "+n);
      System.out.println("Sum of Digits: "+sum);
       System.out.println("Reverse Number: "+reverse);
        System.out.println("Digit Count: "+count);
         System.out.println("Palindrome: "+(palindrome ? "Yes" : "No"));
         System.out.println("Armstrong: "+(isArmstrong ? "Yes": "No"));
         System.out.println("Prime: "+(prime ? "Yes": "No"));
          System.out.println("Factorial of Digit Sum: "+fact);

          sc.close();
}

}