package ads_mobile_sdk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorManager;
import android.os.SystemClock;
import defpackage.d94;
import defpackage.me4;
import defpackage.op3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ix0 extends me4 {
    public final Context a;
    public final ex0 b;
    public final d94 c;
    public final o20 d;
    public SensorManager e;
    public Sensor f;
    public float g;
    public float h;
    public long i;
    public int j;
    public boolean k;
    public boolean l;
    public op3 m;
    public boolean n;

    public ix0(Context context, ex0 ex0Var, d94 d94Var, o20 o20Var) {
        context.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        o20Var.getClass();
        this.a = context;
        this.b = ex0Var;
        this.c = d94Var;
        this.d = o20Var;
        a aVar = s80.b;
        d94Var.getClass();
        this.i = u80.t(d94.b(), defpackage.w80.d);
    }

    @Override // defpackage.me4
    public final void a(SensorEvent sensorEvent) {
        Float fValueOf = Float.valueOf(45.0f);
        sensorEvent.getClass();
        ex0 ex0Var = this.b;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:inspector:flick_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            a aVar = s80.b;
            this.c.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            defpackage.w80 w80Var = defpackage.w80.d;
            long jT = u80.t(jElapsedRealtime, w80Var);
            long j = this.i;
            ex0 ex0Var2 = this.b;
            ex0Var2.getClass();
            if (s80.o(jT, s80.O(j, ((s80) ex0Var2.a("gads:inspector:flick_reset_time_ms", s80.k(u80.s(3000, w80Var)), yr.j)).W())) > 0) {
                this.j = 0;
                this.i = jT;
                this.k = false;
                this.l = false;
                this.g = this.h;
            }
            float f = this.h + (sensorEvent.values[1] * 4.0f);
            this.h = f;
            float f2 = this.g;
            ex0 ex0Var3 = this.b;
            ex0Var3.getClass();
            mr mrVar = yr.e;
            float fFloatValue = ((Number) ex0Var3.a("gads:inspector:flick_rotation_threshold", fValueOf, mrVar)).floatValue() + f2;
            float f3 = this.h;
            if (f > fFloatValue) {
                this.g = f3;
                this.l = true;
            } else {
                float f4 = this.g;
                ex0 ex0Var4 = this.b;
                ex0Var4.getClass();
                if (f3 < f4 - ((Number) ex0Var4.a("gads:inspector:flick_rotation_threshold", fValueOf, mrVar)).floatValue()) {
                    this.g = this.h;
                    this.k = true;
                }
            }
            if (Float.isInfinite(this.h)) {
                this.h = 0.0f;
                this.g = 0.0f;
            }
            if (this.k && this.l) {
                f01.b("Flick detected.", null);
                this.i = jT;
                this.j++;
                this.k = false;
                this.l = false;
                o20 o20Var = this.d;
                hx0 hx0Var = new hx0(this, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(hx0Var, null), 2, (Object) null);
            }
        }
    }

    public final void b() {
        synchronized (this) {
            try {
                ex0 ex0Var = this.b;
                ex0Var.getClass();
                if (((Boolean) ex0Var.a("gads:inspector:flick_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                    SensorManager sensorManager = (SensorManager) this.a.getSystemService(SensorManager.class);
                    Sensor defaultSensor = sensorManager != null ? sensorManager.getDefaultSensor(4) : null;
                    if (!this.n && sensorManager != null && defaultSensor != null) {
                        this.e = sensorManager;
                        this.f = defaultSensor;
                        ex0 ex0Var2 = this.b;
                        ex0Var2.getClass();
                        a aVar = s80.b;
                        sensorManager.registerListener(this, defaultSensor, 3, ((int) s80.x(((s80) ex0Var2.a("gads:inspector:flick_reset_time_ms", s80.k(u80.s(3000, defpackage.w80.d)), yr.j)).W())) / 100);
                        this.n = true;
                        f01.b("Listening for flick gestures.", null);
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
                if (this.n) {
                    SensorManager sensorManager = this.e;
                    if (sensorManager == null) {
                        vz0.l("sensorManager");
                        sensorManager = null;
                    }
                    Sensor sensor = this.f;
                    if (sensor == null) {
                        vz0.l("gyroscope");
                        sensor = null;
                    }
                    sensorManager.unregisterListener(this, sensor);
                    this.n = false;
                    f01.b("Stopped listening for flick gestures.", null);
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
