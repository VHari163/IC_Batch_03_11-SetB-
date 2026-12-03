
public class SetA {
    public static void main(String[] args) {
        {
            int totalPtice = 1000;
            double percentage = 10;

            double percentageamount = ((percentage / 100) * totalPtice);

            System.out.println("Total Mount by adding the oercentage :" + (percentageamount + totalPtice));

        }

        {
            char ch = 'a';
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
                    || ch == 'O' || ch == 'U') {
                System.out.println("Is an vowel :");
            } else {
                System.out.println("Not an vowel :");
            }
        }

        
          {
            int num = 1056;
            System.out.println("Last number :"+(num%10));
            
            int first = num;
            while (first >= 10) {
                first = first/10;
            }
            System.out.println("First Digit : "+first);

          }
         

        {
            System.out.println("Divide by both 2 and 5");
            int n = 100;
            for (int i = 1; i < n; i++) {
                if (i % 2 == 0 && i % 5 == 0) {
                    System.out.print(i+",");
                }
            }
        }

        {
            System.out.println("");
            int [] arr = {10,20,30,40,50,60,70};
            int sum = 0;
            for(int i = 0; i< arr.length; i++){
                if(i%2==0){
                    sum += arr[i];
                }
            }
            System.out.println("Sum :"+sum);
        }
        
        {
            int regularpay = 200;
            int overtime = 300;
            int hoursworked = 45;
            if(hoursworked == 40){
                System.out.println("Total Salary :"+regularpay);
            }else{
                int extratime = hoursworked%40;
               
                int extraamount = (extratime*overtime);
              
                System.out.println("Total Salary : "+(extraamount+(40*regularpay)));
            
            }
        }

        {       
            int[] arr = {10, 20, 30, 40, 50};
            int temp = arr[0];
            int i = 0;

            while (i < arr.length - 1) {
                arr[i] = arr[i + 1];
                i++;
            }
            
            arr[arr.length - 1] = temp;

            for (int j = 0; j < arr.length; j++) {
                System.out.println(arr[j]);
            }
        }
    }
}