package defpackage;

import android.database.sqlite.SQLiteStatement;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class jl0 extends il0 implements kt2 {
    public final SQLiteStatement b;

    public jl0(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.b = sQLiteStatement;
    }

    @Override // defpackage.kt2
    public int C() {
        return this.b.executeUpdateDelete();
    }

    @Override // defpackage.kt2
    public long K0() {
        return this.b.executeInsert();
    }
}
