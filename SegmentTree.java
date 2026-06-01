public class SegmentTree {

    static final long NEG_INF = Long.MIN_VALUE;

    long[] tree;
    int n;

    SegmentTree(int n) {
        this.n = n;
        tree = new long[4 * n];
    }

    long queryMax(int node,int lo,int hi,int l,int r) {

        // No Overlap
        if (r < lo || hi < l)
            return NEG_INF;

        // Full Overlap
        if (l <= lo && hi <= r)
            return tree[node];

        // Partial Overlap
        int mid = (lo + hi) / 2;

        long left =queryMax(2 * node,lo,mid,l,r);

        long right =queryMax(2 * node + 1, mid + 1, hi, l, r);

        return Math.max(left, right);
    }
    void build(int node,int lo,int hi,long[] arr) {

        if (lo == hi) {
            tree[node] = arr[lo];
            return;
        }

        int mid = (lo + hi) / 2;

        build(2 * node, lo, mid, arr);
        build(2 * node + 1, mid + 1, hi, arr);

        tree[node] = Math.max(tree[2 * node],tree[2 * node + 1]);
    }
    public static void main(String[] args) {

        long[] arr = {
                68, 74, 71, 79,
                83, 77, 72, 81
        };

        SegmentTree st =new SegmentTree(arr.length);

        st.build(1, 0, arr.length - 1, arr);

        long ans =
                st.queryMax(1,0,arr.length - 1,2,6);

        System.out.println("Range-Max [3..7] = " + ans);
    }
}