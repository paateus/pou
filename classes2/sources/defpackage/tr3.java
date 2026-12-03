package defpackage;

import android.content.Context;
import android.os.Handler;
import com.unity3d.services.UnityAdsConstants;
import defpackage.gk3;
import java.util.Iterator;

/* loaded from: /content/classes2.dex */
public class tr3 implements gk3.a, ri3 {
    public static tr3 f;
    public float a = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public final fm3 b;
    public final bg3 c;
    public fk3 d;
    public ti3 e;

    public tr3(fm3 fm3Var, bg3 bg3Var) {
        this.b = fm3Var;
        this.c = bg3Var;
    }

    public static tr3 d() {
        if (f == null) {
            f = new tr3(new fm3(), new bg3());
        }
        return f;
    }

    @Override // defpackage.ri3
    public void a(float f2) {
        this.a = f2;
        Iterator it = a().a().iterator();
        while (it.hasNext()) {
            ((nc3) it.next()).n().b(f2);
        }
    }

    public void b(Context context) {
        this.d = this.b.a(new Handler(), context, this.c.a(), this);
    }

    public float c() {
        return this.a;
    }

    public void e() {
        bf3.k().b(this);
        bf3.k().i();
        kx2.p().q();
        this.d.d();
    }

    public void f() {
        kx2.p().s();
        bf3.k().j();
        this.d.e();
    }

    public final ti3 a() {
        if (this.e == null) {
            this.e = ti3.e();
        }
        return this.e;
    }

    @Override // gk3.a
    public void a(boolean z) {
        kx2 kx2VarP = kx2.p();
        if (z) {
            kx2VarP.q();
        } else {
            kx2VarP.o();
        }
    }
}
