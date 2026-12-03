package defpackage;

import android.content.Context;
import com.android.billingclient.api.BillingResult;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjj;
import com.google.android.gms.internal.play_billing.zzjl;
import com.google.android.gms.internal.play_billing.zzjn;
import com.google.android.gms.internal.play_billing.zzjp;
import com.google.android.gms.internal.play_billing.zzjq;
import com.google.android.gms.internal.play_billing.zzju;
import com.google.android.gms.internal.play_billing.zzjx;
import com.google.android.gms.internal.play_billing.zzjz;
import com.google.android.gms.internal.play_billing.zzka;
import com.google.android.gms.internal.play_billing.zzkd;
import com.google.android.gms.internal.play_billing.zzke;
import com.google.android.gms.internal.play_billing.zzkg;
import com.google.android.gms.internal.play_billing.zzko;
import com.google.android.gms.internal.play_billing.zzku;
import com.google.android.gms.internal.play_billing.zzkw;
import com.google.android.gms.internal.play_billing.zzld;
import com.google.android.gms.internal.play_billing.zzlg;
import com.google.android.gms.internal.play_billing.zzlk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qh4 implements lh4 {
    public zzkg b;
    public final rh4 c;

    public qh4(Context context, zzkg zzkgVar) {
        this.c = new rh4(context);
        this.b = zzkgVar;
    }

    @Override // defpackage.lh4
    public final void a(zzlg zzlgVar) {
        try {
            rh4 rh4Var = this.c;
            zzku zzkuVarG = zzkw.G();
            zzkuVarG.y(this.b);
            zzkuVarG.z(zzlgVar);
            rh4Var.a((zzkw) zzkuVarG.j());
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void b(zzjp zzjpVar) {
        try {
            p(zzjpVar, this.b);
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void c(zzjl zzjlVar, int i, long j) {
        try {
            zzke zzkeVar = (zzke) this.b.u();
            zzkeVar.u(i);
            zzkg zzkgVar = (zzkg) zzkeVar.j();
            this.b = zzkgVar;
            if (j != 0) {
                zzke zzkeVar2 = (zzke) zzkgVar.u();
                zzkeVar2.x(j);
                zzkgVar = (zzkg) zzkeVar2.j();
            }
            o(zzjlVar, zzkgVar);
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void d(zzjx zzjxVar) {
        try {
            zzku zzkuVarG = zzkw.G();
            zzkuVarG.y(this.b);
            zzkuVarG.u(zzjxVar);
            this.c.a((zzkw) zzkuVarG.j());
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void e(long j) {
        try {
            zzka zzkaVarE = zzkd.E();
            zzkaVarE.x(4);
            zzkaVarE.s(zzjz.PLAY_BILLING_ACTIVITY_CREATED_ACTION);
            zzkd zzkdVar = (zzkd) zzkaVarE.j();
            zzku zzkuVarG = zzkw.G();
            zzkg zzkgVar = this.b;
            if (j != 0) {
                zzke zzkeVar = (zzke) zzkgVar.u();
                zzkeVar.x(j);
                zzkgVar = (zzkg) zzkeVar.j();
            }
            zzkuVarG.y(zzkgVar);
            zzkuVarG.x(zzkdVar);
            this.c.a((zzkw) zzkuVarG.j());
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void f(zzld zzldVar) {
        try {
            zzku zzkuVarG = zzkw.G();
            zzkuVarG.y(this.b);
            zzka zzkaVarE = zzkd.E();
            zzkaVarE.u("ProxyBillingBroadcastReceiver");
            zzkaVarE.x(2);
            zzkaVarE.v(zzldVar);
            zzkuVarG.v(zzkaVarE);
            this.c.a((zzkw) zzkuVarG.j());
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void g(zzjp zzjpVar, long j, boolean z) {
        try {
            zzjn zzjnVar = (zzjn) zzjpVar.u();
            zzko zzkoVar = (zzko) zzjpVar.H().u();
            zzkoVar.s(z);
            zzjnVar.u(zzkoVar);
            zzjp zzjpVar2 = (zzjp) zzjnVar.j();
            zzkg zzkgVar = this.b;
            if (j != 0) {
                zzke zzkeVar = (zzke) zzkgVar.u();
                zzkeVar.x(j);
                zzkgVar = (zzkg) zzkeVar.j();
            }
            p(zzjpVar2, zzkgVar);
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void h(zzlk zzlkVar) {
        if (zzlkVar == null) {
            return;
        }
        try {
            zzku zzkuVarG = zzkw.G();
            zzkuVarG.y(this.b);
            zzkuVarG.A(zzlkVar);
            this.c.a((zzkw) zzkuVarG.j());
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void i(BillingResult billingResult, long j) {
        try {
            zzka zzkaVarE = zzkd.E();
            zzkaVarE.x(4);
            zzkaVarE.s(zzjz.IN_APP_BILLING_RESULT_UPDATE_ACTION);
            if (billingResult != null) {
                zzjq zzjqVarF = zzju.F();
                zzjqVarF.y(billingResult.getResponseCode());
                zzjqVarF.t(billingResult.getDebugMessage());
                zzkaVarE.t(zzjqVarF);
            }
            zzku zzkuVarG = zzkw.G();
            zzkg zzkgVar = this.b;
            if (j != 0) {
                zzke zzkeVar = (zzke) zzkgVar.u();
                zzkeVar.x(j);
                zzkgVar = (zzkg) zzkeVar.j();
            }
            zzkuVarG.y(zzkgVar);
            zzkuVarG.v(zzkaVarE);
            this.c.a((zzkw) zzkuVarG.j());
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void j(zzjl zzjlVar, int i, long j, boolean z) {
        try {
            zzke zzkeVar = (zzke) this.b.u();
            zzkeVar.u(i);
            this.b = (zzkg) zzkeVar.j();
            zzjj zzjjVar = (zzjj) zzjlVar.u();
            zzko zzkoVar = (zzko) zzjlVar.K().u();
            zzkoVar.s(z);
            zzjjVar.v(zzkoVar);
            zzjl zzjlVar2 = (zzjl) zzjjVar.j();
            zzkg zzkgVar = this.b;
            if (j != 0) {
                zzke zzkeVar2 = (zzke) zzkgVar.u();
                zzkeVar2.x(j);
                zzkgVar = (zzkg) zzkeVar2.j();
            }
            o(zzjlVar2, zzkgVar);
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void k(zzjl zzjlVar, int i) {
        try {
            zzke zzkeVar = (zzke) this.b.u();
            zzkeVar.u(i);
            this.b = (zzkg) zzkeVar.j();
            l(zzjlVar);
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void l(zzjl zzjlVar) {
        try {
            o(zzjlVar, this.b);
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void m(zzjl zzjlVar, long j, boolean z) {
        try {
            zzjj zzjjVar = (zzjj) zzjlVar.u();
            zzko zzkoVar = (zzko) zzjlVar.K().u();
            zzkoVar.s(z);
            zzjjVar.v(zzkoVar);
            zzjl zzjlVar2 = (zzjl) zzjjVar.j();
            zzkg zzkgVar = this.b;
            if (j != 0) {
                zzke zzkeVar = (zzke) zzkgVar.u();
                zzkeVar.x(j);
                zzkgVar = (zzkg) zzkeVar.j();
            }
            o(zzjlVar2, zzkgVar);
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.lh4
    public final void n(zzjp zzjpVar, int i) {
        try {
            zzke zzkeVar = (zzke) this.b.u();
            zzkeVar.u(i);
            this.b = (zzkg) zzkeVar.j();
            b(zzjpVar);
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    public final void o(zzjl zzjlVar, zzkg zzkgVar) {
        if (zzjlVar == null) {
            return;
        }
        try {
            zzku zzkuVarG = zzkw.G();
            zzkuVarG.y(zzkgVar);
            zzkuVarG.s(zzjlVar);
            this.c.a((zzkw) zzkuVarG.j());
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }

    public final void p(zzjp zzjpVar, zzkg zzkgVar) {
        if (zzjpVar == null) {
            return;
        }
        try {
            zzku zzkuVarG = zzkw.G();
            zzkuVarG.y(zzkgVar);
            zzkuVarG.t(zzjpVar);
            this.c.a((zzkw) zzkuVarG.j());
        } catch (Throwable th) {
            zzc.o("BillingLogger", "Unable to log.", th);
        }
    }
}
