// Cyborg hanya Agent biasa (tidak bisa hack firewall)
public class Cyborg extends Agent {

    public Cyborg(String name, int hp) throws DeadAgentException {
        super(name, hp);
    }

    // Skill ultimate Cyborg
    @Override
    public void ultimateSkill() {
        System.out.println(getName() + " menggunakan ultimate: Menembakkan Laser Plasma!");
    }
}