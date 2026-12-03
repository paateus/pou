package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class pq extends jl2 {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ int b;
        public final /* synthetic */ Bitmap c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ pq e;

        public a(pq pqVar, boolean z, int i, Bitmap bitmap, boolean z2) {
            this.a = z;
            this.b = i;
            this.c = bitmap;
            this.d = z2;
            this.e = pqVar;
        }

        public void a(Canvas canvas) {
            if (this.a) {
                new ez2(n23.t("cars/" + this.b + "/underlayer.png")).f(canvas);
            }
            new ez2(this.c).f(canvas);
            if (this.d) {
                new ez2(n23.t("cars/" + this.b + "/overlayer.png")).f(canvas);
            }
        }
    }

    public pq(int i) {
        super(null, i);
    }

    public abstract int A();

    public String B() {
        return "";
    }

    public abstract float C();

    public abstract float D();

    public abstract float E();

    public abstract float F();

    public abstract float G(h2 h2Var);

    public abstract float H(h2 h2Var);

    public abstract int I(int i);

    public abstract float J(h2 h2Var);

    public abstract int K(int i);

    @Override // defpackage.jl2
    public int j() {
        return 33;
    }

    public abstract float n();

    public abstract float o();

    public Bitmap p(int i) {
        int iF = f();
        String str = iF + "_" + i;
        Bitmap bitmapW1 = App.W1("cars", str);
        if (bitmapW1 != null) {
            return bitmapW1;
        }
        Bitmap bitmapT = n23.t("cars/" + iF + "/chassis.png");
        if (i != 6) {
            bitmapT = mw.a(bitmapT, i);
        }
        Bitmap bitmapJ = bitmapT;
        if (bitmapJ != null) {
            boolean z = iF == 4;
            boolean z2 = iF == 1 || iF == 3;
            if (z || z2) {
                bitmapJ = n23.j(bitmapJ.getWidth(), bitmapJ.getHeight(), new a(this, z, iF, bitmapJ, z2));
            }
        }
        if (bitmapJ != null) {
            App.C3(bitmapJ, "cars", str);
        }
        return bitmapJ;
    }

    public abstract ArrayList q(float f);

    public abstract float r();

    public abstract int s();

    public abstract int t();

    public int u() {
        return 101;
    }

    public abstract int v(int i);

    public abstract float w();

    public abstract float x();

    public abstract int y();

    public abstract int z();
}
