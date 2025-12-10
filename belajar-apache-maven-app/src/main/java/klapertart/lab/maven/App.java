package klapertart.lab.maven;

import com.google.gson.Gson;
import klapertart.lab.maven.data.Person;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Gson gson = new Gson();
        Person person = new Person("Belajar Maven Modules");

        String jsonPerson = gson.toJson(person);
        System.out.println(jsonPerson);

    }
}
