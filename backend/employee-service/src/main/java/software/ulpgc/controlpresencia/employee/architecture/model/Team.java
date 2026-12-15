package software.ulpgc.controlpresencia.employee.architecture.model;

import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public record Team(String id, String name, Set<String> members) {
    public Team add(String employeeId) {
        return new Team(id, name, membersWith(employeeId));
    }

    public boolean hasMember(String employeeId) {
        return members.contains(employeeId);
    }

    private Set<String> membersWith(String employeeId) {
        return Stream.concat(members.stream(), Stream.of(employeeId)).collect(Collectors.toUnmodifiableSet());
    }
}
