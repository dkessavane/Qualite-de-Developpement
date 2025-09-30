package r5a08.example.project;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UserGreatingTest {

    @Test
    public void when_titi_provided_should_return_correct_greating() {
        // Arrange
            String expected = "Bonjour titi";

        // Act
        String actual = UserGreating.formatGreating("titi");

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void when_toto_provided_should_return_correct_greating() {
        // Arrange
        String expected = "Bonjour toto";

        // Act
        String actual = UserGreating.formatGreating("toto");

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void when_empty_string_provided_should_throw_exception() {
        // Arrange
        String expected = "Bonjour ";

        // Act
        String actual = UserGreating.formatGreating("");

        // Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void when_name_is_len10_return_incorrect_greating() {

        //Arrange
        //Act
        String expected = "Bonjour Dhannousshh";
        String actual = UserGreating.formatGreating("Dhannousshh");

        //Assert
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void when_name_has_special_character_return_incorrect_greating() {

        //Arrange


        //Act
        String expected = "Bonjour Dhanou$h";
        String actual = UserGreating.formatGreating("Dhanou$h");

        //Assert
        Assertions.assertEquals(expected, actual);
    }




}
