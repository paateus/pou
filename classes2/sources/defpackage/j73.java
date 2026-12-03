package defpackage;

import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class j73 extends q71 {
    public df1 p;
    public InetAddress q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements nf1 {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: j73$a$a, reason: collision with other inner class name */
        public class C0032a implements cf1 {
            public final /* synthetic */ mf1 a;
            public final /* synthetic */ a b;

            public C0032a(a aVar, mf1 mf1Var) {
                this.a = mf1Var;
                this.b = aVar;
            }

            @Override // defpackage.cf1
            public void a(String str, ArrayList arrayList) {
                ((l60) j73.this).b.l4(false);
                j73.this.p.e = str;
                arrayList.add((ff1) j73.this.p.a(af1.a, af1.b(), j73.this.p.c(), true));
                ((l60) j73.this).d.I(new ef1(((l60) j73.this).b, ((l60) j73.this).c, ((l60) j73.this).d, ((l60) j73.this).a, j73.this.p, (ff1) this.a, arrayList));
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class b implements ir2 {
            public final /* synthetic */ mf1 a;
            public final /* synthetic */ a b;

            public b(a aVar, mf1 mf1Var) {
                this.a = mf1Var;
                this.b = aVar;
            }

            public void a(String str) {
                ((l60) j73.this).b.l4(false);
                ((l60) j73.this).b.P3(null, str);
                this.a.a.e();
            }
        }

        public a() {
        }

        @Override // defpackage.nf1
        public void a(mf1 mf1Var) {
            ef1.o0(mf1Var, j73.this.p, new C0032a(this, mf1Var), new b(this, mf1Var));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public b() {
        }

        public void q0() {
            ((l60) j73.this).b.l4(false);
            ((l60) j73.this).b.P3(null, ((l60) j73.this).b.getString(xz1.M));
        }
    }

    public j73(fn1 fn1Var, df1 df1Var, InetAddress inetAddress, String str) {
        super(fn1Var, 440, 100, str, n23.t("icons/multiplayer/wifi.png"), true);
        this.p = df1Var;
        this.q = inetAddress;
    }

    public void c(float f, float f2) throws IOException {
        ((l60) this).b.m.d(ap2.B);
        ((l60) this).b.l4(true);
        ((l60) this).b.F.o(this.q, this.p, new a(), new b());
    }
}
