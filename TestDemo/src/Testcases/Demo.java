package Testcases;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.Demos;

class Demo {

	
	
	Demos c=new Demos();
	@Test
	void add() {
		assertEquals(300,c.add(100,200));
	}
	@Test
	void sub() {
		assertEquals(100,c.sub(200,100));
	}

}
