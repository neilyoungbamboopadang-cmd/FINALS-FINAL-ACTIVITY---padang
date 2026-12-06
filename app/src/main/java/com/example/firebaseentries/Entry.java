package com.example.firebaseentries;

public class Entry {
    public String field1;
    public String field2;

    // Required empty constructor for Firebase deserialization
    public Entry() { }

    public Entry(String field1, String field2) {
        this.field1 = field1;
        this.field2 = field2;
    }
}
