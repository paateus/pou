package defpackage;

import defpackage.x61;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class fg1 extends hg1 implements u61 {
    public fg1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    @Override // defpackage.ip
    public k61 computeReflected() {
        return g12.f(this);
    }

    @Override // defpackage.x61
    public Object getDelegate(Object obj) {
        return ((u61) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.x61
    /* renamed from: getGetter */
    public x61.a mo180getGetter() {
        ((u61) getReflected()).mo180getGetter();
        return null;
    }

    @Override // defpackage.nm0
    public Object invoke(Object obj) {
        return get(obj);
    }
}
