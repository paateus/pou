package defpackage;

import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rp0 extends wx0 {
    public rp0(fn1 fn1Var) {
        super(fn1Var, n23.t("icons/phone/go_home.png"), ((j60) fn1Var).a.getString(xz1.n2));
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        if (this.d instanceof zn1) {
            AppView.p(this.c.e(), this.c, (h33) null);
        } else {
            AppView.p(this.b.j.e(), this.b.j, (h33) null);
        }
    }
}
