// Entry point sistem pertahanan Guild
public class GuildMain {

    public static void main(String[] args) {

        try {
            // UPCASTING: Hacker & Cyborg disimpan sebagai Agent
            Agent[] agents = new Agent[2];
            agents[0] = new Hacker("Zero", 100);
            agents[1] = new Cyborg("Titan", 120);

            // Polymorphism: memanggil method override
            for (Agent a : agents) {
                a.ultimateSkill();
            }

            System.out.println("\n--- Pemeriksaan Hackable (instanceof) ---");

            // instanceof + downcasting
            for (Agent a : agents) {
                if (a instanceof Hackable) {
                    Hackable h = (Hackable) a; // DOWNCASTING aman
                    h.bypassFirewall();
                }
            }

            System.out.println("\n--- Uji DeadAgentException ---");

            // Uji coba setter sampai HP <= 0
            try {
                agents[0].setHp(-50); // memicu exception
            } catch (DeadAgentException e) {
                // Exception tertangkap agar tidak crash program
                System.out.println("ERROR: " + e.getMessage());
            }

        } catch (DeadAgentException e) {
            // Catch jika constructor gagal
            System.out.println("INIT ERROR: " + e.getMessage());
        }
    }
}