class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> stk = new Stack<>();
        for (int i = 0; i < asteroids.length; i++) {
            boolean alive = true;
            while (!stk.isEmpty() && stk.peek() > 0 && asteroids[i] < 0) {
                if (Math.abs(asteroids[i]) > Math.abs(stk.peek())) {
                    stk.pop();
                } else if (Math.abs(asteroids[i]) == Math.abs(stk.peek())) {
                    stk.pop();
                    alive = false;
                    break;
                } else {
                    alive = false;
                    break;
                }
            }
            if (alive) {
                stk.push(asteroids[i]);
            }
        }
        int[] arr = new int[stk.size()];
        int i = 0;
        for (int s : stk) {
            arr[i] = s;
            i++;
        }
        return arr;
    }
}