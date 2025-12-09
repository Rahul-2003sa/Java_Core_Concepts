package Testcases;

import static org.junit.Assert.*;
import org.junit.Test;

import com.Binary;

public class BinarySearch {

    Binary bs = new Binary();

    @Test(timeout = 1000)  // test fails if > 1 second
    public void testBinarySearchKeyFound() throws InterruptedException {
        int[] arr = {10, 20, 30, 40, 50};
        int key = 30;

        // Simulate delay (just for demo)
        Thread.sleep(500);  // within timeout (passes)

        int result = bs.search(arr, key);
        assertEquals(2, result);
    }

    @Test(timeout = 1000)  // test fails because of long sleep
    public void testBinarySearchKeyNotFound() throws InterruptedException {
        int[] arr = {10, 20, 30, 40, 50};
        int key = 99;

        // Simulate a long delay (more than 1 sec)
        Thread.sleep(1500);  // exceeds timeout (fails)

        int result = bs.search(arr, key);
        assertEquals(-1, result);
    }
}
