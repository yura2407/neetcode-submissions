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
        if (index == this.left && this.left == this.right) {
            this.sum = val;
            return;
        }
        int mid = (this.left + this.right)/2;
        if (index <= mid){
            this.leftTree.update(index, val);
        } else {
            this.rightTree.update(index, val);
        }
        this.sum = this.leftTree.sum + this.rightTree.sum;
    }

    public int query(int L, int R) {
        return query(this, L, R);
    }

    private int query(SegmentTree cur, int L, int R) {
        if (L == this.left && R == this.right) {
            return this.sum;
        }
        int mid = (this.left + this.right)/2;
        if (R <= mid) {
            return this.leftTree.query(L,R);
        } else if (L > mid) {
            return this.rightTree.query(L,R);
        } else {
            return this.leftTree.query(L, mid) + this.rightTree.query(mid + 1, R);
        }
    }
}
