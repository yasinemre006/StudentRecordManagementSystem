/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package student.record.management.system;

/**
 *
 * @author Lenovo
 */
public class StudentRecordManagementSystem {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    BinarySearchTree tree = new BinarySearchTree();

    // INSERT
    System.out.println("===== INSERT =====");

    tree.insert(50);
    tree.insert(30);
    tree.insert(70);
    tree.insert(20);
    tree.insert(40);
    tree.insert(60);
    tree.insert(80);
    tree.insert(35);
    tree.insert(45);
    tree.insert(55);
    tree.insert(65);

    System.out.println("Students inserted successfully!");

    // EMPTY
    System.out.println("\n===== EMPTY CHECK =====");
    System.out.println("Is Empty: " + tree.isEmpty());

    // TRAVERSALS
    System.out.println("\n===== TRAVERSALS =====");

    System.out.print("Preorder: ");
    tree.preorder();

    System.out.print("Inorder: ");
    tree.inorder();

    System.out.print("\nPostorder: ");
    tree.postorder();

    // SEARCH
    System.out.println("\n===== SEARCH =====");

    System.out.println("Search 40: " + tree.search(40));
    System.out.println("Search 99: " + tree.search(99));

    // MIN AND MAX
    System.out.println("\n===== MIN AND MAX =====");

    System.out.println("Minimum: " + tree.findMin());
    System.out.println("Maximum: " + tree.findMax());

    // COUNT
    System.out.println("\n===== TREE INFORMATION =====");

    System.out.println("Total Nodes: " + tree.countNodes());
    System.out.println("Leaf Count: " + tree.countLeaves());
    System.out.println("Tree Height: " + tree.getHeight());

    // DELETE LEAF
    System.out.println("\n===== DELETE LEAF =====");

    tree.delete(20);
    System.out.print("After deleting 20: ");
    tree.inorder();

    // DELETE NODE WITH ONE CHILD
    System.out.println("\n===== DELETE ONE CHILD =====");

    tree.delete(60);
    System.out.print("After deleting 60: ");
    tree.inorder();

    // DELETE NODE WITH TWO CHILDREN
    System.out.println("\n===== DELETE TWO CHILDREN =====");

    tree.delete(50);
    System.out.print("After deleting 50: ");
    tree.inorder();

    // FINAL INFORMATION
    System.out.println("\n===== FINAL TREE =====");

    System.out.println("Total Nodes: " + tree.countNodes());
    System.out.println("Leaf Count: " + tree.countLeaves());
    System.out.println("Tree Height: " + tree.getHeight());

    System.out.println("\nNew Root: " + tree.getRoot().getStudentID());
    }
    
}
