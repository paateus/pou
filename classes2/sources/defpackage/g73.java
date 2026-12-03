package defpackage;

import android.net.wifi.WifiManager;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class g73 {
    public App a;
    public boolean b;
    public boolean c;
    public Thread d;
    public DatagramSocket e;
    public DatagramSocket f;
    public boolean g;
    public ServerSocket h;
    public Socket i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public final /* synthetic */ i73 a;
        public final /* synthetic */ g73 b;

        public a(g73 g73Var, i73 i73Var) {
            this.a = i73Var;
            this.b = g73Var;
        }

        @Override // java.lang.Runnable
        public void run() throws JSONException, IOException {
            JSONObject jSONObjectA;
            try {
                this.b.e = new DatagramSocket(27110);
                byte[] bArr = new byte[1024];
                while (this.b.b) {
                    try {
                        DatagramPacket datagramPacket = new DatagramPacket(bArr, 1024);
                        this.b.e.receive(datagramPacket);
                        try {
                            JSONObject jSONObject = new JSONObject(new String(datagramPacket.getData(), 0, datagramPacket.getLength()));
                            int iOptInt = jSONObject.optInt("rN");
                            if (jSONObject.optString("mC").equals(n23.x("p0v" + iOptInt + "s")) && (jSONObjectA = this.a.a(jSONObject)) != null) {
                                jSONObjectA.put("mC", n23.x("p0v" + iOptInt + InneractiveMediationDefs.GENDER_MALE));
                                byte[] bytes = jSONObjectA.toString().getBytes();
                                this.b.e.send(new DatagramPacket(bytes, bytes.length, datagramPacket.getAddress(), 17110));
                            }
                        } catch (Exception unused) {
                            boolean unused2 = this.b.b;
                        }
                    } catch (Exception unused3) {
                        if (this.b.b) {
                            this.b.b = false;
                        }
                    }
                }
                this.b.e.close();
            } catch (SocketException unused4) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements Runnable {
        public final /* synthetic */ int a;
        public final /* synthetic */ h73 b;
        public final /* synthetic */ byte[] c;
        public final /* synthetic */ g73 d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() throws IOException {
                byte[] bArr = new byte[1024];
                while (b.this.d.c) {
                    try {
                        DatagramPacket datagramPacket = new DatagramPacket(bArr, 1024);
                        b.this.d.f.receive(datagramPacket);
                        try {
                            JSONObject jSONObject = new JSONObject(new String(datagramPacket.getData(), 0, datagramPacket.getLength()));
                            if (jSONObject.optString("mC").equals(n23.x("p0v" + b.this.a + InneractiveMediationDefs.GENDER_MALE))) {
                                b.this.b.a(datagramPacket.getAddress(), jSONObject.optString("n"));
                            }
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        boolean unused3 = b.this.d.c;
                        return;
                    }
                }
            }
        }

        public b(g73 g73Var, int i, h73 h73Var, byte[] bArr) {
            this.a = i;
            this.b = h73Var;
            this.c = bArr;
            this.d = g73Var;
        }

        @Override // java.lang.Runnable
        public void run() throws InterruptedException, IOException {
            try {
                this.d.f = new DatagramSocket(17110, n23.s(this.d.a));
                this.d.f.setBroadcast(true);
                new Thread(new a()).start();
                try {
                    DatagramSocket datagramSocket = this.d.f;
                    byte[] bArr = this.c;
                    datagramSocket.send(new DatagramPacket(bArr, bArr.length, n23.r(this.d.a), 27110));
                } catch (Exception unused) {
                    if (this.d.c) {
                        this.d.c = false;
                    }
                }
                if (this.d.c) {
                    try {
                        Thread.sleep(1000L);
                    } catch (Exception unused2) {
                    }
                }
                this.d.y();
            } catch (SocketException unused3) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements Runnable {
        public final /* synthetic */ bf1 a;
        public final /* synthetic */ nf1 b;
        public final /* synthetic */ g73 c;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a implements nf1 {
            public a() {
            }

            @Override // defpackage.nf1
            public void a(mf1 mf1Var) {
                c.this.b.a(mf1Var);
            }
        }

        public c(g73 g73Var, bf1 bf1Var, nf1 nf1Var) {
            this.a = bf1Var;
            this.b = nf1Var;
            this.c = g73Var;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            try {
                this.c.h = new ServerSocket(37110);
                while (this.c.g) {
                    try {
                        Socket socketAccept = this.c.h.accept();
                        mf1 mf1VarA = this.a.a(af1.a(), "", null, false);
                        k73 k73Var = new k73(mf1VarA, socketAccept);
                        mf1VarA.a = k73Var;
                        k73Var.start();
                        new jf1(mf1VarA, new a()).start();
                    } catch (IOException unused) {
                        boolean unused2 = this.c.g;
                    }
                }
                this.c.h.close();
            } catch (Exception unused3) {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements Runnable {
        public final /* synthetic */ InetAddress a;
        public final /* synthetic */ bf1 b;
        public final /* synthetic */ nf1 c;
        public final /* synthetic */ m32 d;
        public final /* synthetic */ g73 e;

        public d(g73 g73Var, InetAddress inetAddress, bf1 bf1Var, nf1 nf1Var, m32 m32Var) {
            this.a = inetAddress;
            this.b = bf1Var;
            this.c = nf1Var;
            this.d = m32Var;
            this.e = g73Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.e.i = new Socket(this.a, 37110);
                mf1 mf1VarA = this.b.a(0, "", null, false);
                k73 k73Var = new k73(mf1VarA, this.e.i);
                mf1VarA.a = k73Var;
                k73Var.start();
                af1.c(mf1VarA, this.c, this.d);
            } catch (Exception unused) {
                this.d.q0();
            }
        }
    }

    public g73(App app) {
        this.a = app;
    }

    public void o(InetAddress inetAddress, bf1 bf1Var, nf1 nf1Var, m32 m32Var) throws IOException {
        x();
        v();
        new Thread(new d(this, inetAddress, bf1Var, nf1Var, m32Var)).start();
    }

    public final String p() {
        return "Wifi";
    }

    public boolean q() throws SecurityException {
        WifiManager wifiManager = (WifiManager) this.a.getApplicationContext().getSystemService("wifi");
        Method[] declaredMethods = wifiManager.getClass().getDeclaredMethods();
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Method method = declaredMethods[i];
            if (method.getName().equals("isWifiApEnabled")) {
                try {
                    return ((Boolean) method.invoke(wifiManager, null)).booleanValue();
                } catch (Exception unused) {
                    return false;
                }
            }
            i++;
        }
    }

    public void r(i73 i73Var) {
        w();
        y();
        this.b = true;
        new Thread(new a(this, i73Var)).start();
    }

    public void s(bf1 bf1Var, nf1 nf1Var) throws IOException {
        x();
        v();
        this.g = true;
        new Thread(new c(this, bf1Var, nf1Var)).start();
    }

    public void t(JSONObject jSONObject, h73 h73Var) throws JSONException {
        w();
        y();
        int iRandom = (int) (Math.random() * 2.147483647E9d);
        try {
            jSONObject.put("rN", iRandom);
            jSONObject.put("mC", n23.x("p0v" + iRandom + "s"));
        } catch (Exception unused) {
        }
        byte[] bytes = jSONObject.toString().getBytes();
        this.c = true;
        Thread thread = new Thread(new b(this, iRandom, h73Var, bytes));
        this.d = thread;
        thread.start();
    }

    public void u() {
        w();
        y();
        x();
        v();
    }

    public void v() throws IOException {
        try {
            this.i.close();
        } catch (Exception unused) {
        }
    }

    public void w() {
        this.b = false;
        DatagramSocket datagramSocket = this.e;
        if (datagramSocket != null) {
            datagramSocket.close();
        }
    }

    public void x() throws IOException {
        this.g = false;
        try {
            this.h.close();
        } catch (Exception unused) {
        }
    }

    public void y() {
        if (this.c) {
            this.c = false;
            try {
                this.f.close();
            } catch (Exception unused) {
            }
            try {
                this.d.interrupt();
            } catch (Exception unused2) {
            }
        }
    }
}
