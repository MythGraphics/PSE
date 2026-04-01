package chemistry;

/**
 *
 * @author Martin Pröhl alias MythGraphics
 * @version 3.2.1
 *
 */

import java.util.Arrays;

public class Elements {

    public final static char SOLID  = 's';
    public final static char LIQUID = 'l';
    public final static char GAS    = 'g';

    public final static int[] NICHTMETALLE = {1,6,7,8,15,16,34};
    public final static int[] ALKALIMETALLE = {3,11,19,37,55,87};
    public final static int[] ERDALKALIMETALLE = {4,12,20,38,56,88};
    public final static int[] LANTHANOIDEN = {57,58,59,60,61,62,63,64,65,66,67,68,69,70,71};
    public final static int[] ACTINOIDEN = {89,90,91,92,93,94,95,96,97,98,99,100,101,102,103};
    public final static int[] EDELMETALLE = {29,47,79};
    public final static int[] HALBEDELMETALLE = {44,45,46,76,77,78};
    public final static int[] HALBMETALLE = {5,14,32,33,51,52,84};
    public final static int[] ÜBERGANGSMETALLE = {
        21,22,23,24,25,26,27,28,29,30,39,40,41,42,43,44,45,46,47,48,
        72,73,74,75,76,77,78,79,80,104,105,106,107,108,109,110,111,112
    };
    public final static int[] ANDERE_METALLE = {13,31,49,50,81,82,83,113,114,115,116};
    public final static int[] HAUPTGRUPPENMETALLE =
        Arrays.stream( new int[][]{ ALKALIMETALLE, ERDALKALIMETALLE, ANDERE_METALLE })
            .flatMapToInt(Arrays::stream)
            .toArray();
    public final static int[] HALOGENE = {9,17,35,53,85,117};
    public final static int[] EDELGASE = {10,18,36,54,86,118};

    public final static String NAME_DE[] = {
        "Wasserstoff","Helium","Lithium","Beryllium","Bor","Kohlenstoff","Stickstoff","Sauerstoff",
        "Fluor","Neon","Natrium","Magnesium","Aluminium","Silizium","Phosphor","Schwefel","Chlor",
        "Argon","Kalium","Calcium","Scandium","Titan","Vanadium","Chrom","Mangan","Eisen","Cobalt",
        "Nickel","Kupfer","Zink","Gallium","Germanium","Arsen","Selen","Brom","Krypton","Rubidium",
        "Strontium","Yttrium","Zirconium","Niobium","Molybdän","Technetium","Ruthenium","Rhodium",
        "Palladium","Silber","Cadmium","Indium","Zinn","Antimon","Tellur","Iod (Jod)","Xenon",
        "Cäsium","Barium","Lanthan","Cer","Praseodym","Neodym","Promethium","Samarium","Europium",
        "Gadolinium","Terbium","Dysprosium","Holmium","Erbium","Thulium","Ytterbium","Lutetium",
        "Hafnium","Tantal","Wolfram","Rhenium","Osmium","Iridium","Platin","Gold","Quecksilber",
        "Thallium","Blei","Bismut","Polonium","Astat","Radon","Francium","Radium","Actinium",
        "Thorium","Protactinium","Uran","Neptunium","Plutonium","Americium","Curium","Berkelium",
        "Californium","Einsteinium","Fermium","Mendelevium","Nobelium","Lawrencium","Rutherfordium",
        "Dubnium","Seaborgium","Bohrium","Hassium","Meitnerium","Darmstadtium","Roentgenium",
        "Copernicum","Nihonium","Flerovium","Moscovium","Livermorium","Tenness","Oganesson"
    };
    public final static String SYMBOL[] = {
        "H","He","Li","Be","B","C","N","O","F","Ne","Na","Mg","Al","Si","P","S","Cl","Ar","K","Ca",
        "Sc","Ti","V","Cr","Mn","Fe","Co","Ni","Cu","Zn","Ga","Ge","As","Se","Br","Kr","Rb","Sr",
        "Y","Zr","Nb","Mo","Tc","Ru","Rh","Pd","Ag","Cd","In","Sn","Sb","Te","I","Xe","Cs","Ba",
        "La","Ce","Pr","Nd","Pm","Sm","Eu","Gd","Tb","Dy","Ho","Er","Tm","Yb","Lu","Hf","Ta","W",
        "Re","Os","Ir","Pt","Au","Hg","Tl","Pb","Bi","Po","At","Rn","Fr","Ra","Ac","Th","Pa","U",
        "Np","Pu","Am","Cm","Bk","Cf","Es","Fm","Md","No","Lr","Rf","Db","Sg","Bh","Hs","Mt","Ds",
        "Rg","Cn","Nh","Fl","Mc","Lv","Ts","Og"
    };
    public final static double ATOMMASSEN[] = {
        1.00794,
        4.002602,
        6.941,
        9.012182,
        10.811,
        12.0107,
        14.00674,
        15.9994,
        18.9984032,
        20.1797,
        22.98977,
        24.305,
        26.981538,
        28.0855,
        30.973761,
        32.066,
        35.4527,
        39.948,
        39.0983,
        40.078,
        44.95591,
        47.867,
        50.9415,
        51.9961,
        54.938049,
        55.845,
        58.9332,
        58.6934,
        63.546,
        65.39,
        69.723,
        72.61,
        74.9216,
        78.96,
        79.904,
        83.8,
        85.4678,
        87.62,
        88.90585,
        91.224,
        92.90638,
        95.94,
        98.0,
        101.07,
        102.9055,
        106.42,
        107.8682,
        112.411,
        114.818,
        118.71,
        121.76,
        127.6,
        126.90447,
        0131.29,
        132.90545,
        137.327,
        138.9055,
        140.116,
        140.90765,
        144.24,
        145.0,
        150.36,
        151.964,
        157.25,
        158.92534,
        162.5,
        164.93032,
        167.26,
        168.93421,
        173.04,
        174.967,
        178.49,
        180.9479,
        183.84,
        186.207,
        190.23,
        192.217,
        195.078,
        196.96655,
        200.59,
        204.3833,
        207.2,
        208.9804,
        208,982416,
        209,987131,
        222.0175705,
        223.0197307,
        226.0254026,
        227.027747,
        232.03806,
        231.03588,
        238.02891,
        237.0481673,
        244.064198,
        243.0613727,
        247.070347,
        247.070299,
        251.07958,
        252.08297,
        257.095099,
        258.098425,
        259.10102,
        262.10969,
        261.10875,
        262.11415,
        266.12193,
        264.12473,
        277.0,
        268.13882,
        281.0,
        280.0,
        285.0,
        284.0,
        287.0,
        288.0,
        291.0,
        294.0,
        294.0
    };
    public final static int OXIDATIONSZAHLEN[][] = {
        {-1,1},{},{1},{2},{3},{-4,2,4},{-3,2,3,4,5},{-2,-1},{-1},{},{1},{2},{3},{-4,4},{-3,3,5},
        {-2,2,4,6},{-1,1,3,5,7},{},{1},{2},{3},{3,4},{2,3,4,5},{2,3,6},{-1,2,3,4,6,7},{-2,2,3,6},
        {-1,2,3},{2,3},{1,2},{2},{3},{4},{-3,3,5},{-2,4,6},{-1,1,3,5,7},{2,4},{1},{2},{3},{4},{3,5},
        {2,3,4,5,6},{7},{-2,2,3,4,6,8},{1,2,3,4,5},{2,4},{1,2},{2},{3},{2,4},{-3,3,5},{-2,4,6},
        {-1,1,5,7},{2,4,6},{1},{2},{3},{3,4},{3,4},{3},{3},{2,3},{2,3},{3},{3,4},{3},{3},{3},{2,3},
        {2,3},{3},{4},{5},{2,3,4,5,6},{-1,2,4,6,7},{-2,2,3,4,6,8},{-1,1,2,3,4,6},{2,4},{1,3},{1,2},
        {1,3},{2,4},{3,5},{2,4,6},{-1,1,3,5,7},{2},{1},{2},{3},{4},{4,5},{3,4,5,6},{3,4,5,6},
        {3,4,5,6},{3,4,5,6},{3,4},{3,4},{3,4},{3},{3},{3},{2,3},{3}
    }; // bis Elements 103
    public final static double ELEKTRONEGATIVITÄTEN[] = {
        2.2,
        0.0,
        1.0,
        1.5,
        2.0,
        2.5,
        3.1,
        3.5,
        4.1,
        0.0,
        1.0,
        1.2,
        1.5,
        1.7,
        2.1,
        2.4,
        2.8,
        0.0,
        0.9,
        1.0,
        1.2,
        1.3,
        1.5,
        1.6,
        1.6,
        1.6,
        1.7,
        1.8,
        1.8,
        1.7,
        1.8,
        2.0,
        2.2,
        2.5,
        2.7,
        0.0,
        0.9,
        1.0,
        1.1,
        1.2,
        1.2,
        1.3,
        1.4,
        1.4,
        1.5,
        1.4,
        1.4,
        1.5,
        1.5,
        1.7,
        1.8,
        2.0,
        2.2,
        0.0,
        0.9,
        1.0,
        1.1,
        1.1,
        1.1,
        1.1,
        1.1,
        1.1,
        1.0,
        1.1,
        1.1,
        1.1,
        1.1,
        1.1,
        1.1,
        1.1,
        1.1,
        1.2,
        1.3,
        1.4,
        1.5,
        1.5,
        1.6,
        1.4,
        1.4,
        1.5,
        1.4,
        1.6,
        1.7,
        1.8,
        2.0,
        0.0,
        0.9,
        1.0,
        1.0,
        1.1,
        1.1,
        1.2,
        1.2,
        1.2,
        1.2,
        1.2,
        1.2,
        1.2,
        1.2,
        1.2,
        1.2
    }; // bis Elements 101

    private final int element; // Elements-Nr. / Ordnungszahl / AtomicNumber

    public Elements(String symbol) {
        element = getOrdinalNumber(symbol);
    }

    public Elements(char[] symbol) {
        element = getOrdinalNumber( Arrays.toString( symbol ));
    }

    public int getOrdinalNumber() {
        return element;
    }

    public static int getOrdinalNumber(String symbol) {
        for ( int i = 0; i < SYMBOL.length; ++i ) {
            if ( symbol.equals( SYMBOL[i] )) {
                return i+1;
            }
        }
        return -1;
    }

    public static boolean isPartOf(int ordinal, int[] array) {
        return Arrays.binarySearch(array, ordinal) >= 0;
    }

    @Override
    public String toString() {
        return getNameDE(element);
    }

    public static String getNameDE(int ordinal) {
        if ( ordinal > NAME_DE.length ) {
            return null;
        }
        return NAME_DE[ordinal-1];
    }

    public static String getSymbol(int ordinal) {
        if ( ordinal > SYMBOL.length ) {
            return null;
        }
        return SYMBOL[ordinal-1];
    }

    public static int[] getOxidationStates(int ordnungszahl) {
        if ( ordnungszahl > OXIDATIONSZAHLEN.length ) {
            return null;
        }
        return OXIDATIONSZAHLEN[ordnungszahl-1];
    }

    public static double getElectronegativity(int ordnungszahl) {
        if ( ordnungszahl > ELEKTRONEGATIVITÄTEN.length ) {
            return Double.NaN;
        }
        return ELEKTRONEGATIVITÄTEN[ordnungszahl-1];
    }

    public static double getRelativeAtomicMass(int ordnungszahl) {
        if ( ordnungszahl > ATOMMASSEN.length ) {
            return Double.NaN;
        }
        return ATOMMASSEN[ordnungszahl-1];
    }

    /* für 20°C */
    public static char getStateOfAggregation(int ordnungszahl) {
        switch ( ordnungszahl ) {
            case 1:
            case 2:
            case 7:
            case 8:
            case 9:
            case 10:
            case 17:
            case 18:
            case 36:
            case 54:
            case 86:
                return GAS;
            case 35:
            case 80:
                return LIQUID;
            default:
                return SOLID;
        }
    }

    public static boolean isRadioactive(int ordnungszahl) {
        return ( ordnungszahl == 43 || ordnungszahl == 61 || ordnungszahl >= 84 );
    }

    /**
     * @param formel Formel, dessen molare Masse berechnet werden soll.
     * @return Die molare Masse der angegebenen Formel.
     * @see Chemistry#getMoMa(java.lang.String)
     */
    public static double getMoMa(String formel) {
        return Chemistry.getMoMa(formel);
    }

}
