package pruebas;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class YearBonusTesting {
	
	@Test
	public void yearBonusUSDWorker() {
		Employee empleado = new Employee(1234.9f, "USD", 0.0f, EmployeeType.Worker);
		float yearBonus = empleado.CalculateYearBonus();
		
		assertEquals(386.0f, yearBonus, 0.01f);
	}
	
	@Test
	public void yearBonusUSDSupervisor() {
		Employee empleado = new Employee(2000.0f, "USD", 0.0f, EmployeeType.Supervisor);
		float yearBonus = empleado.CalculateYearBonus();
		
		assertEquals(2193.0f, yearBonus, 0.01f);
	}
	
	@Test
	public void yearBonusUSDManager() {
		Employee empleado = new Employee(3500.0f, "USD", 0.0f, EmployeeType.Manager);
		float yearBonus = empleado.CalculateYearBonus();
		
		assertEquals(3886.0f, yearBonus, 0.01f);
	}
	
	
	@Test
	public void yearBonusEURSupervisor() {
		Employee empleado = new Employee(1000.0f, "EUR", 0.0f, EmployeeType.Supervisor);
		float yearBonus = empleado.CalculateYearBonus();
		
		assertEquals(1143.0f, yearBonus, 0.01f);
	}
	
	@Test
	public void testYearBonusEURManager() {
		Employee empleado = new Employee(1000.0f, "EUR", 0.0f, EmployeeType.Manager);
		float yearBonus = empleado.CalculateYearBonus();
		
		assertEquals(1336.0f, yearBonus, 0.01f);
	}
	
	@Test
	public void testNotHaveType() {
		Employee empleado = new Employee(1000.0f, "USD",0.0f, EmployeeType.Prueba);
		float yearBonus = empleado.CalculateYearBonus();
		
		assertEquals(0.0f, yearBonus, 0.01f);
	}
}