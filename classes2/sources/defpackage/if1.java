package defpackage;

import android.util.SparseArray;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.LinkedBlockingQueue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class if1 extends Thread {
    public String a;
    public mf1 b;
    public InputStream c;
    public OutputStream e;
    public Thread g;
    public boolean h;
    public boolean i;
    public boolean j;
    public nf1 k;
    public SparseArray d = new SparseArray();
    public LinkedBlockingQueue f = new LinkedBlockingQueue();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            while (if1.this.h) {
                try {
                    if1.this.e.write(((String) if1.this.f.take()).getBytes());
                    if1.this.e.flush();
                    if1 if1Var = if1.this;
                    if (if1Var.j && if1Var.f.isEmpty()) {
                        if1.this.e();
                    }
                } catch (Exception unused) {
                    if (if1.this.h) {
                        if1.this.h();
                        return;
                    }
                    return;
                }
            }
        }
    }

    public if1(mf1 mf1Var) {
        this.a = "MP IO " + mf1Var.c;
        this.b = mf1Var;
    }

    public void d() {
        this.d.clear();
    }

    public void e() {
        this.i = true;
        g();
    }

    public void f() {
        this.j = true;
    }

    public final void g() {
        if (this.h) {
            this.h = false;
            this.g.interrupt();
        }
    }

    public final void h() {
        if (!this.i) {
            this.i = true;
            nf1 nf1Var = this.k;
            if (nf1Var != null) {
                nf1Var.a(this.b);
                this.k = null;
            }
        }
        g();
    }

    public void i(int i, String str) {
        try {
            if (this.h) {
                this.f.add(i + "|" + str + "#");
            }
        } catch (Exception unused) {
            h();
        }
    }

    public void j(int i, kf1 kf1Var) {
        this.d.put(i, kf1Var);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws IOException {
        this.h = true;
        Thread thread = new Thread(new a());
        this.g = thread;
        thread.start();
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                int i = this.c.read();
                if (i == -1) {
                    return;
                }
                if (i != 35) {
                    sb.append((char) i);
                } else {
                    new lf1(this, sb.toString()).start();
                    sb.setLength(0);
                }
            } catch (Exception unused) {
                h();
                return;
            }
        }
    }
}
