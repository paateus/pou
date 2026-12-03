package ads_mobile_sdk;

import android.app.Activity;
import android.content.ComponentName;
import android.net.Uri;
import defpackage.c40;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ug2 extends defpackage.f40 {
    public final /* synthetic */ ah2 a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Map e;

    public ug2(ah2 ah2Var, Activity activity, Uri uri, String str, Map map) {
        this.a = ah2Var;
        this.b = activity;
        this.c = uri;
        this.d = str;
        this.e = map;
    }

    @Override // defpackage.f40
    public final void onCustomTabsServiceConnected(ComponentName componentName, c40 c40Var) {
        componentName.getClass();
        c40Var.getClass();
        defpackage.g40 g40VarE = null;
        try {
            c40Var.g(0L);
            g40VarE = c40Var.e(null);
        } catch (Exception e) {
            ah2 ah2Var = this.a;
            o20 o20Var = ah2Var.t;
            tg2 tg2Var = new tg2(ah2Var, e, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(tg2Var, null), 2, (Object) null);
        }
        try {
            this.a.a(g40VarE, this.b, this.c, this.d, this.e);
        } finally {
            this.b.unbindService(this);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        componentName.getClass();
    }
}
