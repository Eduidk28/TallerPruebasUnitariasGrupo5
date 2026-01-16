package tallerpruebas;

import static org.junit.Assert.assertEquals;
import org.junit.Test;


public class Testing {
	@Test
	public void textFindMax() {
		assertEquals(4, Calculation.findMax(new int[] {1,3,4,2}));
		
	}
	
	@Test
	public void textFindMax2() {
		assertEquals(-1,Calculation.findMax(new int[] {-12,-1,-3,-4,-2}));
	}
	
	@Test
	public void textFindMax3() {
		assertEquals(10,Calculation.findMax(new int[] {10,-2,5,-4,2}));
	}
	
	@Test
	public void textFindMax4() {
		assertEquals(2,Calculation.findMax(new int[] {2,2,2,2,2,2,2,2}));
	}
	
	@Test
	public void textFindMax5() {
		assertEquals(-5,Calculation.findMax(new int[] {-5}));
	}
	
	
}