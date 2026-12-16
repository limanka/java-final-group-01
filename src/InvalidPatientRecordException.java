// InvalidPatientRecordException.java - CHECKED
public class InvalidPatientRecordException extends Exception {
    public InvalidPatientRecordException(String msg) { super(msg); }
}

// RoomUnavailableException.java - UNCHECKED
public class RoomUnavailableException extends RuntimeException {
    public RoomUnavailableException(String msg) { super(msg); }
}

// DuplicatePatientException.java - UNCHECKED
public class DuplicatePatientException extends RuntimeException {
    public DuplicatePatientException(String msg) { super(msg); }
}
