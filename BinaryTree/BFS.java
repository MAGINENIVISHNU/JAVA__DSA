import java.util.*;

class TreeNode {
    int val;
    TreeNode left, right;

    TreeNode(int val) {
        this.val = val;
        left = right = null;
    }
}

public class BFS {

    // Build tree iteratively from an array of Integer (null means missing),
    // using sequential level-order assignment (queue-based).
    static TreeNode buildFromArrayIterative(Integer[] arr) {
        int n = arr.length;
        if (n == 0 || arr[0] == null) return null;

        TreeNode root = new TreeNode(arr[0]);
        Queue<TreeNode> q = new LinkedList<>();
        q.offer(root);

        int i = 1; // next token index
        while (!q.isEmpty() && i < n) {
            TreeNode parent = q.poll();

            // left child
            if (i < n) {
                Integer leftVal = arr[i++];
                if (leftVal != null) {
                    TreeNode leftNode = new TreeNode(leftVal);
                    parent.left = leftNode;
                    q.offer(leftNode);
                }
            }

            // right child
            if (i < n) {
                Integer rightVal = arr[i++];
                if (rightVal != null) {
                    TreeNode rightNode = new TreeNode(rightVal);
                    parent.right = rightNode;
                    q.offer(rightNode);
                }
            }
        }
        return root;
    }

   
   public static int maxLevelSum(TreeNode root) {
        
     //write your code here
    int level=0;
    if(root==null){
        return 0;
    }
    int l=0;
    Queue<TreeNode>q=new LinkedList<>();
    q.add(root);
    int max=0;
    int result=0;
    while(!q.isEmpty()){
        l++;
        int levelsum=0;
        level=q.size();
        for(int i=0;i<level;i++){
        TreeNode cur=q.poll();
            levelsum+=cur.val;
            if(cur.left!=null){
                q.add(cur.left);
            }
            if(cur.right!=null){
                q.add(cur.right);
            }
        }
        if(max<levelsum){
            max=levelsum;
            result=l;
        }
        
    }
    return result;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Integer[] arr = new Integer[n];

        for (int i = 0; i < n; i++) {
            String tok = sc.next();
            if (tok.equalsIgnoreCase("null"))
                arr[i] = null;
            else {
                try {
                    arr[i] = Integer.parseInt(tok);
                } catch (NumberFormatException e) {
                    arr[i] = null;
                }
            }
        }
        TreeNode root = buildFromArrayIterative(arr);
        System.out.println(maxLevelSum(root));
        
        sc.close();
    }
}
