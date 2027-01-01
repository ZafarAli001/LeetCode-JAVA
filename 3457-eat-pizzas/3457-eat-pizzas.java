class Solution {
    public long maxWeight(int[] pizzas) {
        int n = pizzas.length;
        Arrays.sort(pizzas);

        int days = n/4;
        
        int oddDays = (days + 1)/2;
        int evenDays = days/2;
        long totalWeight = 0;
        int idx = n-1;

        for(int i = 0;i<oddDays;i++){
            totalWeight += pizzas[idx];
            idx--;
        }

        for(int i =0;i<evenDays;i++){
            idx--; // sacrifice the largest one 
            totalWeight += pizzas[idx];
            idx--;
        }
        return totalWeight;
    }
}