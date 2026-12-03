package defpackage;

import defpackage.v61;
import defpackage.x61;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class jy1 extends ly1 implements x61 {
    public jy1(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    @Override // defpackage.ip
    public k61 computeReflected() {
        return g12.h(this);
    }

    @Override // defpackage.x61
    public Object getDelegate(Object obj) {
        return ((x61) getReflected()).getDelegate(obj);
    }

    @Override // defpackage.x61
    /* renamed from: getGetter, reason: collision with other method in class */
    public x61.a mo180getGetter() {
        ((x61) getReflected()).mo180getGetter();
        return null;
    }

    @Override // defpackage.nm0
    public Object invoke(Object obj) {
        return get(obj);
    }

    public /* bridge */ /* synthetic */ v61.a getGetter() {
        mo180getGetter();
        return null;
    }
}
