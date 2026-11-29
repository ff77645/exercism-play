import java.util.*;

class DiamondPrinter {

    List<String> printToList(char a) {
        if(a == 'A') return List.of("A");
        int startCharCode = (int)'A';
        int endCharCode = (int)a;
        int charLen = endCharCode - startCharCode;
        int size = charLen * 2 + 1;
        List<String> list = new ArrayList<>();
        for(int i = 0;i < size;i++){
            int wordIndex = Math.abs(size / 2 - i);
            StringBuilder sb = new StringBuilder();
            for(int idx = 0;idx < size;idx++){
                int charCode = startCharCode + i;
                if(i > size / 2){
                    charCode = startCharCode + Math.abs(i - size + 1);
                }
                char str = idx == wordIndex || (size - idx - 1) == wordIndex ? (char)charCode : ' ';
                sb.append(str);
            }
            list.add(sb.toString());
        }
        return list;
    }

}
