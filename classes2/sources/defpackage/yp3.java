package defpackage;

import android.content.Context;
import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;
import defpackage.vj3;
import java.util.Iterator;

/* loaded from: /content/classes2.dex */
public class yp3 implements vj3.a, yh3 {
    public static yp3 f;
    public float a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public final mm3 b;
    public final if3 c;
    public uj3 d;
    public zh3 e;

    public yp3(mm3 mm3Var, if3 if3Var) {
        this.b = mm3Var;
        this.c = if3Var;
    }

    public static yp3 d() {
        if (f == null) {
            f = new yp3(new mm3(), new if3());
        }
        return f;
    }

    @Override // defpackage.yh3
    public void a(float f2) {
        this.a = f2;
        Iterator it = a().a().iterator();
        while (it.hasNext()) {
            ((yc3) it.next()).p().b(f2);
        }
    }

    public void b(Context context) {
        this.d = this.b.a(new Handler(), context, this.c.a(), this);
    }

    public float c() {
        return this.a;
    }

    public void e() {
        kf3.k().b(this);
        kf3.k().i();
        jx2.p().q();
        this.d.d();
    }

    public void f() {
        jx2.p().s();
        kf3.k().j();
        this.d.e();
    }

    public final zh3 a() {
        if (this.e == null) {
            this.e = zh3.e();
        }
        return this.e;
    }

    @Override // vj3.a
    public void a(boolean z) {
        jx2 jx2VarP = jx2.p();
        if (z) {
            jx2VarP.q();
        } else {
            jx2VarP.o();
        }
    }
}
