package net.engineeringdigest.journalApp.service;

import net.engineeringdigest.journalApp.repository.UserRepository;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest  //added so that springboot app context gets started
public class UserServiceTests {

    @Autowired
    UserRepository userRepository;

    @Disabled
    @Test
//    @ParameterizedTest
//    @CsvSource({
//            "ram",
//            "shyam",
//            "vipul"
//    })
    //enumsrc arg src
//    @ValueSource(strings =
//            {
//             "ram",
//             "shyam",
//             "vipul"
//            }
//    )
    public void testFindByUserName(String name){
        assertNotNull(userRepository.findByUserName(name),"failed for: " +name);
//        User user = userRepository.findByUserName(name);
//        assertTrue(!user.getJournalEntries().isEmpty());
//        assertTrue(5 > 3);
    }

    @Disabled
    @ParameterizedTest
    @CsvSource({
            "1,1,2",
            "2,10,12",
            "3,3,6"
    })
    public void test(int a,int b,int expected){
        assertEquals(expected,a+b);
    }

}
