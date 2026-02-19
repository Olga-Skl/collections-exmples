import junit.framework.TestCase;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListMap;

public class ConcurrentMapExperimenterTest extends TestCase {

    public void testConcurrentSkipListMap() throws InterruptedException {
        new ConcurrentMapExperimenter().manageSkipListMapsComputations(new ConcurrentSkipListMap<>());

    }

    public void testConcurrentHashMap() throws InterruptedException {
        new ConcurrentMapExperimenter().manageSkipListMapsComputations(new ConcurrentHashMap<>());
    }

}