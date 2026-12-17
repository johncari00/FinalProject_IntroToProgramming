package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;
import util.Util;

/**
 * Class of Department
 * @author John Carlo Fabro
 */
@Getter
@ToString
@EqualsAndHashCode
public class Department {
    private final String departmentId;
    private String departmentName;

    @Getter
    private static int nextId = 1;

    public Department(String departmentName) {
        if (!isDepartmentNameValid(departmentName)) {
            this.departmentId = null;
            this.departmentName = null;
        } else {
            this.departmentId = String.format("D%02d", nextId);
            this.departmentName = Util.toTitleCase(departmentName);
            nextId++;
        }
    }

    /**
     * checks if the department name is a valid one
     * @param departmentName the given name
     * @return if the name is a valid name
     */
    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }
        for (int i = 0; i < departmentName.length(); i++) {
            char c = departmentName.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     * Sets department name only if name is valid
     */
    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = departmentName;
        }
    }
}
