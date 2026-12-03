package defpackage;

import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class hs2 extends fs2 {
    public static String c1(String str, int i) {
        str.getClass();
        if (i >= 0) {
            return str.substring(h02.e(i, str.length()));
        }
        gs2.a("Requested character count ", i, " is less than zero.");
        return null;
    }

    public static char d1(CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() != 0) {
            return charSequence.charAt(es2.X(charSequence));
        }
        throw new NoSuchElementException("Char sequence is empty.");
    }

    public static char e1(CharSequence charSequence) {
        charSequence.getClass();
        int length = charSequence.length();
        if (length == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (length == 1) {
            return charSequence.charAt(0);
        }
        kn.a("Char sequence has more than one element.");
        return (char) 0;
    }

    public static String f1(String str, int i) {
        str.getClass();
        if (i >= 0) {
            return str.substring(0, h02.e(i, str.length()));
        }
        gs2.a("Requested character count ", i, " is less than zero.");
        return null;
    }
}
