class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int[] stack = new int[asteroids.length];
        int top = -1;

        for (int a : asteroids) {
            boolean alive = true;

            while (alive && a < 0 && top >= 0 && stack[top] > 0) {
                if (stack[top] < -a) {
                    // Top asteroid is smaller and explodes; incoming asteroid keeps moving left
                    top--;
                } else if (stack[top] == -a) {
                    // Both are the same size and explode
                    top--;
                    alive = false;
                } else {
                    // Incoming asteroid is smaller and explodes
                    alive = false;
                }
            }

            if (alive) {
                stack[++top] = a;
            }
        }

        int[] result = new int[top + 1];
        System.arraycopy(stack, 0, result, 0, top + 1);
        return result;
    }
}