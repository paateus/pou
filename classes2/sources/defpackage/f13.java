package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class f13 {
    public static final int a(int i, int i2) {
        return vz0.b(i ^ Integer.MIN_VALUE, i2 ^ Integer.MIN_VALUE);
    }

    public static final int b(long j, long j2) {
        return vz0.c(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    public static final String c(long j, int i) {
        if (j >= 0) {
            String string = Long.toString(j, xs.a(i));
            string.getClass();
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, xs.a(i));
        string2.getClass();
        sb.append(string2);
        String string3 = Long.toString(j4, xs.a(i));
        string3.getClass();
        sb.append(string3);
        return sb.toString();
    }
}
