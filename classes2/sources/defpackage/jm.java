package defpackage;

import android.bluetooth.BluetoothSocket;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class jm extends if1 {
    public final BluetoothSocket l;

    public jm(mf1 mf1Var, BluetoothSocket bluetoothSocket) {
        super(mf1Var);
        this.l = bluetoothSocket;
        try {
            this.c = bluetoothSocket.getInputStream();
            this.e = bluetoothSocket.getOutputStream();
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.if1
    public void e() throws IOException {
        super.e();
        try {
            this.l.close();
        } catch (IOException unused) {
        }
    }
}
