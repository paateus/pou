package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import defpackage.n74;
import defpackage.x54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ag0 implements x54 {
    public final vf0 a;
    public SignalRequest b;
    public BaseRequest c;
    public Boolean d;
    public Boolean e;
    public NativeRequest f;
    public IconRequest g;

    public ag0(vf0 vf0Var) {
        this.a = vf0Var;
    }

    @Override // defpackage.x54
    public final n74 a() {
        defpackage.xv3.b(this.b, SignalRequest.class);
        defpackage.xv3.b(this.c, BaseRequest.class);
        defpackage.xv3.b(this.d, Boolean.class);
        defpackage.xv3.b(this.e, Boolean.class);
        defpackage.xv3.b(this.f, NativeRequest.class);
        defpackage.xv3.b(this.g, IconRequest.class);
        return new bg0(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
    }

    @Override // defpackage.x54
    public final x54 b() {
        this.e = Boolean.FALSE;
        return this;
    }

    @Override // defpackage.x54
    public final x54 c() {
        this.d = Boolean.FALSE;
        return this;
    }

    @Override // defpackage.x54
    public final x54 a(BaseRequest baseRequest) {
        baseRequest.getClass();
        this.c = baseRequest;
        return this;
    }

    @Override // defpackage.x54
    public final x54 a(SignalRequest signalRequest) {
        signalRequest.getClass();
        this.b = signalRequest;
        return this;
    }
}
