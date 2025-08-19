public class TravelPassEligibility {
        public static void main(String[] args) {
            int age = 58;
            String gender = "Female";
            boolean alreadyHasPass = false;

            boolean isSenior = age >= 60;
            boolean isWomanSenior = gender.equals("Female") && age >= 55;
            boolean notAlreadyHasPass = !alreadyHasPass;

            boolean isEligible = (isSenior || isWomanSenior) && notAlreadyHasPass;

            System.out.println("isSenior: " + isSenior);
            System.out.println("isWomanSenior: " + isWomanSenior);
            System.out.println("notAlreadyHasPass: " + notAlreadyHasPass);
            System.out.println("isEligible: " + isEligible);
        }
    }


