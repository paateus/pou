package defpackage;

import com.unity3d.services.UnityAdsConstants;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class sn2 extends ff1 {
    public ez2 A;
    public float p;
    public float q;
    public float r;
    public float s;
    public c62 t;
    public c62 u;
    public c62 v;
    public c62 w;
    public boolean x;
    public boolean y;
    public rn2 z;

    public sn2(int i, String str, JSONObject jSONObject, boolean z) {
        super(i, str, jSONObject, z);
        this.t = new c62();
        this.u = new c62();
    }

    @Override // defpackage.ff1, defpackage.mf1
    public void d() {
        super.d();
        this.f.g0(0.27f);
        ut1 ut1Var = this.f;
        this.r = ut1Var.o(ut1Var.q());
        this.u.g(0);
        this.s = -this.r;
        ut1 ut1Var2 = this.f;
        ut1Var2.i = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ut1Var2.j = 10;
        this.y = false;
        this.z = null;
        this.v = new c62();
        this.w = new c62();
        this.A = null;
    }
}
