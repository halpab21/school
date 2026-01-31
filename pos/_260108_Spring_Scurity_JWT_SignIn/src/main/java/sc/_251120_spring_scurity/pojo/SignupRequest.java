package sc._251120_spring_scurity.pojo;

public record SignupRequest(
   String firstName,
   String lastName,
   String email,
   String password
) {}
