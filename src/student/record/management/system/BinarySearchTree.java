/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student.record.management.system;

import java.util.LinkedList;
import java.util.Queue;

/**
 *
 * @author Lenovo
 */
public class BinarySearchTree {
private Node root; 
public boolean isEmpty(){
return root ==null;
}
public void insert(int studentID) {
    Node newNode = new Node(studentID);

    if (root == null) {
        root = newNode;
        return;
    }

    Node current = root;

    while (true) {

        if (studentID < current.getStudentID()) {

            if (current.getLeft() == null) {
                current.setLeft(newNode);
                newNode.setParent(current);
                return;
            }

            current = current.getLeft();

        } else if (studentID > current.getStudentID()) {

            if (current.getRight() == null) {
                current.setRight(newNode);
                newNode.setParent(current);
                return;
            }

            current = current.getRight();

        } else {
            return;
        }
    }

}public Node search(int studentID){
 if(isEmpty()){
 return null;
}
 return postorderSearch(root,studentID);
}
private Node postorderSearch(Node current, int studentID){
if(current==null){
return null;
}
Node result = postorderSearch(current.getLeft(),studentID);
if(result!=null){
 return result;
}
result = postorderSearch(current.getRight(),studentID);
if(result!=null){
 return result;
}
if(current.getStudentID()==studentID){
return current;
}
return null;
}private Node findMinNode(Node node) {

    while (node.getLeft() != null) {
        node = node.getLeft();
    }

    return node;

}
public int findMin() {

    if (isEmpty()) {
        return -1;
    }

    Node current = root;

    while (current.getLeft() != null) {
        current = current.getLeft();
    }

    return current.getStudentID();
}
public int findMax() {
    if (isEmpty()) {
        return -1;
    }

    Node current = root;
    while (current.getRight() != null) {
        current = current.getRight();
    }
    return current.getStudentID();
}public int countNodes(){
return countNodesRecursive(root);    
}
private int countNodesRecursive(Node current) {
if (current == null) {
        return 0;
    }
return 1 + countNodesRecursive(current.getLeft()) + countNodesRecursive(current.getRight());
}
public int countLeaves() {
    return countLeavesRecursive(root);
}
private int countLeavesRecursive(Node current) {
if (current == null) {
        return 0;
    }    
if (current.getLeft() == null && current.getRight() == null) {
        return 1;
    }
return countLeavesRecursive(current.getLeft()) + countLeavesRecursive(current.getRight());
}
public int getHeight() {
    return getHeightRecursive(root);
}
private int getHeightRecursive(Node current) {
if (current == null) {
        return -1;
    }  
int leftHeight = getHeightRecursive(current.getLeft());
int rightHeight = getHeightRecursive(current.getRight());
return 1 + Math.max(leftHeight, rightHeight);
}
public void preorder(){
   preorder(root);
}
private void preorder(Node node) {
 if (node == null) {
        return;
    }
 System.out.println(node.getStudentID()+ " ");
 preorder(node.getLeft());
 preorder(node.getRight());
 
}
public void inorder() {
    inorder(root);
}
private void inorder(Node node) {
 if (node == null) {
        return;
    }
 inorder(node.getLeft());

    System.out.print(node.getStudentID() + " ");

    inorder(node.getRight());
}
public void postorder(){
postorder(root);    
}
private void postorder(Node node){
if (node == null) {
        return;
    }
postorder(node.getLeft());
postorder(node.getRight());
System.out.println(node.getStudentID());
}
public void delete(int studentID) {

    Node node = search(studentID);

    if (node == null) {
        System.out.println("Student not found!");
        return;
    }

    deleteNode(node);

    System.out.println("Student deleted successfully!");
}
private void deleteNode(Node node) {

   
    if (node.getLeft() == null && node.getRight() == null) {

        if (node == root) {
            root = null;
        }
        else if (node == node.getParent().getLeft()) {
            node.getParent().setLeft(null);
        }
        else {
            node.getParent().setRight(null);
        }
    }

   
    else if (node.getLeft() == null || node.getRight() == null) {

        Node child;

        if (node.getLeft() != null) {
            child = node.getLeft();
        }
        else {
            child = node.getRight();
        }

        if (node == root) {
            root = child;
            child.setParent(null);
        }
        else if (node == node.getParent().getLeft()) {
            node.getParent().setLeft(child);
            child.setParent(node.getParent());
        }
        else {
            node.getParent().setRight(child);
            child.setParent(node.getParent());
        }
    }

   
    else {

        Node successor = findMinNode(node.getRight());

        node.setStudentID(successor.getStudentID());

        deleteNode(successor);
    }
}
public Node getRoot() {
    return root;
}
}
