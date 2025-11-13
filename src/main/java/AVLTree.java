/**
 * AVLTree.java creates an AVL Tree to manage several book orders. It uses inserting,
 * searching, and removing orders while keeping the tree balanced.
 *
 * @author Brayden Robertson, Kameron Arceneaux, Carson Lewis, and Jakobe Allen
 */

public class AVLTree {
    // Root node of the AVL tree
    private Node root;

    // Prints node names in a in-order traversal
    public void inOrder(Node node) {
        if (node != null) {
            inOrder(node.getLeft());
            System.out.println(node.getName() + " ");
            inOrder(node.getRight());
        }
    }

    // Finds a node by its ID
    public Node findById(int id, Node node) {
        if (node == null) return null;
        if (id > node.getId()) return findById(id, node.getRight());
        if (id < node.getId()) return findById(id, node.getLeft());
        return node;
    }

    // Inserts a new node with the given ID and name
    public void insert(int id, String name) {
        if (root == null) {
            root = new Node (id, name);
            System.out.println("The height of the tree is: " + root.getHeight());
            System.out.println("The number of nodes: " + countOfNodes(root));
            return;
        }
        if (findById(id, root) != null) {
            System.out.println("An order with this ID already exists. Please use a different ID.");
            return;
        }
        root = insert(root, id, name);
        System.out.println("The height of the tree is: " + root.getHeight());
        System.out.println("The countOfNodes of nodes: " + countOfNodes(root));
    }

    // Inserts a node in the tree
    private Node insert(Node node, int id, String name) {
        if (node == null) return new Node(id, name);

        if (id < node.getId()) {
            node.setLeft(insert(node.getLeft(), id, name));
        } else if (id > node.getId()) {
            node.setRight(insert(node.getRight(), id, name));
        } else {
            node.setName(name);
        }

        updateHeight(node);
        return balance(node);
    }

    // Performs a right rotation to balance the tree
    public Node rightRotation(Node x) {
        Node y = x.getLeft();
        Node temp = y.getRight();
        y.setRight(x);
        x.setLeft(temp);

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // Performs a left rotation to balance the tree
    public Node leftRotation(Node x) {
        Node y = x.getRight();
        Node temp = y.getLeft();
        y.setLeft(x);
        x.setRight(temp);

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    // Balances the tree at the given node
    public Node balance(Node node) {
        updateHeight(node);
        int bf = calcBf(node);

        if (bf < -1) {
            if (calcBf(node.getRight()) > 0) {
                node.setRight(rightRotation(node.getRight()));
            }
            return leftRotation(node);
        } else if (bf > 1) {
            if (calcBf(node.getLeft()) < 0) {
                node.setLeft(leftRotation(node.getLeft()));
            }
            return rightRotation(node);
        }
        return node;
    }

    // Updates the height of the node based on its children
    public int updateHeight(Node node) {
        if (node == null) return -1;
        int leftHeight = (node.getLeft() != null) ? node.getLeft().getHeight() : 0;
        int rightHeight = (node.getRight() != null) ? node.getRight().getHeight() : 0;
        node.setHeight(1 + Math.max(leftHeight, rightHeight));
        return node.getHeight();
    }

    // Calculates the balance factor of the node
    public int calcBf(Node node) {
        int leftHeight = (node.getLeft() != null) ? node.getLeft().getHeight() : 0;
        int rightHeight = (node.getRight() != null) ? node.getRight().getHeight() : 0;
        return leftHeight - rightHeight;
    }

    // Removes a node by its ID
    public void remove(int id) {
        if (root == null){
            System.out.println("The tree is empty. No nodes to remove");
            return;
        }
        root = removeNode(root, id);
        if (root != null) {
            System.out.println("The height of the tree is: " + root.getHeight());
            System.out.println("The number of nodes in tree: " + countOfNodes(root));
        }
        else {
            System.out.println("The tree is empty after removal");
        }
    }

    // Removes a node from the tree
    private Node removeNode(Node node, int id) {
        if (node == null) {
            System.out.println("Node not found.");
            return null;
        }

        if (id < node.getId()) {
            node.setLeft(removeNode(node.getLeft(), id));
        } else if (id > node.getId()) {
            node.setRight(removeNode(node.getRight(), id));
        } else {
            // Finds the node to be deleted
            if (node.getLeft() == null || node.getRight() == null) {
                node = (node.getLeft() != null) ? node.getLeft() : node.getRight();
            } else {
                Node mostLeftChild = findMostLeftChild(node.getRight());
                node.setId(mostLeftChild.getId());
                node.setName(mostLeftChild.getName());
                node.setRight(removeNode(node.getRight(), mostLeftChild.getId()));
            }
        }

        if (node != null) {
            node = balance(node);
        }
        return node;
    }

    // Finds the most left child of the given node
    public Node findMostLeftChild(Node node) {
        Node current = node;
        while (current.getLeft() != null) {
            current = current.getLeft();
        }
        return current;
    }

    // Finds the most right child of the given node
    public Node findMostRightChild(Node node) {
        Node current = node;
        while (current.getRight() != null) {
            current = current.getRight();
        }
        return current;
    }

    // Returns the root node of the tree
    public Node getRoot() {
        return root;
    }

    /**
     * Method that counts the number of nodes in a subtree/tree.
     *
     * If you pass in the root, it counts the number of nodes in the entire tree.
     */
    public int countOfNodes(Node current) {
        if (current == null) return 0;
        return 1 + countOfNodes(current.getLeft()) + countOfNodes(current.getRight());
    }
}

/*
Class representing a Node in an AVL Tree.

Contains information from left and right points, order ID and order title.
 */
class Node {
    private int id;
    private Node left;
    private Node right;

    private int height;
    private String name;

    public Node(int id, String name) {
        this.id = id;
        this.name = name;
        this.height = 1;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Node getLeft() {
        return left;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public Node getRight() {
        return right;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}
