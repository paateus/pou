package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class nt1 extends gl2 {
    public nt1(int i, int i2, int i3) {
        super(16, i, 1, i2, i3);
    }

    @Override // defpackage.gl2
    public void g(JSONObject jSONObject, int i, int i2) {
        super.g(jSONObject, i, i2);
        if (i2 < 74) {
            this.i.g(jSONObject.optInt("nC"));
        }
    }

    @Override // defpackage.gl2
    public void h(App app, zp2 zp2Var, g33 g33Var, boolean z) {
        super.h(app, zp2Var, g33Var, z);
        zp2Var.t0.x();
        zp2Var.t0.d(this.c);
        if (g33Var instanceof m42) {
            ((m42) g33Var).i0();
        }
    }

    public boolean k(zp2 zp2Var, ut1 ut1Var, g33 g33Var) {
        this.i.e();
        g33Var.a.m.d(ap2.A);
        return true;
    }

    public Bitmap l(App app) {
        return n23.t("potions/" + this.c + ".png");
    }

    public abstract String m();

    public abstract String n();
}
