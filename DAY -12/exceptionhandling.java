import java.io.*;

class A {
    void display() throws IOException {
    }
}

class B extends A {
    void display() throws FileNotFoundException {
    }
}