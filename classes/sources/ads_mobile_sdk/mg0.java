package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconAdRequest;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.o24;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mg0 implements o24 {
    public final vf0 a;
    public j53 b;
    public BaseRequest c;
    public n03 d;
    public tn1 e;
    public md1 f;
    public Boolean g;
    public m13 h;
    public Boolean i;
    public Boolean j;
    public pb k;
    public NativeRequest l;
    public IconRequest m;
    public Integer n;
    public Boolean o;
    public defpackage.hp3 p;

    public mg0(vf0 vf0Var) {
        this.a = vf0Var;
    }

    public final ng0 a() {
        defpackage.xv3.b(this.b, j53.class);
        defpackage.xv3.b(this.c, BaseRequest.class);
        defpackage.xv3.b(this.d, n03.class);
        defpackage.xv3.b(this.e, tn1.class);
        defpackage.xv3.b(this.f, md1.class);
        defpackage.xv3.b(this.g, Boolean.class);
        defpackage.xv3.b(this.h, m13.class);
        defpackage.xv3.b(this.i, Boolean.class);
        defpackage.xv3.b(this.j, Boolean.class);
        defpackage.xv3.b(this.k, pb.class);
        defpackage.xv3.b(this.l, NativeRequest.class);
        defpackage.xv3.b(this.m, IconRequest.class);
        defpackage.xv3.b(this.n, Integer.class);
        defpackage.xv3.b(this.o, Boolean.class);
        defpackage.xv3.b(this.p, defpackage.hp3.class);
        return new ng0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p);
    }

    public final mg0 b() {
        this.o = Boolean.FALSE;
        return this;
    }

    @Override // defpackage.wg3
    public final Object c(boolean z) {
        this.j = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.wg3
    public final Object b(boolean z) {
        this.i = Boolean.FALSE;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(pb pbVar) {
        this.k = pbVar;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(BaseRequest baseRequest) {
        baseRequest.getClass();
        this.c = baseRequest;
        return this;
    }

    public final mg0 a(IconAdRequest iconAdRequest) {
        iconAdRequest.getClass();
        this.m = iconAdRequest;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(md1 md1Var) {
        md1Var.getClass();
        this.f = md1Var;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(tn1 tn1Var) {
        tn1Var.getClass();
        this.e = tn1Var;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(boolean z) {
        this.g = Boolean.valueOf(z);
        return this;
    }

    public final mg0 a(NativeAdRequest nativeAdRequest) {
        nativeAdRequest.getClass();
        this.l = nativeAdRequest;
        return this;
    }

    public final mg0 a(int i) {
        this.n = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(n03 n03Var) {
        n03Var.getClass();
        this.d = n03Var;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(m13 m13Var) {
        this.h = m13Var;
        return this;
    }

    public final mg0 a(defpackage.p14 p14Var) {
        this.p = p14Var;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(j53 j53Var) {
        j53Var.getClass();
        this.b = j53Var;
        return this;
    }
}
