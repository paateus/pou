package defpackage;

import java.io.IOException;
import java.net.Socket;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class k73 extends if1 {
    public final Socket l;

    public k73(mf1 mf1Var, Socket socket) {
        super(mf1Var);
        this.l = socket;
        try {
            this.c = socket.getInputStream();
            this.e = socket.getOutputStream();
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
