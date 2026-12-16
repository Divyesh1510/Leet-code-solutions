import java.util.TreeMap;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) {
            return false;
        }

        // Count card frequencies in sorted order
        TreeMap<Integer, Integer> countMap = new TreeMap<>();
        for (int card : hand) {
            countMap.put(card, countMap.getOrDefault(card, 0) + 1);
        }

        while (!countMap.isEmpty()) {
            // Always start a new group from the smallest available card
            int startCard = countMap.firstKey();
            int groupsToForm = countMap.get(startCard);

            // Attempt to form 'groupsToForm' consecutive sequences of length 'groupSize'
            for (int i = 0; i < groupSize; i++) {
                int currentCard = startCard + i;
                int currentCount = countMap.getOrDefault(currentCard, 0);

                if (currentCount < groupsToForm) {
                    return false;
                }

                if (currentCount == groupsToForm) {
                    countMap.remove(currentCard);
                } else {
                    countMap.put(currentCard, currentCount - groupsToForm);
                }
            }
        }

        return true;
    }
}