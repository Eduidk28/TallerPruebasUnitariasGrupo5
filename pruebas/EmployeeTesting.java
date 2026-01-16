package pruebas;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;
import java.time.ZoneId;

import org.junit.Assume;
import org.junit.BeforeClass;
import org.junit.Test;
import java.util.Date;

public class EmployeeTesting {
	static int mesActual;
	
	@BeforeClass
	public static void calcularMesActual(){
		Date date = new Date();
		LocalDate localDate;
		localDate = date.toInstant()
			.atZone(ZoneId.systemDefault()).toLocalDate();
		mesActual = localDate.getMonthValue();
	}
	
	@Test
	public void testSalaryUSDWorkerEven() {
		Assume.assumeTrue(mesActual == 0); 
		Employee empleado = new Employee(1234.9f, "USD", 0.0f, EmployeeType.Worker);
		
        float result = empleado.cs();
        
        assertEquals(1234.9f, result, 0.01f);
	}
	
	@Test
	public void testSalaryUSDWorkerOdd() {
		Assume.assumeTrue(mesActual != 0); 
		Employee empleado = new Employee(1234.9f, "USD", 0.0f, EmployeeType.Worker);
		
        float result = empleado.cs();
        
        assertEquals(1299.2334f, result, 0.01f);
	}
	
	@Test
	public void testSalaryUSDSupervisorEven() {
		Assume.assumeTrue(mesActual == 0); 
		Employee empleado = new Employee(1000.0f, "USD", 10.0f, EmployeeType.Supervisor);
        
        float result = empleado.cs();
        
        assertEquals(1003.5f, result, 0.01f);
	}
	
	@Test
	public void testSalaryUSDSupervisorOdd() {
		Assume.assumeTrue(mesActual != 0); 
		Employee empleado = new Employee(2450.2f, "USD", 2.0f, EmployeeType.Supervisor);
        
        float result = empleado.cs();
        
        assertEquals(2515.2333f, result, 0.01f);
	}
	
	@Test
	public void testSalaryUSDManagerOdd() {
		Assume.assumeTrue(mesActual != 0); 
		Employee empleado = new Employee(1500.0f, "USD", 1.0f, EmployeeType.Manager);
        
        float result = empleado.cs();
        
        assertEquals(1565.0333f, result, 0.01f);
	}
	
	@Test
	public void testSalaryUSDManagerEven() {
		Assume.assumeTrue(mesActual == 0); 
		Employee empleado = new Employee(1000.0f, "USD", 10.0f, EmployeeType.Manager);
        
        float result = empleado.cs();
        
        assertEquals(1007.0f, result, 0.01f);
	}
	
	@Test
	public void testNotHaveType() {
		Employee empleado = new Employee(1000.0f, "USD",0.0f, EmployeeType.Prueba);
		float result = empleado.cs();
		
		assertEquals(0.0f, result, 0.01f);
	}
	
	@Test
	public void testSalaryEURWorkerEven() {
		Assume.assumeTrue(mesActual == 0); 
		Employee empleado = new Employee(1234.9f, "EUR", 0.0f, EmployeeType.Worker);
		
        float result = empleado.cs();
        
        assertEquals(1173.155f, result, 0.01f);
	}
	
	@Test
	public void testSalaryEURWorkerOdd() {
		Assume.assumeTrue(mesActual != 0); 
		Employee empleado = new Employee(1234.9f, "EUR", 0.0f, EmployeeType.Worker);
		
        float result = empleado.cs();
        
        assertEquals(1237.4883f, result, 0.01f);
	}
	
	@Test
	public void testSalaryEURSupervisorEven() {
		Assume.assumeTrue(mesActual == 0); 
		Employee empleado = new Employee(1000.0f, "EUR", 10.0f, EmployeeType.Supervisor);
        
        float result = empleado.cs();
        
        assertEquals(953.5f, result, 0.01f);
	}
	
	@Test
	public void testSalaryEURSupervisorOdd() {
		Assume.assumeTrue(mesActual != 0); 
		Employee empleado = new Employee(1000.0f, "EUR", 10.0f, EmployeeType.Supervisor);
        
        float result = empleado.cs();
        
        assertEquals(1017.833f, result, 0.01f);
	}
	
	@Test
	public void testSalaryEURManagerOdd() {
		Assume.assumeTrue(mesActual != 0); 
		Employee empleado = new Employee(1500.0f, "EUR", 10.0f, EmployeeType.Manager);
        
        float result = empleado.cs();
        
        assertEquals(1496.333f, result, 0.01f);
	}
	
	@Test
	public void testSalaryEURManagerEven() {
		Assume.assumeTrue(mesActual == 0); 
		Employee empleado = new Employee(1500.0f, "EUR", 10.0f, EmployeeType.Manager);
        
        float result = empleado.cs();
        
        assertEquals(1432.0f, result, 0.01f);
	}
}