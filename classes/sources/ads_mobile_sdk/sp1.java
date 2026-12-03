package ads_mobile_sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sp1 implements z54 {
    public final ex0 a;
    public final zd3 b;
    public final SensorManager c;

    public sp1(Context context, ex0 ex0Var, zd3 zd3Var) {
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
        return y11.IS_DEVICE_HELD;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b9, code lost:
    
        if (r9 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        pp1 pp1Var;
        Sensor defaultSensor;
        if (r10Var instanceof pp1) {
            pp1Var = (pp1) r10Var;
            int i = pp1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pp1Var.d = i - Integer.MIN_VALUE;
            } else {
                pp1Var = new pp1(this, r10Var);
            }
        }
        Object objB = pp1Var.b;
        Object objF = xz0.f();
        int i2 = pp1Var.d;
        if (i2 == 0) {
            n32.b(objB);
            ex0 ex0Var = this.a;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:is_device_held:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                zd3 zd3Var = this.b;
                pp1Var.a = this;
                pp1Var.d = 1;
                zd3Var.getClass();
                objB = zd3.b(zd3Var, pp1Var);
                if (objB != objF) {
                }
                return objF;
            }
            return new q01(new op1(null));
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objB);
                return new q01(new op1((Boolean) objB));
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = pp1Var.a;
        n32.b(objB);
        if (!((Boolean) objB).booleanValue()) {
            SensorManager sensorManager = this.c;
            if (sensorManager == null || (defaultSensor = sensorManager.getDefaultSensor(1)) == null) {
                return new q01(new op1(null));
            }
            pp1Var.a = null;
            pp1Var.d = 2;
            zp zpVar = new zp(wz0.c(pp1Var), 1);
            zpVar.G();
            rp1 rp1Var = new rp1(this, zpVar);
            zpVar.i(new qp1(this, rp1Var));
            SensorManager sensorManager2 = this.c;
            if ((sensorManager2 == null || !sensorManager2.registerListener(rp1Var, defaultSensor, 1)) && zpVar.isActive()) {
                zpVar.resumeWith(l32.b((Object) null));
            }
            objB = zpVar.A();
            if (objB == xz0.f()) {
                t40.c(pp1Var);
            }
        }
        return new q01(new op1(null));
    }
}
