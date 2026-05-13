import java.util.ArrayList;
import java.util.List;

class EmployeeProfile {

    private String name;
    private String surname;
    private String birthDate;

    private String email;
    private String phone;

    private String role;
    private String department;

    private List<String> permissions;
    private List<String> certifications;

    private String employmentDate;

    public EmployeeProfile() {
        permissions = new ArrayList<>();
        certifications = new ArrayList<>();
    }


    public void setPersonalInfo(String name, String surname, String birthDate) {
        this.name = name;
        this.surname = surname;
        this.birthDate = birthDate;
    }

    public void setContactInfo(String email, String phone) {
        this.email = email;
        this.phone = phone;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void addPermission(String permission) {
        permissions.add(permission);
    }

    public void addCertification(String certification) {
        certifications.add(certification);
    }

    public void setEmploymentDate(String employmentDate) {
        this.employmentDate = employmentDate;
    }

    public void showProfile() {

        System.out.println("Employee Profile");

        System.out.println("Name: " + name + " " + surname);
        System.out.println("Birth Date: " + birthDate);

        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);

        System.out.println("Role: " + role);
        System.out.println("Department: " + department);

        System.out.println("Employment Date: " + employmentDate);

        System.out.println("Permissions:");
        for (String permission : permissions) {
            System.out.println("- " + permission);
        }

        System.out.println("Certifications:");
        for (String cert : certifications) {
            System.out.println("- " + cert);
        }

    }
}

class ProfileBuilder {

    private EmployeeProfile profile;

    public ProfileBuilder() {
        profile = new EmployeeProfile();
    }

    public ProfileBuilder setPersonalInfo(
            String name,
            String surname,
            String birthDate
    ) {
        profile.setPersonalInfo(name, surname, birthDate);
        return this;
    }

    public ProfileBuilder setContactInfo(
            String email,
            String phone
    ) {
        profile.setContactInfo(email, phone);
        return this;
    }

    public ProfileBuilder setRole(String role) {
        profile.setRole(role);
        return this;
    }

    public ProfileBuilder assignDepartment(String department) {
        profile.setDepartment(department);
        return this;
    }

    public ProfileBuilder grantPermission(String permission) {
        profile.addPermission(permission);
        return this;
    }

    public ProfileBuilder addCertification(String certification) {
        profile.addCertification(certification);
        return this;
    }

    public ProfileBuilder setEmploymentDate(String date) {
        profile.setEmploymentDate(date);
        return this;
    }

    public EmployeeProfile build() {
        return profile;
    }
}

class ProfileDirector {
    public EmployeeProfile createManagerProfile() {

        return new ProfileBuilder()
                .setRole("Manager")
                .assignDepartment("Management")
                .grantPermission("Reports Access")
                .grantPermission("Employee Management")
                .build();
    }
    public EmployeeProfile createDeveloperProfile() {
        return new ProfileBuilder()
                .setRole("Developer")
                .assignDepartment("IT")
                .grantPermission("Repository Access")
                .grantPermission("Documentation Access")
                .build();
    }
    public EmployeeProfile createAdminProfile() {
        return new ProfileBuilder()
                .setRole("Administrator")
                .assignDepartment("System Administration")
                .grantPermission("Database Access")
                .grantPermission("System Settings")
                .grantPermission("Full Control")
                .build();
    }
}

public class Main {
    public static void main(String[] args) {
        EmployeeProfile employee = new ProfileBuilder()
                .setPersonalInfo(
                        "Dossymzhan",
                        "Dauletbek",
                        "03.10.2006"
                )
                .setContactInfo(
                        "doskz0306@gmail.com",
                        "+77073797209"
                )
                .setRole("Developer")
                .assignDepartment("IT")
                .grantPermission("GitHub Access")
                .grantPermission("SQL Access")
                .addCertification("Java Certificate")
                .setEmploymentDate("01.09.2025")
                .build();

        employee.showProfile();

        ProfileDirector director = new ProfileDirector();

        EmployeeProfile manager =
                director.createManagerProfile();

        System.out.println(" ");

        manager.showProfile();
    }
}