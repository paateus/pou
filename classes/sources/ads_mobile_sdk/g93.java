package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.rtb.SignalCallbacks;
import defpackage.d94;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g93 implements SignalCallbacks {
    public final long a;
    public final d94 b;
    public final xp c;
    public final m83 d;
    public final AtomicBoolean e;

    public g93(String str, u83 u83Var, long j, d94 d94Var, zp zpVar) {
        str.getClass();
        u83Var.getClass();
        d94Var.getClass();
        zpVar.getClass();
        this.a = j;
        this.b = d94Var;
        this.c = zpVar;
        this.d = new m83(str, u83Var.b().toString(), u83Var.a().toString(), null, null, 120);
        this.e = new AtomicBoolean(false);
    }

    public final void a(String str) {
        if (this.e.getAndSet(true)) {
            return;
        }
        m83 m83Var = this.d;
        m83Var.f = 2;
        a aVar = s80.b;
        this.b.getClass();
        m83Var.g = Long.valueOf(s80.y(s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), this.a)));
        m83Var.e = str;
        xp xpVar = this.c;
        a aVar2 = l32.b;
        xpVar.resumeWith(l32.b(this.d));
    }

    @Override // com.google.android.gms.ads.mediation.rtb.SignalCallbacks
    public final void onFailure(AdError adError) {
        adError.getClass();
        a(adError.getMessage());
    }

    @Override // com.google.android.gms.ads.mediation.rtb.SignalCallbacks
    public final void onSuccess(String str) {
        str.getClass();
        if (this.e.getAndSet(true)) {
            return;
        }
        m83 m83Var = this.d;
        m83Var.d = str;
        m83Var.f = 0;
        a aVar = s80.b;
        this.b.getClass();
        m83Var.g = Long.valueOf(s80.y(s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), this.a)));
        xp xpVar = this.c;
        a aVar2 = l32.b;
        xpVar.resumeWith(l32.b(this.d));
    }

    @Override // com.google.android.gms.ads.mediation.rtb.SignalCallbacks
    public final void onFailure(String str) {
        str.getClass();
        a(str);
    }
}
