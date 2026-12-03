package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.vg4;
import java.io.IOException;
import java.util.LinkedList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class b43 {
    public final defpackage.kj3 a;
    public final defpackage.dm3 b;
    public final ex0 c;
    public final vg4 d;
    public g30 e;
    public o20 f;
    public uv g;
    public Object h;
    public final zr i;
    public final LinkedList j;

    public b43(defpackage.vl3 vl3Var, defpackage.dm3 dm3Var, ex0 ex0Var, vg4 vg4Var) {
        vl3Var.getClass();
        dm3Var.getClass();
        ex0Var.getClass();
        vg4Var.getClass();
        this.a = vl3Var;
        this.b = dm3Var;
        this.c = ex0Var;
        this.d = vg4Var;
        this.i = js.b(0, (qn) null, (nm0) null, 7, (Object) null);
        this.j = new LinkedList();
    }

    public abstract Object a(r10 r10Var);

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(byte[] bArr, r10 r10Var) {
        x33 x33Var;
        if (r10Var instanceof x33) {
            x33Var = (x33) r10Var;
            int i = x33Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                x33Var.c = i - Integer.MIN_VALUE;
            } else {
                x33Var = new x33(this, r10Var);
            }
        }
        x33 x33Var2 = x33Var;
        Object obj = x33Var2.a;
        Object objF = xz0.f();
        int i2 = x33Var2.c;
        try {
            if (i2 == 0) {
                n32.b(obj);
                f81 f81VarA = new e81().b(this.c.w0()).b("application/x-protobuf", bArr).a();
                defpackage.dm3 dm3Var = this.b;
                x33Var2.c = 1;
                if (defpackage.dm3.b(dm3Var, f81VarA, null, false, x33Var2, 30) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
        } catch (IOException e) {
            Splitter splitter = f01.a;
            f01.b("Failed to ping RCS payload: " + e, null);
        }
        return j03.a;
    }

    public abstract boolean a();

    public abstract long b();

    public final void a(o20 o20Var, vz0 vz0Var, uv uvVar) {
        o20 o20Var2;
        o20Var.getClass();
        vz0Var.getClass();
        uvVar.getClass();
        o20Var.getClass();
        this.f = o20Var;
        vz0Var.getClass();
        this.h = vz0Var;
        Object obj = this.a.get();
        obj.getClass();
        g30 g30Var = (g30) obj;
        g30Var.getClass();
        this.e = g30Var;
        uvVar.getClass();
        this.g = uvVar;
        o20 o20Var3 = this.f;
        if (o20Var3 != null) {
            o20Var2 = o20Var3;
        } else {
            vz0.l("backgroundScope");
            o20Var2 = null;
        }
        a43 a43Var = new a43(this, null);
        sb0 sb0Var = sb0.a;
        o20Var2.getClass();
        sb0Var.getClass();
        zn.d(o20Var2, sb0Var, (s20) null, new ws3(a43Var, null), 2, (Object) null);
    }

    public final void a(Object obj) {
        obj.getClass();
        synchronized (this) {
            this.j.add(obj);
        }
        if (a()) {
            this.i.u(j03.a);
        }
    }
}
