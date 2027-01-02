
class Solution {
    public int evalRPN(String[] tokens) {

        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < tokens.length; i++) {

            String token = tokens[i];

            if (token.equals("+") ||
                token.equals("-") ||
                token.equals("*") ||
                token.equals("/")) {

                int operand2 = stack.pop();
                int operand1 = stack.pop();

                int result = getRes(operand1, operand2, token);

                stack.push(result);

            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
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
