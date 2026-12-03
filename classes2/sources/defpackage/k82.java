package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class k82 {
    public static final int a = eu2.e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);
    public static final ot2 b = new ot2("PERMIT");
    public static final ot2 c = new ot2("TAKEN");
    public static final ot2 d = new ot2("BROKEN");
    public static final ot2 e = new ot2("CANCELLED");
    public static final int f = eu2.e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    public static final l82 h(long j, l82 l82Var) {
        return new l82(j, l82Var, 0);
    }
}
