package defpackage;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class be1 extends ol2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: be1$a$a, reason: collision with other inner class name */
        public class C0000a implements ir2 {
            public C0000a() {
            }

            @Override // defpackage.ir2
            public void a(String str) {
                be1.this.b.o3(str);
            }
        }

        public a() {
        }

        @Override // defpackage.ym
        public void a(boolean z) {
            if (z) {
                int iU = ut1.u() * 2;
                int iV = ut1.v() * 2;
                Bitmap bitmapK = n23.k(be1.this.c, iU, iV, 1.0f, iU / 2.0f, iV * 0.7f);
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapK.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                be1.this.b.h.j0(byteArrayOutputStream.toByteArray(), new C0000a());
            }
        }
    }

    public be1(fn1 fn1Var) {
        super(fn1Var, "merchandise");
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        App app = this.b;
        app.V3(app.getString(xz1.e3), this.b.getString(xz1.M4), new a());
    }
}
