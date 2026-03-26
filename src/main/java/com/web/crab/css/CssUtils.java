/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.web.crab.css;

import com.web.crab.html.Node;
import java.awt.Color;
import java.awt.Font;

/**
 *
 * @author Antonio
 */
public class CssUtils {
    
    public static int parseInt(String px) {
        try {
            return Integer.parseInt(px.replaceAll("[^0-9]", ""));
        } catch (Exception e) {
            return 0;
        }
    }

    public static Font getFontForNode(Node node) {
        int size = parseInt(node.getStyle().getOrDefault("font-size", "14"));
        boolean bold = node.getTag().equals("h1") || "bold".equals(node.getStyle().get("font-weight"));
        return new Font("SansSerif", bold ? Font.BOLD : Font.PLAIN, size);
    }

    public static Color parseColor(String hex) {
        if (hex == null)
            return Color.BLACK;
        try {
            if (hex.startsWith("#"))
                return new Color(Integer.parseInt(hex.substring(1), 16));
        } catch (Exception e) {
            return Color.BLACK;
        }
        return Color.BLACK;
    }
}
