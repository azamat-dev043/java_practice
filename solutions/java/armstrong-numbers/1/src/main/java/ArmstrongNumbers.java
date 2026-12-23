class ArmstrongNumbers {

    boolean isArmstrongNumber(int numberToCheck) {
        String text = String.valueOf(numberToCheck);
        int length = text.length();
        double sum = 0;

        for (int i = 0; i < length; i++) {
            int digit = text.charAt(i) - '0';
            sum = sum + Math.pow(digit, length);
        }

        return sum == numberToCheck;
    }

}
