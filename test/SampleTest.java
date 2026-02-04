package org.studyeasy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class SampleTest {

    @Test
    void testAreaOfRectangle() {

        int result = Sample.areaOfRectangle(10, 15);

        assertEquals(150, result);
    }
}