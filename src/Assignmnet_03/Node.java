package Assignmnet_03;

public class Node {
    
    Building building;
    Node left;
    Node right;

    public Node(Building building) {
        this.building = building;
        this.left = null;
        this.right = null;
    }
}