class SegmentTree {
    int sum;
    final SegmentTree leftTree;
    final SegmentTree rightTree;
    final int left;
    final int right;

    public SegmentTree(int[] nums) {
        this.left = 0;
        this.right = nums.length - 1;
        if (nums.length == 1){
            this.sum = nums[0];
            this.leftTree = null;
            this.rightTree = null;
        } else {
            int mid = (this.left + this.right)/2;
            this.leftTree = buildSegmentTree(nums, this.left, mid);
            this.rightTree = buildSegmentTree(nums, mid + 1, this.right);
            this.sum = this.leftTree.sum + this.rightTree.sum;
        };
    }

    private SegmentTree(int sum, SegmentTree leftTree, SegmentTree rightTree, int left, int right) {
        this.sum = sum;
        this.leftTree = leftTree;
        this.rightTree = rightTree;
        this.left = left;
        this.right = right;
    }

    private SegmentTree buildSegmentTree(int[] nums, int left, int right) {
        if (left == right) {
            return new SegmentTree(nums[left], null, null, left, right);
        } else {
            int mid = (left + right)/2;
            SegmentTree leftTree = buildSegmentTree(nums, left, mid);
            SegmentTree rightTree = buildSegmentTree(nums, mid + 1, right);
            int sum = leftTree.sum + rightTree.sum;
            return new SegmentTree(sum, leftTree, rightTree, left, right);
        }
    }

    public void update(int index, int val) {
        update(this, index, val);
    }

    private void update(SegmentTree cur, int index, int val) {
        if (index == cur.left && cur.left == cur.right) {
            cur.sum = val;
            return;
        }
        int mid = (cur.left + cur.right)/2;
        if (index <= mid){
            update(cur.leftTree, index, val);
        } else {
            update(cur.rightTree, index, val);
        }
        cur.sum = cur.leftTree.sum + cur.rightTree.sum;
    }

    public int query(int L, int R) {
        return query(this, L, R);
    }

    private int query(SegmentTree cur, int L, int R) {
        if (L == cur.left && R == cur.right) {
            return cur.sum;
        }
        int mid = (cur.left + cur.right)/2;
        if (R <= mid) {
            return query(cur.leftTree, L, R);
        } else if (L > mid) {
            return query(cur.rightTree, L, R);
        } else {
            return query(cur.leftTree, L, mid) + query(cur.rightTree, mid + 1, R);
        }
    }
}
