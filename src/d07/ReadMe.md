D7 — Hashing (HashMap as a tool)

When: the problem says count / how many times / first unique / seen before / does X exist. Slow way = for every element, scan the whole array again → O(n²). HashMap = go through once, store the count, no need to come back → O(n).

Trick: count first, then use the counts. map.put(x, map.getOrDefault(x, 0) + 1); Key = the thing (number / char). Value = how many times. For "first ..." → loop the STRING / ARRAY again with int i, never map.keySet() (HashMap has no order).

Trap:

map.get(missing) gives null, not 0 → null + 1 or int c = map.get(...) = NullPointerException. Use getOrDefault.
Integer == Integer above 127 is false (cache is -128 to 127) → use .equals(). int == Integer is fine (unboxes).
Space: map with any numbers = O(n); map with only a–z = O(1) (max 26 keys). Loops don't use space, only what you store.
[] → v[0] = ArrayIndexOutOfBounds. null → NullPointerException.


Problems: Highest/Lowest Frequency (Code360) · LC 387 First Unique Character