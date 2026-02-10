package Even;

import org.testng.Assert;
import org.testng.annotations.Test;

public class EvenTest {

    @Test
    public void Even() {
        Assert.assertEquals(Evenorodd.Even(84), "even");
    }

    @Test
    public void Odd() {
        Assert.assertEquals(Evenorodd.Even(35), "odd");
    }
}
