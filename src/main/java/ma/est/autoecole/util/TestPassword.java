
package ma.est.autoecole.util;

public class TestPassword {

    public static void main(String[] args) {

        String hash = "pbkdf2$120000$nIk30H1zNmzNDPFaPUli6A==$o48NHrVmqQAHEOBtQcYR261TnP6v2iXE7X4SrtWFjfk=";

        System.out.println(
            PasswordUtil.verify("Admin123!", hash)
        );
    }
}
