import java.nio.file.*;
import java.util.*;
import java.awt.Color;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    
    private static patient pPatient;
    private static GuiDFrame gui;
    
    private static List<patient> warteliste = new ArrayList<>();
    
    private static boolean room1empty = true;
    private static boolean room2empty = true;
    private static boolean room3empty = true;
    private static boolean room4empty = true;
    
    private static boolean aufgerufen = false;
    
    private static ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    
    private static String randomFirstname(){
        
        try {
            List<String> firstNames = Files.readAllLines(Path.of("nameLists/firstNames.txt"));
            return firstNames.get(new Random().nextInt(firstNames.size()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        
    }

    private static String randomLastname(){
        
        try {
            List<String> lastNames = Files.readAllLines(Path.of("nameLists/lastNames.txt"));
            return lastNames.get(new Random().nextInt(lastNames.size()));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        
    }
    
    public static patient newPatient(){
        
        try {
            return new patient(randomFirstname(), randomLastname());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        
    }
    
    public void main(){
        
        try {
            gui = new GuiDFrame();
            newEmergency();
            Main.checkForEmptyRooms();
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    public static void aufrufen(){
        
        if(!warteliste.isEmpty()){
            sortQueueList();
            
            gui.setBackgroundColor(Color.YELLOW);
            
            gui.setMonolog("Warteschlange");
            
            patient ersterPatient = warteliste.getFirst();
            
            aufgerufen = true;
            
            gui.setVorname(ersterPatient.getFirstname());
            gui.setNachname(ersterPatient.getLastname());
            gui.drawPatient(ersterPatient.getPictureSource());
        } else{
            System.out.println("Die Warteschlange ist leer. Niemand wartet mehr auf eine Behandlung.");
            System.out.println("");
        }
    }
    
    public static void behandeln(int room){
        
        if(aufgerufen && !warteliste.isEmpty()){
            patient parPatient = warteliste.getFirst();
        
        
            if(room == 1 && room1empty){
                patient PatRoom1 = parPatient;
                room1empty = false;
                warteliste.removeFirst();
                Main.checkForEmptyRooms();
                Main.startTreatmentTimer(1);
                Main.aufrufen();
            }
            if(room == 2 && room2empty){
                patient PatRoom2 = parPatient;
                room2empty = false;
                warteliste.removeFirst();
                Main.checkForEmptyRooms();
                Main.startTreatmentTimer(2);
                Main.aufrufen();
            }
            if(room == 3 && room3empty){
                patient PatRoom3 = parPatient;
                room3empty = false;
                warteliste.removeFirst();
                Main.checkForEmptyRooms();
                Main.startTreatmentTimer(3);
                Main.aufrufen();
            }
            if(room == 4 && room4empty){
                patient PatRoom4 = parPatient;
                room4empty = false;
                warteliste.removeFirst();
                Main.checkForEmptyRooms();
                Main.startTreatmentTimer(4);
                Main.aufrufen();
            }
            else {
                System.out.println("Der Behndlungsraum " + room + " ist besetzt.");
                System.out.println("");
            }
        } else if(!aufgerufen){
            System.out.println("Erst Patienten aus der Warteschlange aufrufen!");
            System.out.println("");
        } else{
            System.out.println("Die Warteschlange ist leer. Niemand wartet mehr auf eine Behandlung.");
            System.out.println("");
            Main.newEmergency();
        }
        
    }
    
    public static void sortQueueList(){
        List<patient> tempList = new ArrayList<>();

        while (!warteliste.isEmpty()) {
            patient neuerPatient = warteliste.removeFirst();
            ListIterator<patient> iterator = tempList.listIterator();
            boolean eingefuegt = false;
    
            while (iterator.hasNext()) {
                patient currentPatient = iterator.next();
    
                if (neuerPatient.getDringlichkeit() < currentPatient.getDringlichkeit()) {
                    iterator.previous();
                    iterator.add(neuerPatient);
                    eingefuegt = true;
                    break;
                }
            }
    
            if (!eingefuegt) {
                iterator.add(neuerPatient);
            }
        }

        warteliste.addAll(tempList);
    }
    
    public static void checkForEmptyRooms(){
        if(room1empty){
            gui.setBackgroundColorRoom1(Color.GREEN);
        } else if(!room1empty){
            gui.setBackgroundColorRoom1(Color.RED);
        }
        if(room2empty){
            gui.setBackgroundColorRoom2(Color.GREEN);
        } else if(!room2empty){
            gui.setBackgroundColorRoom2(Color.RED);
        }
        if(room3empty){
            gui.setBackgroundColorRoom3(Color.GREEN);
        } else if(!room3empty){
            gui.setBackgroundColorRoom3(Color.RED);
        }
        if(room4empty){
            gui.setBackgroundColorRoom4(Color.GREEN);
        } else if(!room4empty){
            gui.setBackgroundColorRoom4(Color.RED);
        }
    }
    
    private static void startTreatmentTimer(int room){
        int dauer = (int) (Math.random()*26) + 5;
        
        scheduler.schedule(new Runnable() {
            @Override
            public void run() {
                javax.swing.SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        if (room == 1) room1empty = true;
                        if (room == 2) room2empty = true;
                        if (room == 3) room3empty = true;
                        if (room == 4) room4empty = true;
                        
                        Main.checkForEmptyRooms();
                    }
                });
            }
        }, dauer, TimeUnit.SECONDS);
    }
    
    public static void newEmergency(){
        
        try {
            pPatient = newPatient();
            gui.setVorname(pPatient.getFirstname());
            gui.setNachname(pPatient.getLastname());
            
            gui.setBackgroundColor(Color.WHITE);
            
            aufgerufen = false;
            
            int emergencyNumber = (int) (Math.random()*14);
            
            if(emergencyNumber == 0){
                kopfplatzwunde();
            }
            if(emergencyNumber == 1){
                uebergewicht();
            }
            if(emergencyNumber == 2){
                kindMitLego();
            }
            if(emergencyNumber == 3){
                schusswunde();
            }
            if(emergencyNumber == 4){
                stichwunde();
            }
            if(emergencyNumber == 5){
                demenz();
            }
            if(emergencyNumber == 6){
                hypochonder();
            }
            if(emergencyNumber == 7){
                psychKG();
            }
            if(emergencyNumber == 8){
                boellerInHandExpolodiert();
            }
            if(emergencyNumber == 9){
                herzinfakt();
            }
            if(emergencyNumber == 10){
                gebrochenesBein();
            }
            if(emergencyNumber == 11){
                emotionalerSchmerz();
            }
            if(emergencyNumber == 12){
                lebensmittelvergiftung();
            }
            if(emergencyNumber == 13){
                muskelverspannung();
            }
            if(emergencyNumber == 14){
                schlaganfall();
            }
            
            gui.drawPatient(pPatient.getPictureSource());
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        
    }
    
    public static void fertigAction(int pDringlichkeit){
        if(pPatient != null){
            pPatient.setDringlichkeit(pDringlichkeit);
            System.out.println("Ausgewählte Dringlichkeitsstufe: " + pDringlichkeit);
            System.out.println("");
            warteliste.add(pPatient);
        }
    }
    
    public static void setRandomPatientPicture(){
        int randomPicture = (int) (Math.random()*5);
        
        if(randomPicture == 0){
            pPatient.setPictureSource("pictures/patients/travis-neu.png");
        }
        if(randomPicture == 1){
            pPatient.setPictureSource("pictures/patients/dummy.png");
        }
        if(randomPicture == 2){
            pPatient.setPictureSource("pictures/patients/breiter.png");
        }
        if(randomPicture == 3){
            pPatient.setPictureSource("pictures/patients/stabiler.png");
        }
        if(randomPicture == 4){
            pPatient.setPictureSource("pictures/patients/maedchen-neu.png");
        }
        if(randomPicture == 5){
            pPatient.setPictureSource("pictures/patients/dummy.png");
        }
    }
    
    public static void kopfplatzwunde(){
        pPatient.setPictureSource("pictures/patients/breiter.png");
        gui.setMonolog("Hilfe! Ich habe eine Kopfplatzwunde. Ich blute aus meinem Kopf herraus!");
    }
    
    public static void uebergewicht(){
        pPatient.setPictureSource("pictures/patients/stabiler.png");
        gui.setMonolog("Ich bin viel zu dick. Was kann ich tun?");
    }
    
    public static void kindMitLego(){
        pPatient.setPictureSource("pictures/patients/maedchen.png");
        gui.setMonolog("Ich habe mir einen Legostein in die Nase gesteckt. Und jetzt bekomme ich den nicht mehr herraus. Kannst du mir helfen?");
    }
    
    public static void schusswunde(){
        pPatient.setPictureSource("pictures/patients/travis-neu.png");
        gui.setMonolog("Ich wurde angschossen. In mein Bein, von einem Polizisten. Ich verblute!");
    }
    
    public static void stichwunde(){
        setRandomPatientPicture();
        gui.setMonolog("Ein Messer in meinem Bauch. Was soll ich tun? Ich sterbe!");
    }
    
    public static void demenz(){
        setRandomPatientPicture();
        gui.setMonolog("Hallo, ich finde nicht mehr zurück nach Hause. Ich glaube ich bin dement.");
    }
    
    public static void hypochonder(){
        setRandomPatientPicture();
        gui.setMonolog("Ich bekomme Schnupfen. Ich werde sterben!");
    }
    
    public static void psychKG(){
        setRandomPatientPicture();
        gui.setMonolog("Ich wurde von der Polizei abgeholt und hier hin gefahren. Die meinten das, dei eine Einweisung wegen meiner Psyche.");
    }
    
    public static void boellerInHandExpolodiert(){
        setRandomPatientPicture();
        gui.setMonolog("Es ist zwar noch nicht Silvester. Aber ein Böller aus Polen hat zu früh gezündet und ist mir in der Hand explodiert. Naja, jetzt hat der Handchirug immerhin etwas zu puzzlen.");
    }
    
    public static void herzinfakt(){
        setRandomPatientPicture();
        gui.setMonolog("Ich habe Brustschmerz, der in den linken Arm ausstrahlt.");
    }
    
    public static void gebrochenesBein(){
        setRandomPatientPicture();
        gui.setMonolog("Mir ist jemand beim Fußball in die Beine gesprungen. Jetzt habe ich einen perfekten 90 Grad Winkel im Schienbein.");
    }
    
    public static void emotionalerSchmerz(){
        setRandomPatientPicture();
        gui.setMonolog("Meine Freundin hat mich verlassen. Mir geht es es ganz schlecht. Ich glaube, mein Herz ist gebrochen");
    }
    
    public static void lebensmittelvergiftung(){
        setRandomPatientPicture();
        gui.setMonolog("Ich muss durchgehend kotzen. Ich glaube der Döner gestern ist mir nicht gut bekommen.");
    }
    
    public static void muskelverspannung(){
        setRandomPatientPicture();
        gui.setMonolog("Ich habe einen ganz schlimmen Krampf in der Wade!");
    }
    
    public static void schlaganfall(){
        setRandomPatientPicture();
        gui.setMonolog("Ich sehe Doppelbilder. Ich glaube, ich habe einen Schlaganfall.");
    }
}
