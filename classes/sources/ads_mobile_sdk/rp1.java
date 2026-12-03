package ads_mobile_sdk;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rp1 implements SensorEventListener {
    public final ArrayList a = new ArrayList();
    public final int b;
    public final /* synthetic */ sp1 c;
    public final /* synthetic */ xp d;

    public rp1(sp1 sp1Var, zp zpVar) {
        this.c = sp1Var;
        this.d = zpVar;
        this.b = sp1Var.a.b0();
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        if (sensorEvent == null || (sensor = sensorEvent.sensor) == null) {
            return;
        }
        if (sensor.getType() == 1) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            this.a.add(Float.valueOf((float) Math.sqrt((f3 * f3) + (f2 * f2) + (f * f))));
            if (this.a.size() >= this.b) {
                SensorManager sensorManager = this.c.c;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this);
                }
                if (this.d.isActive()) {
                    double dO = bw.O(this.a);
                    ArrayList arrayList = this.a;
                    ArrayList arrayList2 = new ArrayList(uv.w(arrayList, 10));
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        double dFloatValue = ((Number) obj).floatValue() - dO;
                        arrayList2.add(Double.valueOf(dFloatValue * dFloatValue));
                    }
                    double dN = bw.N(arrayList2);
                    ex0 ex0Var = this.c.a;
                    ex0Var.getClass();
                    this.d.resumeWith(l32.b(Boolean.valueOf(dN > ((Number) ex0Var.a("gads:is_device_held:variance_threshold", Double.valueOf(0.01d), yr.c)).doubleValue())));
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }
}
