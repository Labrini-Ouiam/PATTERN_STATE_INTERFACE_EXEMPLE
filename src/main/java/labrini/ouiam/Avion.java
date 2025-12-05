package labrini.ouiam;

public class Avion {
    private EtatAvion etatAvion;

    public Avion() {
        etatAvion = new AuGarage();
    }

    public void entrerAuGarage() {
        etatAvion.entrerAuGarage();
    }

    public void sortirDuGarage() {
        etatAvion.sortirDuGarage();
    }

    public void decoller() {
        etatAvion.decoller();
    }

    public void atterrir() {
        etatAvion.atterrir();
    }

    public void doAction() {
        etatAvion.doAction();
    }

    interface EtatAvion {
        public void entrerAuGarage();
        public void sortirDuGarage();
        public void decoller();
        public void atterrir();
        public void doAction();
    }

    class AuGarage implements EtatAvion{

        @Override
        public void entrerAuGarage() {
            System.out.println("Je suis déjà au garage.");
        }

        @Override
        public void sortirDuGarage() {
            System.out.println("Transition d'état du garage vers la piste.");
            etatAvion = new EnPiste();
        }

        @Override
        public void decoller() {
            System.out.println("Je ne peux pas décoller depuis le garage.");
        }

        @Override
        public void atterrir() {
            System.out.println("Je ne peux pas atterrir, je suis déjà au garage.");
        }

        @Override
        public void doAction() {
            System.out.println("Action relative l'état au garage......");
        }
    }

    class EnPiste implements EtatAvion{

        @Override
        public void entrerAuGarage() {
            System.out.println("Transition d'état de la piste vers le garage.");
            etatAvion = new AuGarage();
        }

        @Override
        public void sortirDuGarage() {
            System.out.println("Je suis déjà en piste.");
        }

        @Override
        public void decoller() {
            System.out.println("Transition d'état de la piste vers les airs.");
            etatAvion = new EnAir();
        }

        @Override
        public void atterrir() {
            System.out.println("Je ne peux pas atterrir, je suis déjà en piste.");
        }

        @Override
        public void doAction() {
            System.out.println("Action relative l'état en piste......");
        }
    }

    class EnAir implements EtatAvion{

        @Override
        public void entrerAuGarage() {
            System.out.println("Je ne peux pas entrer au garage, je suis en l'air.");
        }

        @Override
        public void sortirDuGarage() {
            System.out.println("Je ne peux pas sortir du garage, je suis en l'air.");
        }

        @Override
        public void decoller() {
            System.out.println("Je suis déjà en l'air.");
        }

        @Override
        public void atterrir() {
            System.out.println("Transition d'état des airs vers la piste.");
            etatAvion = new EnPiste();
        }

        @Override
        public void doAction() {
            System.out.println("Action relative l'état en l'air......");
        }
    }
}
