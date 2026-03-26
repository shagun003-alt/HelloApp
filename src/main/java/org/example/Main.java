package org.example;

public class Main {
    public static void main(String[] args) {
        String name = "World";
        StringBuilder nameBuillder = new StringBuilder();
        for(int i = 0; i<args.length;i++){
            nameBuillder.append(args[i]);
            if(i<args.length -1)
              nameBuillder.append(",");
        }
       name = nameBuillder.toString();
        System.out.println("Hello, " + name + "!");
        }
    }

