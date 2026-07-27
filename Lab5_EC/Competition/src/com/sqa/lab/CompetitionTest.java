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

     @DisplayName("findMaxScore(int,int,int) valid EC")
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

}
