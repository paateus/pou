package ads_mobile_sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.SystemClock;
import defpackage.d94;
import defpackage.me4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ed3 extends me4 {
    public final Context a;
    public final ex0 b;
    public final d94 c;
    public final o20 d;
    public SensorManager e;
    public Sensor f;
    public long g;
    public int h;
    public defpackage.yi3 i;
    public boolean j;

    public ed3(Context context, ex0 ex0Var, d94 d94Var, o20 o20Var) {
        context.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        o20Var.getClass();
        this.a = context;
        this.b = ex0Var;
        this.c = d94Var;
        this.d = o20Var;
        a aVar = s80.b;
        this.g = u80.s(0, defpackage.w80.d);
    }

    @Override // defpackage.me4
    public final void a(SensorEvent sensorEvent) {
        sensorEvent.getClass();
        ex0 ex0Var = this.b;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:inspector:shake_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            float fA = defpackage.eg3.a(sensorEvent);
            ex0 ex0Var2 = this.b;
            ex0Var2.getClass();
            if (fA < ((Number) ex0Var2.a("gads:inspector:shake_strength", Float.valueOf(2.0f), yr.e)).floatValue()) {
                return;
            }
            a aVar = s80.b;
            this.c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            defpackage.w80 w80Var = defpackage.w80.d;
            long jT = u80.t(jElapsedRealtime, w80Var);
            long j = this.g;
            ex0 ex0Var3 = this.b;
            ex0Var3.getClass();
            s80 s80VarK = s80.k(u80.s(500, w80Var));
            sr srVar = yr.j;
            if (s80.o(jT, s80.O(j, ((s80) ex0Var3.a("gads:inspector:shake_interval", s80VarK, srVar)).W())) < 0) {
                return;
            }
            long j2 = this.g;
            ex0 ex0Var4 = this.b;
            ex0Var4.getClass();
            if (s80.o(jT, s80.O(j2, ((s80) ex0Var4.a("gads:inspector:shake_reset_time_ms", s80.k(u80.s(3000, w80Var)), srVar)).W())) > 0) {
                this.h = 0;
            }
            f01.b("Shake detected.", null);
            this.g = jT;
            this.h++;
            o20 o20Var = this.d;
            dd3 dd3Var = new dd3(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(dd3Var, null), 2, (Object) null);
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                ex0 ex0Var = this.b;
                ex0Var.getClass();
                if (((Boolean) ex0Var.a("gads:inspector:shake_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                    SensorManager sensorManager = (SensorManager) this.a.getSystemService(SensorManager.class);
                    Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(1) : null;
                    if (!this.j && sensorManager != null && defaultSensor != null) {
                        this.e = sensorManager;
                        this.f = defaultSensor;
                        ex0 ex0Var2 = this.b;
                        ex0Var2.getClass();
                        a aVar = s80.b;
                        defpackage.w80 w80Var = defpackage.w80.d;
                        s80 s80VarK = s80.k(u80.s(500, w80Var));
                        sr srVar = yr.j;
                        sensorManager.registerListener(this, defaultSensor, 3, ((int) s80.x(((s80) ex0Var2.a("gads:inspector:shake_interval", s80VarK, srVar)).W())) / 10);
                        this.c.getClass();
                        long jT = u80.t(SystemClock.elapsedRealtime(), w80Var);
                        ex0 ex0Var3 = this.b;
                        ex0Var3.getClass();
                        this.g = s80.N(jT, ((s80) ex0Var3.a("gads:inspector:shake_interval", s80.k(u80.s(500, w80Var)), srVar)).W());
                        this.j = true;
                        f01.b("Listening for shake gestures.", null);
                    }
                    j03 j03Var = j03.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.me4
    public final void a(Sensor sensor) {
        sensor.getClass();
    }

    public final void a() {
        synchronized (this) {
            try {
                if (this.j) {
                    SensorManager sensorManager = this.e;
                    if (sensorManager == null) {
                        vz0.l("sensorManager");
                        sensorManager = null;
                    }
                    Sensor sensor = this.f;
                    if (sensor == null) {
                        vz0.l("accelerometer");
                        sensor = null;
                    }
                    sensorManager.unregisterListener(this, sensor);
                    f01.b("Stopped listening for shake gestures.", null);
                    this.j = false;
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
