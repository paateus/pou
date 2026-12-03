package defpackage;

import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class y80 extends x80 {
    public static final w80 d(char c, boolean z) {
        if (!z) {
            if (c == 'D') {
                return w80.h;
            }
            yb3.a("Invalid or unsupported duration ISO non-time unit: ", c);
            return null;
        }
        if (c == 'H') {
            return w80.g;
        }
        if (c == 'M') {
            return w80.f;
        }
        if (c == 'S') {
            return w80.e;
        }
        yb3.a("Invalid duration ISO time unit: ", c);
        return null;
    }

    public static final w80 e(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 100) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 115) {
                        if (iHashCode != 3494) {
                            if (iHashCode != 3525) {
                                if (iHashCode == 3742 && str.equals("us")) {
                                    return w80.c;
                                }
                            } else if (str.equals("ns")) {
                                return w80.b;
                            }
                        } else if (str.equals("ms")) {
                            return w80.d;
                        }
                    } else if (str.equals("s")) {
                        return w80.e;
                    }
                } else if (str.equals(InneractiveMediationDefs.GENDER_MALE)) {
                    return w80.f;
                }
            } else if (str.equals("h")) {
                return w80.g;
            }
        } else if (str.equals("d")) {
            return w80.h;
        }
        kn.a("Unknown duration unit short name: ".concat(str));
        return null;
    }
}
