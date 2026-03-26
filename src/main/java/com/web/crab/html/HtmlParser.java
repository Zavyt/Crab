/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.web.crab.html;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author Antonio
 */
public class HtmlParser {
        private String html;
        private int pos = 0;

        // Elementos vacíos HTML estándar
        private Set<String> voidElements = new HashSet<>(Arrays.asList("img", "br", "hr", "input", "meta", "link"));

        public HtmlParser(String html) {
            this.html = html;
        }

        private boolean eof() {
            return pos >= html.length();
        }

        private boolean startsWith(String s) {
            return html.startsWith(s, pos);
        }

        private char peekChar() {
            return eof() ? '\0' : html.charAt(pos);
        }

        private char consumeChar() {
            return html.charAt(pos++);
        }

        private void consumeWhitespace() {
            while (!eof() && Character.isWhitespace(peekChar()))
                pos++;
        }

        private String parseWord() {
            StringBuilder sb = new StringBuilder();
            while (!eof() && (Character.isLetterOrDigit(peekChar()) || peekChar() == '-' || peekChar() == '_')) {
                sb.append(consumeChar());
            }
            return sb.toString();
        }

        public Node parseNode() {
            if (startsWith("<"))
                return parseElement();
            return parseText();
        }

        private Node parseText() {
            StringBuilder sb = new StringBuilder();
            while (!eof() && !startsWith("<"))
                sb.append(consumeChar());
            Node n = new Node("text");
            n.setContent(sb.toString().replace("\n", " ").replaceAll("\\s+", " ").trim());
            return n;
        }

        private Node parseElement() {
            consumeChar(); // '<'
            String tag = parseWord();
            Map<String, String> attrs = new HashMap<>();

            while (!eof() && !startsWith(">") && !startsWith("/>")) {
                consumeWhitespace();
                if (startsWith(">") || startsWith("/>"))
                    break;
                String attr = parseWord();
                consumeWhitespace();
                if (startsWith("=")) {
                    consumeChar(); // '='
                    consumeWhitespace();
                    char quote = consumeChar();
                    StringBuilder val = new StringBuilder();
                    while (!eof() && peekChar() != quote)
                        val.append(consumeChar());
                    if (!eof())
                        consumeChar();
                    attrs.put(attr, val.toString());
                }
            }

            if (startsWith("/>") || voidElements.contains(tag.toLowerCase())) {
                if (startsWith("/>"))
                    pos += 2;
                else if (startsWith(">"))
                    pos += 1;
                Node n = new Node(tag.toLowerCase());
                n.setAttrs(attrs);
                return n;
            }

            if (!eof())
                consumeChar(); // '>'
            Node n = new Node(tag.toLowerCase());
            n.setAttrs(attrs);

            while (!eof() && !startsWith("</")) {
                Node child = parseNode();
                if (child.getTag().equals("text") && child.getContent().isEmpty()) {
                    continue;
                }
                n.getChildren().add(child);
            }

            if (startsWith("</")) {
                pos += 2;
                parseWord();
                if (!eof() && startsWith(">"))
                    consumeChar();
            }
            return n;
        }

        public Node parse() {
            consumeWhitespace();
            return parseNode();
        }
    
}
