package ads_mobile_sdk;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import defpackage.t44;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dd2 extends lt2 implements bn0 {
    public final /* synthetic */ kd2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd2(kd2 kd2Var, r10 r10Var) {
        super(2, r10Var);
        this.a = kd2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new dd2(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new dd2(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        Context context = this.a.c;
        me2 me2Var = defpackage.bu3.a;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            kn.a("Application Context cannot be null");
            return null;
        }
        if (!me2Var.a) {
            me2Var.a = true;
            cf2 cf2VarA = cf2.a();
            cf2VarA.c.getClass();
            defpackage.uv3 uv3Var = new defpackage.uv3();
            t44 t44Var = cf2VarA.b;
            Handler handler = new Handler();
            t44Var.getClass();
            cf2VarA.d = new pn0(handler, applicationContext, uv3Var, cf2VarA);
            l9.d.a(applicationContext);
            Context applicationContext2 = applicationContext.getApplicationContext();
            sd2.a = applicationContext2;
            if (applicationContext2 == null) {
                sd2.a = applicationContext;
            }
            sd2.b = 0;
            pe2.a(applicationContext);
            applicationContext.registerReceiver(new yf2(), new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"));
            wh1.b.a = applicationContext.getApplicationContext();
            o oVar = o.f;
            if (!oVar.c) {
                oVar.d.a(applicationContext);
                sn snVar = oVar.d;
                snVar.c = oVar;
                snVar.a = true;
                boolean zA = snVar.a();
                snVar.b = zA;
                snVar.a(zA);
                oVar.e = oVar.d.b;
                oVar.c = true;
            }
            ra3.d.a = new WeakReference(applicationContext);
            IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
            intentFilter.addAction("android.intent.action.SCREEN_ON");
            applicationContext.registerReceiver(new qa3(), intentFilter);
            Executors.newSingleThreadExecutor().execute(new le2(applicationContext));
        }
        return j03.a;
    }
}
