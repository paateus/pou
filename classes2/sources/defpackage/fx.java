package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class fx implements r10 {
    public static final fx a = new fx();

    @Override // defpackage.r10
    public a20 getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // defpackage.r10
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
