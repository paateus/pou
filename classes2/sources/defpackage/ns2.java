package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ns2 extends gk2 implements bq2 {
    public ns2(int i) {
        super(1, Integer.MAX_VALUE, qn.b);
        d(Integer.valueOf(i));
    }

    @Override // defpackage.bq2
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public Integer getValue() {
        Integer numValueOf;
        synchronized (this) {
            numValueOf = Integer.valueOf(((Number) L()).intValue());
        }
        return numValueOf;
    }

    public final boolean Z(int i) {
        boolean zD;
        synchronized (this) {
            zD = d(Integer.valueOf(((Number) L()).intValue() + i));
        }
        return zD;
    }
}
