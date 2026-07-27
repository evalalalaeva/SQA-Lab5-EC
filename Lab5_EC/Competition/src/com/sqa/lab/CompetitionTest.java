package com.sqa.lab;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
 
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CompetitionTest {
    private final CompetitionScore competition = new CompetitionScore();

    @DisplayName("TC001-TC027 findMaxScore(int,int,int) valid EC")
    @ParameterizedTest(name = "TC{0}: findMaxScore({1},{2},{3}) = {4}")
    @CsvSource({
        "001,   0,   0,   0,   0",
        "002,   0,   0, 250, 250",
        "003,   0,   0, 500, 500",
        "004,   0, 250,   0, 250",
        "005,   0, 250, 250, 250",
        "006,   0, 250, 500, 500",
        "007,   0, 500,   0, 500",
        "008,   0, 500, 250, 500",
        "009,   0, 500, 500, 500",
        "010, 250,   0,   0, 250",
        "011, 250,   0, 250, 250",
        "012, 250,   0, 500, 500",
        "013, 250, 250,   0, 250",
        "014, 250, 250, 250, 250",
        "015, 250, 250, 500, 500",
        "016, 250, 500,   0, 500",
        "017, 250, 500, 250, 500",
        "018, 250, 500, 500, 500",
        "019, 500,   0,   0, 500",
        "020, 500,   0, 250, 500",
        "021, 500,   0, 500, 500",
        "022, 500, 250,   0, 500",
        "023, 500, 250, 250, 500",
        "024, 500, 250, 500, 500",
        "025, 500, 500,   0, 500",
        "026, 500, 500, 250, 500",
        "027, 500, 500, 500, 500"
    })
    void testFindMaxScore3ArgsValid(String tcId, int s1, int s2, int s3, int expected) {
        assertEquals(expected, competition.findMaxScore(s1, s2, s3));
    }

    @DisplayName("TC028-TC033 findMaxScore(int,int,int) - invalid EC ")
    @ParameterizedTest(name =  "TC{0}: findMaxScore({1},{2},{3}) should throw")
    @CsvSource({
         "028, -1,  250, 250",
        "029, 250, -1,  250",
        "030, 250, 250, -1",
        "031, 501, 250, 250",
        "032, 250, 501, 250",
        "033, 250, 250, 501"
    })

    void testFindMaxScore3ArgsInvalid(String tcId, int s1, int s2, int s3) {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> competition.findMaxScore(s1, s2, s3)
        );
        assertTrue(ex.getMessage().startsWith("The valid range of a score is 0 to 500"));
    }

    //findMaxScore(int[])
    @DisplayName("TC001-TC027 findMaxScore(int[]) - valid EC")
    @ParameterizedTest(name = "TC{0}: findMaxScore([{1},{2},{3}]) = {4}")
    @CsvSource({
        "001,   0,   0,   0,   0",
        "002,   0,   0, 250, 250",
        "003,   0,   0, 500, 500",
        "004,   0, 250,   0, 250",
        "005,   0, 250, 250, 250",
        "006,   0, 250, 500, 500",
        "007,   0, 500,   0, 500",
        "008,   0, 500, 250, 500",
        "009,   0, 500, 500, 500",
        "010, 250,   0,   0, 250",
        "011, 250,   0, 250, 250",
        "012, 250,   0, 500, 500",
        "013, 250, 250,   0, 250",
        "014, 250, 250, 250, 250",
        "015, 250, 250, 500, 500",
        "016, 250, 500,   0, 500",
        "017, 250, 500, 250, 500",
        "018, 250, 500, 500, 500",
        "019, 500,   0,   0, 500",
        "020, 500,   0, 250, 500",
        "021, 500,   0, 500, 500",
        "022, 500, 250,   0, 500",
        "023, 500, 250, 250, 500",
        "024, 500, 250, 500, 500",
        "025, 500, 500,   0, 500",
        "026, 500, 500, 250, 500",
        "027, 500, 500, 500, 500"
    })
    void testFindMaxScoreArrayValid(String tcId, int s1, int s2, int s3, int expected) {
        assertEquals(expected, competition.findMaxScore(new int[] {s1, s2, s3}));
    }


    @DisplayName("TC028-TC033 findMaxScore(int[]) - invalid EC ")
    @ParameterizedTest(name = "TC{0}: findMaxScore([{1},{2},{3}]) should throw")
    @CsvSource({
         "028, -1,  250, 250, -1",
    "029, 250, -1,  250, -1",
    "030, 250, 250, -1,  -1",
    "031, 501, 250, 250, 501",
    "032, 250, 501, 250, 501",
    "033, 250, 250, 501, 501"
})
void testFindMaxScoreArrayInvalidRange(String tcId, int s1, int s2, int s3, int badScore) {
    IllegalArgumentException ex = assertThrows(
        IllegalArgumentException.class,
        () -> competition.findMaxScore(new int[] {s1, s2, s3})
    );
    assertEquals(
        "The valid range of a score is 0 to 500. But, the input score is " + badScore + ".",
        ex.getMessage()
    );
}

    @DisplayName("TC034 findMaxScore(null) ")
    @Test
    void testFindMaxScoreArrayNull() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> competition.findMaxScore((int[]) null)
        );
        assertEquals("A score cannot be null!!", ex.getMessage());
    }

    @DisplayName("TC035 findMaxScore(lenght != 3)")
    @Test
    void testFindMaxScoreArrayLenght(){
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class, () -> competition.findMaxScore(new int[]{100,200}));
        assertEquals("There should be 3 scores but found 2 attempts.", ex.getMessage());
    }

}
