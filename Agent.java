// Abstract class utama untuk semua Agent
public abstract class Agent {

    protected String name; // Encapsulation level protected
    private int hp;        // HP dibuat private (Encapsulation)

    // Constructor
    public Agent(String name, int hp) throws DeadAgentException {
        this.name = name;
        setHp(hp); // validasi HP lewat setter
    }

    // Getter HP
    public int getHp() {
        return hp;
    }

    public String getName() {
        return name;
    }

    // Setter HP dengan validasi ketat
    public void setHp(int hp) throws DeadAgentException {
        if (hp <= 0) {
            // Jika HP <= 0, lempar custom exception
            throw new DeadAgentException(name + " telah mati di medan perang!");
        }
        this.hp = hp;
    }

    // Abstract method (Polymorphism wajib di subclass)
    public abstract void ultimateSkill();
}