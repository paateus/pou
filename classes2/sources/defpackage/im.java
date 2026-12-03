package defpackage;

import java.io.IOException;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class im extends q71 {
    public String p;
    public df1 q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: im$a$a, reason: collision with other inner class name */
        public class C0030a implements nf1 {

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: im$a$a$a, reason: collision with other inner class name */
            public class C0031a implements cf1 {
                public final /* synthetic */ mf1 a;
                public final /* synthetic */ C0030a b;

                public C0031a(C0030a c0030a, mf1 mf1Var) {
                    this.a = mf1Var;
                    this.b = c0030a;
                }

                @Override // defpackage.cf1
                public void a(String str, ArrayList arrayList) {
                    ((l60) im.this).b.l4(false);
                    im.this.q.e = str;
                    arrayList.add((ff1) im.this.q.a(af1.a, af1.b(), im.this.q.c(), true));
                    ((l60) im.this).d.I(new ef1(((l60) im.this).b, ((l60) im.this).c, ((l60) im.this).d, ((l60) im.this).a, im.this.q, (ff1) this.a, arrayList));
                }
            }

            /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
            /* renamed from: im$a$a$b */
            public class b implements ir2 {
                public final /* synthetic */ mf1 a;
                public final /* synthetic */ C0030a b;

                public b(C0030a c0030a, mf1 mf1Var) {
                    this.a = mf1Var;
                    this.b = c0030a;
                }

                public void a(String str) {
                    ((l60) im.this).b.l4(false);
                    ((l60) im.this).b.P3(null, str);
                    this.a.a.e();
                }
            }

            public C0030a() {
            }

            @Override // defpackage.nf1
            public void a(mf1 mf1Var) {
                ef1.o0(mf1Var, im.this.q, new C0031a(this, mf1Var), new b(this, mf1Var));
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class b implements m32 {
            public b() {
            }

            public void q0() {
                ((l60) im.this).b.l4(false);
                String string = ((l60) im.this).b.getString(xz1.L);
                if (((l60) im.this).b.G.y(im.this.p)) {
                    string = string + " " + ((l60) im.this).b.getString(xz1.n6);
                }
                ((l60) im.this).b.P3(null, string);
            }
        }

        public a() {
        }

        public void q0() throws IOException {
            ((l60) im.this).b.l4(true);
            fm fmVar = ((l60) im.this).b.G;
            im imVar = im.this;
            fmVar.q(imVar.p, imVar.q, new C0030a(), new b());
        }
    }

    public im(fn1 fn1Var, df1 df1Var, String str, String str2) {
        super(fn1Var, 440, 100, str2, n23.t("icons/multiplayer/bluetooth.png"), true);
        this.p = str;
        this.q = df1Var;
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        ((l60) this).b.G.r(new a());
    }
}
