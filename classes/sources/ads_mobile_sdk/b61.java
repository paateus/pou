package ads_mobile_sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b61 implements z54 {
    public final ex0 a;
    public final zd3 b;
    public final SensorManager c;

    public b61(Context context, ex0 ex0Var, zd3 zd3Var) {
        context.getClass();
        ex0Var.getClass();
        zd3Var.getClass();
        this.a = ex0Var;
        this.b = zd3Var;
        Object systemService = context.getSystemService("sensor");
        this.c = systemService instanceof SensorManager ? (SensorManager) systemService : null;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.HAND_HELD;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ce, code lost:
    
        if (r9 == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        a61 a61Var;
        if (r10Var instanceof a61) {
            a61Var = (a61) r10Var;
            int i = a61Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                a61Var.d = i - Integer.MIN_VALUE;
            } else {
                a61Var = new a61(this, r10Var);
            }
        }
        Object objB = a61Var.b;
        Object objF = xz0.f();
        int i2 = a61Var.d;
        if (i2 == 0) {
            n32.b(objB);
            ex0 ex0Var = this.a;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:hand_signal:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                zd3 zd3Var = this.b;
                a61Var.a = this;
                a61Var.d = 1;
                zd3Var.getClass();
                objB = zd3.b(zd3Var, a61Var);
                if (objB != objF) {
                }
                return objF;
            }
            return new q01(new x51(w51.b));
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objB);
                return new q01(new x51((w51) objB));
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = a61Var.a;
        n32.b(objB);
        if (!((Boolean) objB).booleanValue()) {
            SensorManager sensorManager = this.c;
            Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(11) : null;
            if (defaultSensor == null) {
                return new q01(new x51(w51.b));
            }
            a61Var.a = null;
            a61Var.d = 2;
            zp zpVar = new zp(wz0.c(a61Var), 1);
            zpVar.G();
            z51 z51Var = new z51(this, zpVar);
            zpVar.i(new y51(this, z51Var));
            SensorManager sensorManager2 = this.c;
            if ((sensorManager2 == null || !sensorManager2.registerListener(z51Var, defaultSensor, 0)) && zpVar.isActive()) {
                a aVar = l32.b;
                zpVar.resumeWith(l32.b(w51.b));
            }
            objB = zpVar.A();
            if (objB == xz0.f()) {
                t40.c(a61Var);
            }
        }
        return new q01(new x51(w51.b));
    }
}
