class CollatzCalculator {

    int computeStepCount(int start) {
        if(start < 1) throw new IllegalArgumentException("Only positive integers are allowed");
        int step = 0;
        int value = start;
        while(value > 1){
            step++;
            if(value % 2 == 0) value /= 2;
            else value = value * 3 + 1;
        }
        return step;
    }

}
