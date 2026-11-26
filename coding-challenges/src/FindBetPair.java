

void main() {
    final int[] stakes1 = {1000, 2000, 3000, 4000};
    final int target1 = 7000;

    final int[] stakes2 = {1500, 2500, 4000, 6000};
    final int target2 = 6500;

    int[] stakes3 = {1000, 2000};
    int target3 = 2000;

    int[] stakes4 = {2000, 2000, 5000};
    int target4 = 4000;

    int[] stakes5 = {4000, 1500, 6000, 2500};
    int target5 = 6500;

    int[] stakes6 = {1000, 2000, 3000};
    int target6 = 7000;

    int[] stakes7 = {};
    int target7 = 4000;

    System.out.println(Arrays.toString(findBetPairSorting(stakes7, target6)));
}

record Item(int stake, int originalIndex){};

private int[] findBetPairSorting(final int[] stakes, final int target) {
    ArrayList<Item> list = new ArrayList<>();
    if (stakes.length <2){
        return new int[]{};
    }

    for (int i = 0; i < stakes.length; i++) {
        list.add(new Item(stakes[i],i));
    }

    list.sort((a,b)->Integer.compare(a.stake(),b.stake()));

    int index1 = 0;
    int index2 = list.size() -1;

    while(index1!=index2){
        final int total = list.get(index1).stake() + list.get(index2).stake();
        if(total == target){
            return new int[]{ list.get(index1).originalIndex(), list.get(index2).originalIndex()};
        }
        else if(total > target){
            index2--;
        }
        else {
            index1++;
        }
    }
    return new int[]{};
}

public static int[] findBetPair(final int[] stakes, final int target) {
    for (int firstNum = 0; firstNum < stakes.length; firstNum++) {
        for (int secondNum = firstNum + 1; secondNum < stakes.length; secondNum++) {
            if (stakes[firstNum] + stakes[secondNum] == target) {
                return new int[]{firstNum, secondNum};
            }
        }
    }
    return new int[]{};
}

public static int[] findBetPairBST(final int[] stakes, final int target) {
    // Add all items to the BST
    BST bst = new BST();
    for (int i = 0; i < stakes.length; i++) {
        bst.addItem(stakes[i], i);
    }

    for (int firstNum = 0; firstNum < stakes.length; firstNum++) {
        final int stakeToFind = target - stakes[firstNum];
        final int[] searchResult = bst.search(stakeToFind);

        for (int sr = 0; sr < searchResult.length; sr++) {
            if (searchResult[sr] != firstNum) {
                return new int[]{firstNum, searchResult[sr]};
            }
        }
    }
    return new int[]{};
}

static class Node {
    public Node leftChild;
    public Node rightChild;
    public int stake;
    public ArrayList<Integer> indices;

    Node(Node leftChild, Node rightChild, int stake, ArrayList<Integer> indices) {
        this.leftChild = leftChild;
        this.rightChild = rightChild;
        this.stake = stake;
        this.indices = indices;
    }
}

static class BST {
    Node root;

    public BST() {
        root = null;
    }

    void addItem(int stake, int index) {
        root = addItem(root, stake, index);
    }

    private Node addItem(Node root, int stake, int index) {
        if (root == null) {
            return new Node(null, null, stake,
                    new ArrayList<>(List.of(index)));
        }

        if (stake < root.stake) {
            root.leftChild = addItem(root.leftChild, stake, index);
        } else if (stake > root.stake) {
            root.rightChild = addItem(root.rightChild, stake, index);
        } else {
            root.indices.add(index);
        }

        return root;
    }

    int[] search(int stake) {
        return search(root, stake);
    }

    private int[] search(Node root, int stake) {
        if (root == null) {
            return new int[]{};
        }

        if (root.stake == stake) {
            return root.indices.stream()
                    .mapToInt(Integer::intValue)
                    .toArray();
        }

        if (root.stake > stake) {
            return search(root.leftChild, stake);
        }

        return search(root.rightChild, stake);
    }
}