package defpackage;

import android.database.sqlite.SQLiteProgram;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class il0 implements it2 {
    public final SQLiteProgram a;

    public il0(SQLiteProgram sQLiteProgram) {
        this.a = sQLiteProgram;
    }

    @Override // defpackage.it2
    public void H(int i, double d) {
        this.a.bindDouble(i, d);
    }

    @Override // defpackage.it2
    public void V(int i, long j) {
        this.a.bindLong(i, j);
    }

    @Override // defpackage.it2
    public void b0(int i, byte[] bArr) {
        this.a.bindBlob(i, bArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.it2
    public void s0(int i) {
        this.a.bindNull(i);
    }

    @Override // defpackage.it2
    public void z(int i, String str) {
        this.a.bindString(i, str);
    }
}
