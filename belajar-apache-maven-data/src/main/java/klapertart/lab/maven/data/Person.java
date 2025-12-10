package klapertart.lab.maven.data;

/**
 * @author kurakuraninja
 * @since 09/12/22
 */
public class Person {
    private String name;

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
