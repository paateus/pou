package ads_mobile_sdk;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z51 implements SensorEventListener {
    public final float[] a = new float[9];
    public final float[] b = new float[3];
    public final /* synthetic */ b61 c;
    public final /* synthetic */ xp d;

    public z51(b61 b61Var, zp zpVar) {
        this.c = b61Var;
        this.d = zpVar;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        if (sensorEvent == null || (sensor = sensorEvent.sensor) == null || sensor.getType() != 11) {
            return;
        }
        SensorManager sensorManager = this.c.c;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        if (this.d.isActive()) {
            SensorManager.getRotationMatrixFromVector(this.a, sensorEvent.values);
            SensorManager.getOrientation(this.a, this.b);
            float f = this.b[2];
            xp xpVar = this.d;
            a aVar = l32.b;
            b61 b61Var = this.c;
            ex0 ex0Var = b61Var.a;
            ex0Var.getClass();
            Float fValueOf = Float.valueOf(0.1f);
            mr mrVar = yr.e;
            float fFloatValue = ((Number) ex0Var.a("gads:hand_signal:right_roll_threshold", fValueOf, mrVar)).floatValue();
            ex0 ex0Var2 = b61Var.a;
            ex0Var2.getClass();
            xpVar.resumeWith(l32.b(f > fFloatValue ? w51.d : f < ((Number) ex0Var2.a("gads:hand_signal:left_roll_threshold", Float.valueOf(-0.1f), mrVar)).floatValue() ? w51.c : w51.e));
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
