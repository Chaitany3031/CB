package com.dailycodework.Lec34;

import java.util.Scanner;

public class BinaryTree {
    private class Node{
        int val;
        Node left;
        Node right;
        public Node(int val){
        this.val = val;
        }
    }
    private Node root;
    private Scanner sc = new Scanner(System.in);
    public BinaryTree(){
        root = CreateTree();
    }
    private Node CreateTree(){
        int val = sc.nextInt();
        Node nn = new Node(val);
        boolean hlc = sc.hasNextBoolean();
        if(hlc){
            nn.left = CreateTree();
        }
        boolean hrc = sc.nextBoolean();
        if(hrc){
            nn.right = CreateTree();
        }
        return nn;
    }
    public void Display(Node nn){
        String s = "<-" + nn.val + "->";
        if(nn.left != null){

        }
    }
}











































