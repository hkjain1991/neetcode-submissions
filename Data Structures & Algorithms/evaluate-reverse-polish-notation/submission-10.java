
class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> strStack = new Stack<>();
        int res = 0;

        for (int i = 0; i < tokens.length; i++) {

            if (isInteger(tokens[i])) {
                strStack.push(Integer.parseInt(tokens[i]));
            } else {

                int oper2 = strStack.pop();
                int oper1 = strStack.pop();

                res = getRes(oper1, oper2, tokens[i]);

                strStack.push(res);
            }
        }
        if(strStack.isEmpty()) {
            return res;
        } else {
            return strStack.pop();
        }
        
    }

    public boolean isInteger(String str) {
        return str.matches("-?\\d+");
    }

    private int getRes(int var1, int var2, String oper) {

        if (oper.equals("+")) {
            return var1 + var2;
        } else if (oper.equals("-")) {
            return var1 - var2;
        } else if (oper.equals("*")) {
            return var1 * var2;
        } else {
            return var1 / var2;
        }
    }
}
