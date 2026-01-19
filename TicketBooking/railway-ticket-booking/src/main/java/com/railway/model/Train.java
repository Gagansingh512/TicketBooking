package com.railway.model;

public class Train {
    public int id;
    public String name;
    public String source;
    public String destination;
    public int sl, ac3, ac2, ac1;

    public Train(int id, String name, String source, String destination,
                 int sl, int ac3, int ac2, int ac1) {
        this.id = id;
        this.name = name;
        this.source = source;
        this.destination = destination;
        this.sl = sl;
        this.ac3 = ac3;
        this.ac2 = ac2;
        this.ac1 = ac1;
    }
}
