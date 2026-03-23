package io_concurrency;

import java.io.*;

public class SerializationExample {

    public static void main(String[] args) {

        try {

            StudentData std = new StudentData("Ananya", 88);

            // Writing object to file
            ObjectOutputStream output =
                    new ObjectOutputStream(new FileOutputStream("student_data.ser"));

            output.writeObject(std);
            output.close();

            System.out.println("Serialization completed.");

            // Reading object from file
            ObjectInputStream input =
                    new ObjectInputStream(new FileInputStream("student_data.ser"));

            StudentData result = (StudentData) input.readObject();

            System.out.println("Deserialized Data: " + result);

            input.close();

        } catch (Exception e) {
            System.out.println("Error during serialization process");
        }
    }
}