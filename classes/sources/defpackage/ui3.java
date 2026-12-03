package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.digitalturbine.ignite.authenticator.receiver.a;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ui3 implements wf3 {
    public a a = new a(this);
    public Context b;
    public id3 c;
    public fq3 d;

    public ui3(Context context, id3 id3Var, fq3 fq3Var) {
        this.b = context.getApplicationContext();
        this.c = id3Var;
        this.d = fq3Var;
    }

    public final void a() {
        a aVar;
        sd3.a("%s : start", "OneDTPropertyWatchdog");
        Context context = this.b;
        if (context == null || (aVar = this.a) == null || aVar.b) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter("com.dt.ignite.service.action.PROPERTY_CHANGED");
        if (Build.VERSION.SDK_INT >= 33) {
            context.registerReceiver(aVar, intentFilter, 4);
        } else {
            context.registerReceiver(aVar, intentFilter);
        }
        this.a.b = true;
    }
}
