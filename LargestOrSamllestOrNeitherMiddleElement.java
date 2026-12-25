class LargestOrSamllestOrNeitherMiddleElement {
    int n;

    public LargestOrSamllestOrNeitherMiddleElement() {

    }

    public LargestOrSamllestOrNeitherMiddleElement(int n) {
        this.n = n;
    }

    public void largestOrSamllestOrNeitherMiddleElement(int n) {
        String number = String.valueOf(n);

        if (number.length() ==3 )
        {/* if you don't use String.valueOf() it will thow this compile time eroor
         incompatible types: char cannot be converted to String
        */
            if (Integer.parseInt(String.valueOf(number.charAt(1))) >
                    Integer.parseInt(String.valueOf(number.charAt(0))) &&
                    Integer.parseInt(String.valueOf(number.charAt(1))) >
                            Integer.parseInt(String.valueOf(number.charAt(2)))) {
                System.out.println("midel one is Larger");
            } else if (Integer.parseInt(String.valueOf(number.charAt(1))) <
                    Integer.parseInt(String.valueOf(number.charAt(0))) &&
                    Integer.parseInt(String.valueOf(number.charAt(1))) <
                            Integer.parseInt(String.valueOf(number.charAt(2)))) {
                System.out.println("midel one is Smaller");
            } else {
                System.out.println("midel one is neither Smaller or Larger");
            }
        }
        else {
            System.out.println("Enter #3 Digit Number Only !!!!");
        }
    }
}



