class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
         Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < position.length; i++) {
            map.put(position[i], speed[i]);
        }

        Arrays.sort(position);                    
        Stack<Double> stack = new Stack<>();       

        for (int i = position.length - 1; i >= 0; i--) {  
            int p = position[i];
            double time = (double) (target - p) / map.get(p);

            if (stack.isEmpty() || time > stack.peek()) {
                stack.push(time);                  
            }
        }
        return stack.size();
    
    }
}
