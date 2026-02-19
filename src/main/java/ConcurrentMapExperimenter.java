import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;

/** ConcurrentSkipListMap: The "Retry" Strategy
 ConcurrentSkipListMap does not guarantee that the mapping function is applied only once.
 Behavior: It is a lock-free collection that uses CAS (Compare-And-Swap) operations. It may attempt to comcomputeIfAbsente the value "optimistically."
 Competing Threads: Multiple threads might run the mapping function simultaneously. If two threads finish at the same time, one "wins" the insertion, and the other thread's result is discarded. The second thread may even re-run the function if it needs to retry the operation.
 Best For: Situations where you need sorted keys and the comcomputeIfAbsentation function is "pure" (has no side effects) and cheap to run.
 **/
public class ConcurrentMapExperimenter {

    private ConcurrentMap<String, Integer> concurrentMap;
    private CountDownLatch startSignal = new CountDownLatch(1);
    private CountDownLatch endSignal = new CountDownLatch(7);

    private void initMap(ConcurrentMap <String, Integer> map) {
        new Thread(() -> {
            this.concurrentMap = map;
            startSignal.countDown();
            endSignal.countDown();
        }, "Initializer" ).start();
    }


    private Map<String, Integer> getConcurrentMap() {
        System.out.println("Concurrent Map: " + Arrays.toString(concurrentMap.entrySet().toArray()));
        return concurrentMap;
    }

    private Runnable mapper1() {
        return () -> {
            try {
                startSignal.await();
                Thread.getAllStackTraces().keySet()
                        .stream().filter(t-> !t.isDaemon())
                        .forEach((t) -> System.out.println(Thread.currentThread().getName() + " "  + t.getName()));
                concurrentMap.computeIfAbsent("pen", _->10);
                concurrentMap.computeIfAbsent("notebook", _->10);
                concurrentMap.computeIfAbsent("eraser", _->10);
                concurrentMap.computeIfAbsent("crayons", _->10);
                concurrentMap.computeIfAbsent("markers", _->10);
                concurrentMap.computeIfAbsent("sharpener", _->10);
                concurrentMap.computeIfAbsent("glute", _->10);
                concurrentMap.computeIfAbsent("scissors", _->10);
                concurrentMap.computeIfAbsent("folders", _->10);
                concurrentMap.computeIfAbsent("backpack", _->10);
                concurrentMap.computeIfAbsent("tissues", _->10);
                concurrentMap.computeIfAbsent("ruler", _->10);
                System.out.println(Thread.currentThread().getName() + " updated map: " + Arrays.toString(concurrentMap.entrySet().toArray()));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                endSignal.countDown();
            }

        };
    }

    private Runnable mapper2() {
        return () -> {
            try {
                startSignal.await();
                Thread.getAllStackTraces().keySet()
                        .stream().filter(t-> !t.isDaemon())
                        .forEach((t) -> System.out.println(Thread.currentThread().getName() + " "  + t.getName()));
                concurrentMap.computeIfAbsent("pen", _->20);
                concurrentMap.computeIfAbsent("notebook", _->20);
                concurrentMap.computeIfAbsent("eraser", _->20);
                concurrentMap.computeIfAbsent("crayons", _->20);
                concurrentMap.computeIfAbsent("markers", _->20);
                concurrentMap.computeIfAbsent("sharpener", _->20);
                concurrentMap.computeIfAbsent("glute", _->20);
                concurrentMap.computeIfAbsent("scissors", _->20);
                concurrentMap.computeIfAbsent("folders", _->20);
                concurrentMap.computeIfAbsent("backpack", _->20);
                concurrentMap.computeIfAbsent("tissues", _->20);
                concurrentMap.computeIfAbsent("ruler", _->20);
                System.out.println(Thread.currentThread().getName() + " updated map: " + Arrays.toString(concurrentMap.entrySet().toArray()));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                endSignal.countDown();
            }
        };
    }

    private Runnable mapper3() {
        return () -> {
            try {
                startSignal.await();
                Thread.getAllStackTraces().keySet()
                        .stream().filter(t-> !t.isDaemon())
                        .forEach((t) -> System.out.println(Thread.currentThread().getName() + " "  + t.getName()));
                concurrentMap.computeIfAbsent("pen", _->30);
                concurrentMap.computeIfAbsent("notebook", _->30);
                concurrentMap.computeIfAbsent("eraser", _->30);
                concurrentMap.computeIfAbsent("crayons", _->30);
                concurrentMap.computeIfAbsent("markers", _->30);
                concurrentMap.computeIfAbsent("sharpener", _->30);
                concurrentMap.computeIfAbsent("glute", _->30);
                concurrentMap.computeIfAbsent("scissors", _->30);
                concurrentMap.computeIfAbsent("folders", _->30);
                concurrentMap.computeIfAbsent("backpack", _->30);
                concurrentMap.computeIfAbsent("tissues", _->30);
                concurrentMap.computeIfAbsent("ruler", _->30);
                System.out.println(Thread.currentThread().getName() + " updated map: " + Arrays.toString(concurrentMap.entrySet().toArray()));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            finally {
                endSignal.countDown();
            }
        };
    }
    private Runnable mapper4() {
        try {
            startSignal.await();
            return () -> {
                Thread.getAllStackTraces().keySet()
                        .stream().filter(t-> !t.isDaemon())
                        .forEach((t) -> System.out.println(Thread.currentThread().getName() + " "  + t.getName()));
                System.out.println(Thread.currentThread().getName() + " added elements into map: " + Arrays.toString(concurrentMap.entrySet().toArray()));
                concurrentMap.computeIfAbsent("pen", _-> 40);
                concurrentMap.computeIfAbsent("notebook", _-> 40);
                concurrentMap.computeIfAbsent("eraser", _-> 40);
                concurrentMap.computeIfAbsent("crayons", _-> 40);
                concurrentMap.computeIfAbsent("markers", _-> 40);
                concurrentMap.computeIfAbsent("sharpener", _-> 40);
                concurrentMap.computeIfAbsent("glute", _-> 40);
                concurrentMap.computeIfAbsent("scissors", _-> 40);
                concurrentMap.computeIfAbsent("folders", _-> 40);
                concurrentMap.computeIfAbsent("backpack", _-> 40);
                concurrentMap.computeIfAbsent("tissues", _-> 40);
                concurrentMap.computeIfAbsent("ruler", _-> 40);
                System.out.println(Thread.currentThread().getName() + " updated map: " + Arrays.toString(concurrentMap.entrySet().toArray()));
            };
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            endSignal.countDown();
        }

    }
    private Runnable mapper5() {
        try {
            startSignal.await();
            return () -> {
                Thread.getAllStackTraces().keySet()
                        .stream().filter(t-> !t.isDaemon())
                        .forEach((t) -> System.out.println(Thread.currentThread().getName() + " "  + t.getName()));
                concurrentMap.computeIfAbsent("pen", _->50);
                concurrentMap.computeIfAbsent("notebook", _->50);
                concurrentMap.computeIfAbsent("eraser", _->50);
                concurrentMap.computeIfAbsent("crayons", _->50);
                concurrentMap.computeIfAbsent("markers", _->50);
                concurrentMap.computeIfAbsent("sharpener", _->50);
                concurrentMap.computeIfAbsent("glute", _->50);
                concurrentMap.computeIfAbsent("scissors", _->50);
                concurrentMap.computeIfAbsent("folders", _->50);
                concurrentMap.computeIfAbsent("backpack", _->50);
                concurrentMap.computeIfAbsent("tissues", _->50);
                concurrentMap.computeIfAbsent("ruler", _->50);
                System.out.println(Thread.currentThread().getName() + " updated map: " + Arrays.toString(concurrentMap.entrySet().toArray()));
            };
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } finally {
            endSignal.countDown();
        }
    }
    private Runnable mapper6() {
        try {
            startSignal.await();
            return () -> {
                Thread.getAllStackTraces().keySet()
                        .stream().filter(t-> !t.isDaemon())
                        .forEach((t) -> System.out.println(Thread.currentThread().getName() + " "  + t.getName()));
                concurrentMap.computeIfAbsent("pen", _->60);
                concurrentMap.computeIfAbsent("notebook", _->60);
                concurrentMap.computeIfAbsent("eraser", _->60);
                concurrentMap.computeIfAbsent("crayons", _->60);
                concurrentMap.computeIfAbsent("markers", _->60);
                concurrentMap.computeIfAbsent("sharpener", _->60);
                concurrentMap.computeIfAbsent("glute", _->60);
                concurrentMap.computeIfAbsent("scissors", _->60);
                concurrentMap.computeIfAbsent("folders", _->60);
                concurrentMap.computeIfAbsent("backpack", _->60);
                concurrentMap.computeIfAbsent("tissues", _->60);
                concurrentMap.computeIfAbsent("ruler", _->60);
                System.out.println(Thread.currentThread().getName() + " updated map: " + Arrays.toString(concurrentMap.entrySet().toArray()));
            };
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        finally {
            endSignal.countDown();
        }
    }

    public void manageSkipListMapsComputations(ConcurrentMap<String, Integer> map) throws InterruptedException {
        long start = System.currentTimeMillis();
        initMap(map);
        new Thread(mapper1(), "Mapper1").start();
        new Thread(mapper2(), "Mapper2").start();
        new Thread(mapper3(), "Mapper3").start();
        new Thread(mapper4(), "Mapper4").start();
        new Thread(mapper5(), "Mapper5").start();
        new Thread(mapper6(), "Mapper6").start();
        endSignal.await();
        getConcurrentMap();
        long elapsedTime = System.currentTimeMillis() - start;
        System.out.println("Total time: " + elapsedTime + " ms");
    }

//    public void processConcurrentMapComputations(Map<String, Integer> map) throws InterruptedException {
//        long start = System.currentTimeMillis();
//        initMap(map);
//        new Thread(mapper1(), "Mapper1").start();
//        new Thread(mapper2(), "Mapper2").start();
//        new Thread(mapper3(), "Mapper3").start();
//        new Thread(mapper4(), "Mapper4").start();
//        new Thread(mapper5(), "Mapper5").start();
//        new Thread(mapper6(), "Mapper6").start();
//        endSignal.await();
//        getmap();
//        long elapsedTime = System.currentTimeMillis() - start;
//        System.out.println("Total time: " + elapsedTime + " ms");
//    }

}
