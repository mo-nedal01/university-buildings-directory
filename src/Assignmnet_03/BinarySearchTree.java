package Assignmnet_03;

public class BinarySearchTree {

    private Node root;

    public BinarySearchTree() {
        this.root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public boolean insert(Building building) {

        if (building == null) {
            return false;
        }

        if (root == null) {
            root = new Node(building);
            return true;
        }

        return insertRecursive(root, building);
    }

    private boolean insertRecursive(Node current, Building building) {

        int id = building.getId();
        int currentId = current.building.getId();

        if (id == currentId) {
            return false;
        }

        if (id < currentId) {

            if (current.left == null) {
                current.left = new Node(building);
                return true;
            }

            return insertRecursive(current.left, building);

        } else {

            if (current.right == null) {
                current.right = new Node(building);
                return true;
            }

            return insertRecursive(current.right, building);
        }
    }

    public Building search(int id) {
        return searchRecursive(root, id);
    }

    private Building searchRecursive(Node current, int id) {

        if (current == null) {
            return null;
        }

        int currentId = current.building.getId();

        if (id == currentId) {
            return current.building;
        }

        if (id < currentId) {
            return searchRecursive(current.left, id);
        } else {
            return searchRecursive(current.right, id);
        }
    }

    public boolean delete(int id) {

        if (search(id) == null) {
            return false;
        }

        root = deleteRecursive(root, id);

        return true;
    }

    private Node deleteRecursive(Node current, int id) {

        if (current == null) {
            return null;
        }

        int currentId = current.building.getId();

        if (id < currentId) {

            current.left = deleteRecursive(current.left, id);

        } else if (id > currentId) {

            current.right = deleteRecursive(current.right, id);

        } else {

            if (current.left == null) {
                return current.right;
            }

            if (current.right == null) {
                return current.left;
            }

            Node successor = findMinNode(current.right);

            current.building = successor.building;

            current.right = deleteRecursive(
                    current.right, successor.building.getId()
            );
        }

        return current;
    }

    private Node findMinNode(Node current) {

        while (current.left != null) {
            current = current.left;
        }

        return current;
    }

    public void inorder() {

        if (isEmpty()) {
            System.out.println("No buildings to display.");
            return;
        }

        inorderRecursive(root);
    }

    public void inorderRecursive(Node current) {

        if (current == null) {
            return;
        }

        inorderRecursive(current.left);

        System.out.println(current.building);

        inorderRecursive(current.right);
    }

    public void preorder() {

        if (isEmpty()) {
            System.out.println("No buildings to display.");
            return;
        }

        preorderRecursive(root);
    }

    public void preorderRecursive(Node current) {

        if (current == null) {
            return;
        }

        System.out.println(current.building);

        preorderRecursive(current.left);

        preorderRecursive(current.right);
    }

    public void postorder() {

        if (isEmpty()) {
            System.out.println("No buildings to display.");
            return;
        }

        postorderRecursive(root);
    }

    public void postorderRecursive(Node current) {

        if (current == null) {
            return;
        }

        postorderRecursive(current.left);

        postorderRecursive(current.right);

        System.out.println(current.building);
    }

    public Integer findMin() {

        
        if (isEmpty()) {
            return null;
        }

        Node current = root;

        while (current.left != null) {
            current = current.left;
        }

        return current.building.getId();
    }

    public Integer findMax() {

        if (isEmpty()) {
            return null;
        }

        Node current = root;

        while (current.right != null) {
            current = current.right;
        }

        return current.building.getId();
    }

    public int countNodes() {
        return countNodesRecursive(root);
    }

    private int countNodesRecursive(Node current) {

        if (current == null) {
            return 0;
        }

        return 1 + countNodesRecursive(current.left)
                + countNodesRecursive(current.right);
    }

    public int height() {
        return heightRecursive(root);
    }

    private int heightRecursive(Node current) {

        if (current == null) {
            return -1;
        }

        return 1 + Math.max(
                heightRecursive(current.left),
                heightRecursive(current.right)
        );
    }
}
