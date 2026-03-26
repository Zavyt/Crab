/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.web.crab.html;

import java.awt.Image;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author Antonio
 */
public class Node {
        private String tag;
        private Map<String, String> attrs = new HashMap<>();
        private List<Node> children = new ArrayList<>();
        private String content = "";
        private Map<String, String> style = new HashMap<>();

        // Propiedades de Render
        private int x, y, width, height;
        private List<String> lines = new ArrayList<>();
        private java.awt.Image image = null; // Soporte para imágenes

    public List<Node> getChildren() {
        return children;
    }

    public void setChildren(List<Node> children) {
        this.children = children;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public Map<String, String> getStyle() {
        return style;
    }

    public void setStyle(Map<String, String> style) {
        this.style = style;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public List<String> getLines() {
        return lines;
    }

    public void setLines(List<String> lines) {
        this.lines = lines;
    }

    public Image getImage() {
        return image;
    }

    public void setImage(Image image) {
        this.image = image;
    }

        public Node(String tag) {
            this.tag = tag;
        }
        
        public String getTag(){
            return tag;
        }
        
        public Map<String, String> getAttrs(){
            return attrs;
        }
        
        public Map<String, String> setAttrs(Map<String, String> attrs){
            this.attrs = attrs;
            return attrs;
        }
        
}
