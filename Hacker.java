// Hacker adalah Agent yang bisa hack firewall
public class Hacker extends Agent implements Hackable {

    public Hacker(String name, int hp) throws DeadAgentException {
        super(name, hp);
    }

    // Skill ultimate Hacker
    @Override
    public void ultimateSkill() {
        System.out.println(getName() + " menggunakan ultimate: Menyebarkan Virus EMP!");
    }

    // Implementasi interface Hackable
    @Override
    public void bypassFirewall() {
        System.out.println(getName() + ": Firewall jebol dalam 3 detik.");
    }
}