class IsbnVerifier {

    boolean isValid(String stringToVerify) {
        stringToVerify = stringToVerify.replace("-","");
        if(stringToVerify.length() != 10) return false;
        if(!stringToVerify.matches("^\\d{9}[\\dX]$")) return false;
        int sum = 0;
        char[] charArr = stringToVerify.toCharArray();
        for(int index = 0;index < 10;index++){
            char cha = charArr[index];
            int val = cha == 'X' ? 10 : Character.getNumericValue(cha);

            sum += val * (10 - index);
        }

        return sum % 11 == 0;
    }

}
