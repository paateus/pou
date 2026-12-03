package com.google.android.datatransport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class Encoding {
    public final String a;

    public Encoding(String str) {
        if (str != null) {
            this.a = str;
        } else {
            vo.a("name is null");
            throw null;
        }
    }

    public static Encoding b(String str) {
        return new Encoding(str);
    }

    public String a() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Encoding) {
            return this.a.equals(((Encoding) obj).a);
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode() ^ 1000003;
    }

    public String toString() {
        return "Encoding{name=\"" + this.a + "\"}";
    }
}
