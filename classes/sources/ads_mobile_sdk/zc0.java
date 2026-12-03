package ads_mobile_sdk;

import android.content.ComponentName;
import android.content.Context;
import defpackage.c40;
import defpackage.z94;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zc0 extends defpackage.f40 {
    public final Context a;
    public final o20 b;
    public final g83 c;
    public final z94 d;
    public defpackage.g40 e;
    public c40 f;
    public final AtomicBoolean g;

    public zc0(Context context, o20 o20Var, g83 g83Var, z94 z94Var) {
        context.getClass();
        o20Var.getClass();
        g83Var.getClass();
        z94Var.getClass();
        this.a = context;
        this.b = o20Var;
        this.c = g83Var;
        this.d = z94Var;
        this.g = new AtomicBoolean(false);
    }

    @Override // defpackage.f40
    public final void onCustomTabsServiceConnected(ComponentName componentName, c40 c40Var) {
        componentName.getClass();
        c40Var.getClass();
        this.f = c40Var;
        try {
            c40Var.g(0L);
            this.e = c40Var.e(new xc0(this));
        } catch (Exception e) {
            this.e = null;
            o20 o20Var = this.b;
            yc0 yc0Var = new yc0(this, e, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(yc0Var, null), 2, (Object) null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.e = null;
        this.f = null;
    }
}
