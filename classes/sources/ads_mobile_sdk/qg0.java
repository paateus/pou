package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.s84;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qg0 implements s84 {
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

    public qg0(vf0 vf0Var) {
        this.a = vf0Var;
    }

    public final rg0 a() {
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
        return new rg0(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
    }

    @Override // defpackage.wg3
    public final Object b(boolean z) {
        this.i = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.wg3
    public final Object c(boolean z) {
        this.j = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(pb pbVar) {
        pbVar.getClass();
        this.k = pbVar;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(BaseRequest baseRequest) {
        baseRequest.getClass();
        this.c = baseRequest;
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

    @Override // defpackage.wg3
    public final Object a(n03 n03Var) {
        n03Var.getClass();
        this.d = n03Var;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(m13 m13Var) {
        m13Var.getClass();
        this.h = m13Var;
        return this;
    }

    @Override // defpackage.wg3
    public final Object a(j53 j53Var) {
        j53Var.getClass();
        this.b = j53Var;
        return this;
    }
}
