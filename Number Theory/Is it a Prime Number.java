public class Solution {
    public static void checkPrime(int n){
        for(int i=2;i*i<=n;i++){
            if(n%i==0){
               System.out.println("false");
               return; 
            }
        }
        System.out.println("true");
    }

    public static void main(String[] args) {
        Scanner scn=new Scanner(System.in);
        int n=scn.nextInt();
        checkPrime(n);
    }
}
