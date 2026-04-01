package chemistry;

/*
 *
 * @author Martin Pröhl alias MythGraphics
 * @version 1.0.2
 *
 */

import java.util.Arrays;
import java.util.StringTokenizer;
import util.CharUtil;

public class Chemistry {

    public final static String[] ELEMENTS      = {"C", "H", "N", "O", "F", "Cl", "Br", "I"};
    public final static int[]    WERTIGKEITEN  = {4, 1, 3, 2, 1, 1, 1, 1};

    private static String[] elements;
    private static int[]    factors;

    private Chemistry() {}

    /**
     * Bastelt aus dem Formel-String Arrays
     *
     * @param formel
     */
    private static void initArrays(String formel) {
        char[] formelarray = formel.toCharArray();
        int value = 0;
        // Suche nach Großbuchstaben --> Anzahl an Elementen
        for (int i = 0; i < formelarray.length; ++i) {
            if ( Character.isUpperCase( formelarray[i] )) {
                value++;
            }
        }
        // initiallisiere Arrays
        elements = new String[value];
        factors  = new int[value];
        Arrays.fill(factors, 0);
        value = 0;
        for (char c : formelarray) {
            if ( Character.isUpperCase( formelarray[c] )) {
                elements[value] = String.valueOf(c);
            } else if ( Character.isLowerCase(c)) {
                elements[value] += String.valueOf(c);
            } else if ( CharUtil.isDecimalNumber(c)) {
                factors[value] = (factors[value] * 10) + c;
            }
            value++;
        }
    }

    private static int getWertigkeit(String s) throws InvalidElementException {
        for (int i = 0; i < ELEMENTS.length; ++i) {
            if ( ELEMENTS[i].equals(s) ) {
                return WERTIGKEITEN[i];
            }
        }
        throw new InvalidElementException("Element \"" + s + "\" unbekannt.");
    }

    /**
     * DBÄ: DoppelBindungsÄquivalent
     * ½∑(AnzahlAtome*(Wertigkeit-2)+2)
     *
     * @param formel
     * @return DoppelBindungsÄquivalent
     * @throws InvalidElementException If an element is unknown.
     */
    public static int getDBÄ(String formel) throws InvalidElementException {
        initArrays(formel);
        int value = 0;
        for (int i = 0; i < elements.length; ++i) {
            value += factors[i] * ( getWertigkeit( elements[i] ) - 2 ) + 2;
        }
        value /= 2;
        return value;
    }

    /**
     * Berechnet die molare Masse aus einer Formel über calcMoMa(); ersetzt "[]" durch "()"
     *
     * @param formel Formel-String
     * @return molare Masse
     */
    public static double getMoMa(String formel) {
        if ( formel.contains("[") ) {
             formel = formel.replace('[', '(');
             formel = formel.replace(']', ')');
        }
        // Splittet die Formel in 2 Teile auf; "*" als Trennzeichen
        double formel1, formel2 = 0.0;
        StringTokenizer tokenizer = new StringTokenizer(formel, "*", false);
        formel1 = calcMoMa( tokenizer.nextToken() );
        if ( tokenizer.hasMoreTokens() ) {
            formel2 = calcMoMa( tokenizer.nextToken() );
        }
        return (formel1 + formel2);
    }

    /**
     * Formel muss aus Buchstaben und, optional, Zahlen bestehen;<br />
     * Runde Klammern sind zulässig (werden über getMultiplikat() aufgelöst)
     *
     * @param formel Formel-String
     * @return molare Masse
     */
    private static double calcMoMa(String formel) {
        char[] formelarray;
        int value;
        if ( formel.indexOf('(') != -1 ) {
            // Auflösen der Klammern
            formelarray = getMultiplikat(formel).toCharArray();
        } else {
            formelarray = formel.toCharArray();
        }
        // enthält ab hier nun keine Klammern mehr
        int multi = 0, counter = 0;
        double moma = 0.0;
        while ( CharUtil.isDecimalNumber( formelarray[counter] )) {
            multi *= 10 + java.lang.Character.getNumericValue( formelarray[counter] );
            ++counter;
        }
        if ( counter == 0 ) {
            multi = 1;
        }
        while ( counter < formelarray.length ) {
            value = 0;
            double wert;
            if (( counter+1 < formelarray.length ) && Character.isLowerCase( formelarray[counter+1] )) {
                wert =  Elements.getRelativeAtomicMass( Elements.getOrdinalNumber( String.valueOf( formelarray[counter]
                        ).concat( String.valueOf( formelarray[counter+1] ))));
                counter += 2;
            } else {
                wert =  Elements.getRelativeAtomicMass( Elements.getOrdinalNumber( String.valueOf( formelarray[counter] )));
                ++counter;
            }
            while (( counter < formelarray.length ) && CharUtil.isDecimalNumber( formelarray[counter] )) {
                value = (value * 10) + Character.getNumericValue( formelarray[counter] );
                ++counter;
            }
            if (value > 0) {
                wert *= value;
            }
            moma += wert;
        }
        moma *= multi;
        return moma;
    }

    /**
     * Ausmultiplizieren verschachtelter und gestaffelter Klammern über Positions-Bestimmung
     * der Klammern<br />
     * <br />
     * offene Klammer vor erster geschlossener Klammer gehören immer zusammen<br />
     * <br />
     * Rekursives Auflösen (verschatelte Klammern) und iteratives Auflösen (bei gestaffelten
     * Klammern) mit getSingleMultiplikat()
     *
     * @param formel Formel-String
     * @return aufgelöster String
     */
    private static String getMultiplikat(String formel) {
        StringBuffer sb = new StringBuffer(formel);
        String ergebnis;
        int currentStartBracket = -1, currentStopBracket = -1;
        for (int i = -1; i < sb.length(); ++i) {
            if (i == -1) {
                currentStartBracket  = -1;
                currentStopBracket   = -1;
                ++i;
            }
            if (sb.charAt(i) == '(') {
                currentStartBracket = i;
            }
            if (sb.charAt(i) == ')') {
                currentStopBracket = i;
            }
            if (currentStopBracket != -1) {
                int j = 0;
                while (
                    ( i+j+1 < sb.length() ) &&
                    ( CharUtil.isDecimalNumber( sb.charAt( i+j+1 ))))
                {
                    ++j;
                }
                String part = sb.substring(currentStartBracket, currentStopBracket + j + 1);
                sb = sb.delete(currentStartBracket, currentStopBracket + j + 1);
                sb = sb.insert(currentStartBracket, getSingleMultiplikat(part));                                        // Iterative Klammer-Auflösung
                i = -2;
            }
        }
        ergebnis = sb.toString();
        if ( ergebnis.contains( ")" )) {
            return getMultiplikat(ergebnis);                                                                            // Klammern rekursiv auflösen
        } else {
            return ergebnis;
        }
    }

    /**
     * Löst stöchometrisch Klammern auf.<br />
     * Eingabe-Form: (Formel)n<br />
     * Es muß exakt ein Klammerpaar vorhanden sein;<br />
     * n ist optional
     *
     * @param formel Formel-String
     * @return aufgelöster String
     */
    private static String getSingleMultiplikat(String formel) {
        StringTokenizer tokenizer = new StringTokenizer(formel, ")", false);
        StringBuilder ergebnis = new StringBuilder();
        int multi = 1;
        int counter = 1;                                                                                                // da Index 0 "(" enthält
        char[] formelarray = tokenizer.nextToken().toCharArray();
        if ( tokenizer.hasMoreElements() ) {
            multi = Integer.parseInt( tokenizer.nextToken() );
        }
        while (counter < formelarray.length) {
            int multi2 = 0;
            ergebnis.append( formelarray[counter] );
            ++counter;
            if ( (counter < formelarray.length) && Character.isLowerCase( formelarray[counter] )) {
                ergebnis.append( formelarray[counter] );
                ++counter;
            }
            while (
                (counter < formelarray.length) &&
                CharUtil.isDecimalNumber( formelarray[counter] )
            ) {
                multi2 = (multi2 * 10) + Character.getNumericValue( formelarray[counter] );
                ++counter;
            }
            if (multi2 == 0) {
                multi2 = 1;
            }
            ergebnis.append(multi2 * multi);
        }
        return ergebnis.toString();
    }

}
