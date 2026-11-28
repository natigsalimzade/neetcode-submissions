class MinStack {

    static Stack<Integer> stack;
    static int min;
    
    public MinStack() {
        stack = new Stack<>();
    }

    public void push(int val) {
        if(stack.isEmpty()){
            min = val;
        } else {
            if(val < min){
                min = val;
            }
        }
        stack.push(val);
    }

    public void pop() {
       int val = stack.pop();
       if(!stack.isEmpty() && val == min){
           min = stack.peek();
           for(int n : stack){
               if(n < min){
                   min = n;
               }
           }
       }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return min;
    }
}
