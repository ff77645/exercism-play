import java.util.List;
import java.util.ArrayList;

class HandshakeCalculator {

    Signal[] arr = {Signal.WINK,Signal.DOUBLE_BLINK,Signal.CLOSE_YOUR_EYES,Signal.JUMP,};

    List<Signal> calculateHandshake(int number) {
        String binaryStr = Integer.toBinaryString(number);
        int len = binaryStr.length();
        List<Signal> list = new ArrayList<>();
        for(int idx = 0;idx < len;idx++){
            int endIndex = len - idx;
            int startIndex = endIndex - 1;
            String str = binaryStr.substring(startIndex,endIndex);
            if(str.equals("1")){
                if(idx < 4) list.add(arr[idx]);
                else if(idx == 4) {
                    list = list.reversed();
                    break;
                }
            }
        }
        return list;
    }

}
