class Solution {
    public String simplifyPath(String path) {
        /*
        idea: use a stack to build the path, at the end, reverse the stack and build the command off
        if. first we build the command
        */
        
        Deque<String> commands = new ArrayDeque<>();

        String[] cs = path.split("/");
        for (String c: cs) { 
            if (c.equals("")) continue;
            else if (c.equals(".")) {
                continue;
            }
            else if (c.equals("..")) {
                if (!commands.isEmpty()) commands.pop();
            }
            else {
                commands.push(c);
            }
        }

        if (commands.isEmpty()) return "/";

        StringBuilder sb = new StringBuilder();
        while (!commands.isEmpty()){
            sb.append("/");
            sb.append(commands.pollLast());
        }
        return new String(sb);
    }
}