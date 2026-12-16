class Solution {
    public String decodeString(String s) {
        /*
        idea: use a stack to store number of times and another to store the alphabet. when we 
        encounter ], we pop the alphabet, append the old string to a string builder, and pop the 
        number of times, and append itself that number of times
        */
        int len = s.length();
        Deque<Integer> times = new ArrayDeque<>();
        Deque<StringBuilder> components = new ArrayDeque<>();
        StringBuilder res = new StringBuilder();

        int ind = 0;
        while (ind < len) {
            // 4 possible chars: alphabet, digit, [ and ]
            char cur = s.charAt(ind);
            if (Character.isDigit(cur)) {
                StringBuilder tmp = new StringBuilder();
                while (ind < len && Character.isDigit(s.charAt(ind))) {
                    tmp.append(s.charAt(ind));
                    ind++;
                }
                times.push(Integer.parseInt(new String(tmp)));
                components.push(new StringBuilder());
                continue;
            }
            else if (Character.isLetter(cur)) {
                if (times.isEmpty()) res.append(cur);
                else {
                    StringBuilder sb = components.pop();
                    sb.append(cur);
                    components.push(sb);
                }                
            }
            else if (cur == ']') {
                int time = times.pop();
                StringBuilder component = components.pop();

                StringBuilder tmp = new StringBuilder();
                // repeat the current result string time times
                for (int i = 0; i< time; i++) tmp.append(component);
                
                if (times.isEmpty()) res.append(tmp);
                else {
                    StringBuilder next = components.pop();
                    next.append(tmp);
                    components.push(next);
                }
            }
            ind++;
        }

        return new String(res);
    }
}