/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.web.crab.css;

import com.web.crab.html.Node;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Antonio
 */
public class CssParser {
    
    public static String extractCSS(Node node) {
        if (node.getTag().equals("style")) {
            if (!node.getChildren().isEmpty() && node.getChildren().get(0).getTag().equals("text")) {
                return node.getChildren().get(0).getContent();
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Node c : node.getChildren())
            sb.append(extractCSS(c));
        return sb.toString();
    }

    public static Map<String, Map<String, String>> parseCSS(String css) {
        Map<String, Map<String, String>> rules = new HashMap<>();
        int p = 0;
        while (p < css.length()) {
            int braceOpen = css.indexOf('{', p);
            if (braceOpen == -1)
                break;
            String selector = css.substring(p, braceOpen).trim();
            int braceClose = css.indexOf('}', braceOpen);
            if (braceClose == -1)
                break;
            String block = css.substring(braceOpen + 1, braceClose);

            Map<String, String> props = new HashMap<>();
            for (String decl : block.split(";")) {
                if (decl.trim().isEmpty())
                    continue;
                String[] kv = decl.split(":");
                if (kv.length == 2)
                    props.put(kv[0].trim(), kv[1].trim());
            }
            rules.put(selector, props);
            p = braceClose + 1;
        }
        return rules;
    }

    public static void applyStyles(Node node, Map<String, Map<String, String>> styles) {
        Map<String, String> currentStyles = new HashMap<>();
        if (styles.containsKey(node.getTag()))
            currentStyles.putAll(styles.get(node.getTag()));
        if (node.getAttrs().containsKey("class")) {
            String className = "." + node.getAttrs().get("class");
            if (styles.containsKey(className))
                currentStyles.putAll(styles.get(className));
        }
        node.setStyle(currentStyles);
        for (Node child : node.getChildren())
            applyStyles(child, styles);
    }

}
