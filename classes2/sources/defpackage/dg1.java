package defpackage;

import defpackage.t61;
import defpackage.v61;
import defpackage.w61;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class dg1 extends hg1 implements t61 {
    public dg1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    @Override // defpackage.ip
    public k61 computeReflected() {
        return g12.e(this);
    }

    @Override // defpackage.w61
    public Object getDelegate() {
        return ((t61) getReflected()).getDelegate();
    }

    @Override // defpackage.w61
    /* renamed from: getGetter, reason: collision with other method in class */
    public w61.a mo93getGetter() {
        ((t61) getReflected()).mo93getGetter();
        return null;
    }

    @Override // defpackage.t61
    /* renamed from: getSetter, reason: collision with other method in class */
    public t61.a mo94getSetter() {
        ((t61) getReflected()).mo94getSetter();
        return null;
    }

    @Override // defpackage.lm0
    public Object invoke() {
        return get();
    }

    public /* bridge */ /* synthetic */ v61.a getGetter() {
        mo93getGetter();
        return null;
    }

    public /* bridge */ /* synthetic */ s61 getSetter() {
        mo94getSetter();
        return null;
    }
}
