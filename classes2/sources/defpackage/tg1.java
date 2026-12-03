package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class tg1 {
    public static final ot2 a = new ot2("NO_OWNER");
    public static final ot2 b = new ot2("ALREADY_LOCKED_BY_OWNER");

    public static final ng1 a(boolean z) {
        return new sg1(z);
    }

    public static /* synthetic */ ng1 b(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(z);
    }
}
