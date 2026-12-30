class Solution {
    public boolean isEvenOddTree(TreeNode root) {
        if (root == null) return true;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        int lvl = 0;

        while (!q.isEmpty()) {
            int size = q.size();
            List<Integer> temp = new ArrayList<>();

            while (size-- > 0) {
                TreeNode curr = q.poll();

                temp.add(curr.val);

                if (curr.left != null) {
                    q.add(curr.left);
                }

                if (curr.right != null) {
                    q.add(curr.right);
                }
            }

            for (int i = 0; i < temp.size(); i++) {

                if (lvl % 2 == 0) {
                    if (temp.get(i) % 2 == 0) {
                        return false;
                    }

                    if (i > 0 && temp.get(i) <= temp.get(i - 1)) {
                        return false;
                    }
                } 
                else {
                    if (temp.get(i) % 2 != 0) {
                        return false;
                    }

                    if (i > 0 && temp.get(i) >= temp.get(i - 1)) {
                        return false;
                    }
                }
            }

            temp.clear();
            lvl++;
        }

        return true;
    }
}