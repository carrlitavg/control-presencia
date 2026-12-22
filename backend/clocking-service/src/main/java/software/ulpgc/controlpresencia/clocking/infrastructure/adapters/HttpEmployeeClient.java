package software.ulpgc.controlpresencia.clocking.infrastructure.adapters;

import software.ulpgc.controlpresencia.clocking.architecture.ports.EmployeeClient;

public class HttpEmployeeClient implements EmployeeClient {
    private final HttpReader reader;

    public HttpEmployeeClient(String address) {
        this.reader = new HttpReader(address);
    }

    @Override
    public boolean exists(String employeeId) {
        return reader.get("/employees/" + HttpReader.encoded(employeeId)).statusCode() == 200;
    }
}
