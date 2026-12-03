public class SetB{
    public static void main(String[] args) {
        {
            double p = 10000;
            double t = 2;
            double r = 5;

            double SI = (p*t*r)/100;
            System.out.println("Simple Intrest for "+t +" years "+SI);
            System.out.println("Total Repayment Amount : "+(p+SI));
        }

        {
            char ch = 'a';

            if (Character.isUpperCase(ch)) {
                System.out.println("Character is an Upper case......! ");
            } else if (Character.isLowerCase(ch)) {
                System.out.println("Character is an Lower case.....!");
            } else if (Character.isDigit(ch)) {
                System.out.println("It ia an Digit.....!");
            } else {
                System.out.println("it is an Special character.....!");
            }  
        }

        {
            int digit = 231;
            int product = 1;
            if(digit == 0){
                System.out.println("Prduct : 0");
            }else{
                while(digit > 0){
                    int num = digit % 10;
                    product *= num;
                    digit = digit/10;  
                }
            }
            
            System.out.println("Product of the given digit " +product);
        }

        {
            int n = 10;
            int a = 0;
            int b = 1;
            for(int i=0;i<=n;i++){
                System.out.print(a+",");
                int c = a+b;
                a = b;
                b = c;  
            }
        }

        {
            System.out.println("\n");
            int [] arr = {10,20,0,-2,-5,-25,0,30,50,-22,-33};
            int p = 0;
            int n = 0;
            int z = 0; 
            for(int i =0;i<arr.length;i++){
                if (arr[i] > 0) {
                    p++;
                } else if (arr[i] < 0) {
                    n++;
                } else {
                    z++;
                }
            }
            System.out.println("Total Positive :"+p+"\nTotal Negative : "+n+"\nTotal Zero's : "+z);

        }

        {
            //ATM
            final int pin = 9515;
            

        }
    }
}