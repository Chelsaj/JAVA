public class ArhthmeticOpp {
    public static void main(String[] args){
         //arhtmetic operators
        // +,-, *, /, %(modulus/Remainder)
        // ++ = increases the value by 1
        // -- = decreases the value by 1
        int numCake = 12;
        numCake += 8; //(+=) add 8, - does the opposite, same goes for all other operators

        //order of operations, PEMDAS, goes left to right
        int exersice1 = 5*(10-4)+4/2;
        int exeresice2= 5%2-(4*2-1);
        int exercise3 = 5*4%3-2+1;  
        
        double salaryOne = 2000.00;
        double salaryTwo = 1500.00;
        double salaryUpdate = salaryOne + salaryTwo;

        boolean salaryChange = salaryUpdate == salaryTwo;
        boolean salaryChangeTwo = salaryUpdate != salaryTwo;

        //Equal too
        double recommendedWaterIntake = 8;
        double daysInChallenge = 30;
        double yourWaterIntake = 235.5;
        double totalRecommendedAmount = recommendedWaterIntake * daysInChallenge;
        boolean isChallengeComplete = yourWaterIntake >= totalRecommendedAmount;

        //test .equals = comare two strings
        String line1 = "Paul";
        String line2 = "Paul";

        //concatenation = joining two strings together
        int avg = 1;
        String movies = "I am watching avengers part: " + avg;

        //final keyword will never change 
        final int yearBorn = 2001;
        //yearBorn = 2002; will not work, final keyword will not change the value


        System.out.println(numCake);
        System.out.println(exersice1);
        System.out.println(exeresice2);
        System.out.println(exercise3);
        //greater than, less than, gives boolean value
        System.out.println(numCake > exersice1);

        //equal to, not equal to
        System.out.println(salaryChangeTwo);
        System.out.println(salaryChange);

        //<=, >=
        System.out.println(isChallengeComplete);

        //test .equals = comare two strings
        System.out.println(line1.equals(line2));

        //concatenation = joining two strings together
        System.out.println("I am watching avengerts part: " + recommendedWaterIntake);
        System.out.println(movies);

        //final 
        System.out.println(yearBorn);
    }
    
}
