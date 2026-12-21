//LeetCode 690 — Employee Importance
/*Approach: DFS (Depth First Search)
Each employee has:
- id: Unique employee ID.
- importance: Importance value.
- subordinates: List of IDs of direct subordinates.
We need to calculate the total importance of an employee and all their subordinates, including subordinates at every level.
1. Find the employee with the given ID.
2. Add their importance to the total.
3. Recursively visit every subordinate.
4. Return the accumulated importance.
Complexity Analysis
- Time Complexity: (O(n)) — Each employee is visited once.
- Space Complexity: (O(n)) — HashMap storage and recursion stack in the worst case.
*/
class Solution {
    public int getImportance(List<Employee> employees, int id) {
        Map<Integer, Employee> map = new HashMap<>();

        for (Employee emp : employees) {
            map.put(emp.id, emp);
        }

        return dfs(map, id);
    }

    private int dfs(Map<Integer, Employee> map, int id) {
        Employee emp = map.get(id);

        int total = emp.importance;

        for (int subId : emp.subordinates) {
            total += dfs(map, subId);
        }

        return total;
    }
}
