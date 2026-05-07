package com.pluralsight;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameClassTest {
    @Test
    public void first_and_lastName_should_be_concated(){
        //arrange

        String expectedOutput = "Beltran, anthony";

        //act
        String actualOutput = NameClass.format("anthony","Beltran");

        //assert
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    public void prefix_should_be_appended_to_name(){
        //arrange
        String expectedOutput = "Beltran, Dr. Anthony";

        //act
        String actualOutput = NameClass.format("dr.", "anthony", "", "Beltran", "");

        //assert
        assertEquals(expectedOutput, actualOutput);
    }

}