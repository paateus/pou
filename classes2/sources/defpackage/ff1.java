package defpackage;

import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class ff1 extends mf1 {
    public c62 j;
    public c62 k;
    public c62 l;
    public boolean m;
    public boolean n;
    public double o;

    public ff1(int i, String str, JSONObject jSONObject, boolean z) {
        super(i, str, jSONObject, z);
        this.j = new c62();
        this.k = new c62();
        this.l = new c62();
    }

    @Override // defpackage.mf1
    public void d() {
        this.m = false;
        this.j.g(0);
        this.k.g(0);
    }
}
