//Code partially Genarated by JGuiD
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GuiDFrame extends JFrame
{
    JButton bildPatient;
     JButton Monolo;
     JComboBox Triage;
     JLabel Vorname;
     JLabel Nachnahme;
     JButton aufrufenNeu;
     JButton aufrufenWarteliste;
     JButton Fertig;
     JButton room1;
     JButton room2;
     JButton room3;
     JButton room4;
     
   public GuiDFrame()
   {
     getContentPane().setLayout(null);
     setIconImage(new ImageIcon("pictures/icon.png").getImage());
     setupGUI();
     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
     setResizable(false);
   }
   void setupGUI()
   {
    bildPatient = new JButton();
    bildPatient.setLocation(16,135);
    bildPatient.setSize(172,225);
    bildPatient.setToolTipText("Bild Patient");
    getContentPane().add(bildPatient);
    
    bildPatient.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            String auText = "A";
            int auInt = (int) (Math.random()*10)+1;
            for(int i = 0; i < auInt; i++){
                auText += "u";
            }
            System.out.println(auText);
            System.out.println("");
        }
    });

    Monolo = new JButton();
    Monolo.setLocation(16,26);
    Monolo.setSize(747,94);
    Monolo.setToolTipText("Monolog");
    getContentPane().add(Monolo);
    
    Monolo.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            int beschwerInt = (int) (Math.random()*10)+1;
            //Texte mit KI generiert
            if (beschwerInt == 1) {
                System.out.println("Nehmen Sie mich hier überhaupt ernst?!");
            } else if (beschwerInt == 2) {
                System.out.println("Ich habe wirklich Schmerzen, das ist kein Spaß!");
            } else if (beschwerInt == 3) {
                System.out.println("Hallo?! Hört mir hier eigentlich irgendjemand zu?");
            } else if (beschwerInt == 4) {
                System.out.println("Warum dauert das denn so ewig? Ich warte schon Stunden!");
            } else if (beschwerInt == 5) {
                System.out.println("Glauben Sie mir etwa nicht, wie schlecht es mir geht?");
            } else if (beschwerInt == 6) {
                System.out.println("Ist das hier eine Notaufnahme oder ein Wartezimmer-Simulator?");
            } else if (beschwerInt == 7) {
                System.out.println("Ich zahle doch nicht umsonst Krankenkassenbeiträge für sowas!");
            } else if (beschwerInt == 8) {
                System.out.println("Kann mal bitte ein echter Arzt kommen?!");
            } else if (beschwerInt == 9) {
                System.out.println("Wenn mir hier nicht gleich geholfen wird, gehe ich woanders hin!");
            } else if (beschwerInt == 10) {
                System.out.println("Unverschämtheit! Ich werde mich über diese Klinik beschweren!");
            }
            System.out.println("");
        }
    });

    String Triage_tmp[]={"auswählen","1","2","3","4","5"};
    Triage = new JComboBox(Triage_tmp);
    Triage.setLocation(210,136);
    Triage.setSize(100,50);
    Triage.setVisible(true);
    Triage.setEditable(false);
    Triage.setToolTipText("Triage");
    getContentPane().add(Triage);

    Vorname = new JLabel();
    Vorname.setLocation(345,136);
    Vorname.setSize(125,50);
    Vorname.setToolTipText("Vorname");
    getContentPane().add(Vorname);

    Nachnahme = new JLabel();
    Nachnahme.setLocation(515,135);
    Nachnahme.setSize(125,50);
    Nachnahme.setToolTipText("Nachnahme");
    getContentPane().add(Nachnahme);

    aufrufenNeu = new JButton();
    aufrufenNeu.setLocation(345,199);
    aufrufenNeu.setSize(125,30);
    aufrufenNeu.setText("Neuen Patienten rufen");
    aufrufenNeu.setToolTipText("rufen");
    getContentPane().add(aufrufenNeu);
    
    aufrufenWarteliste = new JButton();
    aufrufenWarteliste.setLocation(515,199);
    aufrufenWarteliste.setSize(125,30);
    aufrufenWarteliste.setText("Aus Warteschlange rufen");
    aufrufenWarteliste.setToolTipText("rufen");
    getContentPane().add(aufrufenWarteliste);
    
    aufrufenWarteliste.addActionListener(new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            Main.aufrufen();
        }
    });


    room1 = new JButton();
    room1.setLocation(345,252);
    room1.setSize(125,40);
    room1.setText("Behandlung I");
    room1.setForeground(Color.WHITE);
    room1.setToolTipText("Behandlung I zuweisen");
    getContentPane().add(room1);
    
    room1.addActionListener(new ActionListener() {
        public void  actionPerformed(ActionEvent e) {   
            Main.behandeln(1);
        }
    });
    
    room2 = new JButton();
    room2.setLocation(515,252);
    room2.setSize(125,40);
    room2.setText("Behandlung II");
    room2.setForeground(Color.WHITE);
    room2.setToolTipText("Behandlung II zuweisen");
    getContentPane().add(room2);
    
    room2.addActionListener(new ActionListener() {
        public void  actionPerformed(ActionEvent e) {   
            Main.behandeln(2);
        }
    });

    room3 = new JButton();
    room3.setLocation(345,306);
    room3.setSize(125,40);
    room3.setText("Behandlung III");
    room3.setForeground(Color.WHITE);
    room3.setToolTipText("Behandlung III zuweisen");
    getContentPane().add(room3);
    
    room3.addActionListener(new ActionListener() {
        public void  actionPerformed(ActionEvent e) {   
            Main.behandeln(3);
        }
    });
    
    room4 = new JButton();
    room4.setLocation(515,306);
    room4.setSize(125,40);
    room4.setText("Behandlung IV");
    room4.setForeground(Color.WHITE);
    room4.setToolTipText("Behandlung IV zuweisen");
    getContentPane().add(room4);
    
    room4.addActionListener(new ActionListener() {
        public void  actionPerformed(ActionEvent e) {   
            Main.behandeln(4);
        }
    });
    
    Fertig = new JButton();
    Fertig.setLocation(220,300);
    Fertig.setSize(75,25);
    Fertig.setText("fertig");
    Fertig.setToolTipText("fertig");
    getContentPane().add(Fertig);
    
    Fertig.addActionListener(new ActionListener() {
        public void  actionPerformed(ActionEvent e) {
            if(Triage.getSelectedItem().toString() != "auswählen"){
                Main.fertigAction(Integer.parseInt(Triage.getSelectedItem().toString()));
                Triage.setSelectedItem("auswählen");
                Main.newEmergency();
            } else {
                System.out.println("Bitte eine Dringlichkeitsstufe auswählen!");
                System.out.println("");
            }
            
            
        }
    });

    setTitle("Notaufnahmesimulator");
    setSize(800,400);
    setVisible(true);
    setResizable(true);
    
    
   }
   
   public void drawPatient(String pictureSource){
       bildPatient.setIcon(new ImageIcon(pictureSource));
   }
   
   public void setMonolog(String pMonolog){
       Monolo.setText(pMonolog);
   }
   
   public void setVorname(String pVorname){
       Vorname.setText(pVorname);
   }
   
   public void setNachname(String pNachname){
       Nachnahme.setText(pNachname);
   }
   
   public void setBackgroundColor(Color pColor){
       bildPatient.setBackground(pColor);
   }
   
   public void setBackgroundColorRoom1(Color pColor){
       room1.setBackground(pColor);
   }
   
   public void setBackgroundColorRoom2(Color pColor){
       room2.setBackground(pColor);
   }
   
   public void setBackgroundColorRoom3(Color pColor){
       room3.setBackground(pColor);
   }
   
   public void setBackgroundColorRoom4(Color pColor){
       room4.setBackground(pColor);
   }
   
    public static void main( String args[] )
   {
   }
}  
