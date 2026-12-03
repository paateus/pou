package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.a44;
import defpackage.bz3;
import defpackage.p74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qz2 extends px2 {
    public final NativeAdRequest n;
    public final defpackage.kj3 o;
    public final int p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz2(o20 o20Var, o20 o20Var2, NativeAdRequest nativeAdRequest, ks3 ks3Var, ex0 ex0Var, g83 g83Var, String str, j53 j53Var, ja1 ja1Var, boolean z, md1 md1Var, defpackage.vl3 vl3Var, int i, fk2 fk2Var, qn qnVar) {
        super(o20Var, o20Var2, ks3Var, ex0Var, g83Var, str, j53Var, nativeAdRequest, z, ja1Var, md1Var, fk2Var, qnVar);
        o20Var.getClass();
        o20Var2.getClass();
        nativeAdRequest.getClass();
        ks3Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        str.getClass();
        j53Var.getClass();
        ja1Var.getClass();
        md1Var.getClass();
        vl3Var.getClass();
        fk2Var.getClass();
        qnVar.getClass();
        this.n = nativeAdRequest;
        this.o = vl3Var;
        this.p = i;
    }

    @Override // ads_mobile_sdk.px2
    public final Object b(r10 r10Var) {
        Object obj = this.o.get();
        obj.getClass();
        ug0 ug0VarD = ((ug0) ((p74) a((defpackage.wg3) obj, this.n))).a((NativeRequest) this.n).a(this.p).d(false);
        ug0VarD.o = new a44();
        return ((si1) ((bz3) ug0VarD.a().K0.get())).a(r10Var);
    }
}
