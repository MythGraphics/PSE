/*
 *
 */

package pse;

/**
 *
 * @author  Martin Pröhl alias MythGraphics
 * @version 1.0.2
 *
 */

public class Main {

    public final static String NAME    = "MythGraphics PSE";
    public final static String VERSION = "1.1.2";

    public static void main(String[] args) {
        new Main(args);
    }

    private void startGUI(int i) {
        java.awt.EventQueue.invokeLater( () -> {
            /* TODO hier GUI-Frame einbauen
            * new GUIFrame1().setVisible(true);
            */
            if ( i == 1 ) {
                new Frame1().setVisible(true);
            }
            else if ( i == 2 ) {
                new Frame2().setVisible(true);
            }
        });
    }

    public Main(String[] args) {
        if (( args.length == 0 ) || args[0].equalsIgnoreCase( "1" )) {
            startGUI(1);
        }
        else if ( args[0].equalsIgnoreCase( "2" )) {
            startGUI(2);
        }
        else if ( args[0].equalsIgnoreCase( "--help" )) {
            printHelp();
        }
        else if ( args[0].equalsIgnoreCase( "--version" )) {
            System.out.println(NAME + " v" + VERSION);
        } else {
            System.err.println( "Parameter \"" + args[0] + "\" unbekannt" );
            System.out.println();
            printHelp();
        }
    }

    private static void printHelp() {
        System.out.println("Parameter:");
        System.out.println("  1             lädt das grafische Interface Nr. 1");
        System.out.println("  2             lädt das grafische Interface Nr. 2");
        System.out.println("  --help        zeigt diese Hilfe an");
        System.out.println("  --version     zeigt Programm-Version an");
        System.out.println();
    }

}
