package Testcases;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.Demo2;

class Muldiv {

	
	Demo2 d=new Demo2();
	
	@Test
		void mul() {
		assertEquals(200,d.Mul(20,10));
	}
	@Test
	
	void div() {
		assertEquals(2,d.div(20,10));
	}

}
