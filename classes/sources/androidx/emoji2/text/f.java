package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import defpackage.ax2;
import defpackage.ee1;
import defpackage.fe1;
import defpackage.ru1;
import defpackage.vy2;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f {
    public final ee1 a;
    public final char[] b;
    public final a c = new a(1024);
    public final Typeface d;

    public f(Typeface typeface, ee1 ee1Var) {
        this.d = typeface;
        this.a = ee1Var;
        this.b = new char[ee1Var.k() * 2];
        a(ee1Var);
    }

    public static f b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            ax2.a("EmojiCompat.MetadataRepo.create");
            return new f(typeface, fe1.b(byteBuffer));
        } finally {
            ax2.b();
        }
    }

    public final void a(ee1 ee1Var) {
        int iK = ee1Var.k();
        for (int i = 0; i < iK; i++) {
            vy2 vy2Var = new vy2(this, i);
            Character.toChars(vy2Var.f(), this.b, i * 2);
            h(vy2Var);
        }
    }

    public char[] c() {
        return this.b;
    }

    public ee1 d() {
        return this.a;
    }

    public int e() {
        return this.a.l();
    }

    public a f() {
        return this.c;
    }

    public Typeface g() {
        return this.d;
    }

    public void h(vy2 vy2Var) {
        ru1.g(vy2Var, "emoji metadata cannot be null");
        ru1.a(vy2Var.c() > 0, "invalid metadata codepoint length");
        this.c.c(vy2Var, 0, vy2Var.c() - 1);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public final SparseArray a;
        public vy2 b;

        public a(int i) {
            this.a = new SparseArray(i);
        }

        public a a(int i) {
            SparseArray sparseArray = this.a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i);
        }

        public final vy2 b() {
            return this.b;
        }

        public void c(vy2 vy2Var, int i, int i2) {
            a aVarA = a(vy2Var.b(i));
            if (aVarA == null) {
                aVarA = new a();
                this.a.put(vy2Var.b(i), aVarA);
            }
            if (i2 > i) {
                aVarA.c(vy2Var, i + 1, i2);
            } else {
                aVarA.b = vy2Var;
            }
        }

        public a() {
            this(1);
        }
    }
}
