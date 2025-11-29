package in.kenz.exception;

public class EmployeeNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 6480256186086501918L;

	public EmployeeNotFoundException(String message) {
        super(message);
    }
}

