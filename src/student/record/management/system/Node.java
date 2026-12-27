/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package student.record.management.system;

/**
 *
 * @author Lenovo
 */
public class Node {
private int studentID;
private Node left;
private Node right;
private Node parent;
public Node(int studentID){
this.studentID= studentID;
left=null;
right=null;
parent=null;
}

    public int getStudentID() {
        return studentID;
    }

    public Node getLeft() {
        return left;
    }

    public Node getRight() {
        return right;
    }

    public Node getParent() {
        return parent;
    }

    public void setStudentID(int studentID) {
        this.studentID = studentID;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public void setParent(Node parent) {
        this.parent = parent;
    }
    public boolean isLeaf(){
        return right==null && left==null;
    }

}
