package defpackage;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.os.CancellationSignal;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class fl0 implements gt2 {
    public static final String[] b = {RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] c = new String[0];
    public final SQLiteDatabase a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements SQLiteDatabase.CursorFactory {
        public final /* synthetic */ jt2 a;

        public a(jt2 jt2Var) {
            this.a = jt2Var;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.a.b(new il0(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements SQLiteDatabase.CursorFactory {
        public final /* synthetic */ jt2 a;

        public b(jt2 jt2Var) {
            this.a = jt2Var;
        }

        @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
        public Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            this.a.b(new il0(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public fl0(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    @Override // defpackage.gt2
    public kt2 D(String str) {
        return new jl0(this.a.compileStatement(str));
    }

    @Override // defpackage.gt2
    public void X() {
        this.a.setTransactionSuccessful();
    }

    @Override // defpackage.gt2
    public Cursor Y(jt2 jt2Var, CancellationSignal cancellationSignal) {
        return this.a.rawQueryWithFactory(new b(jt2Var), jt2Var.a(), c, null, cancellationSignal);
    }

    @Override // defpackage.gt2
    public void Z(String str, Object[] objArr) throws SQLException {
        this.a.execSQL(str, objArr);
    }

    public boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.a == sQLiteDatabase;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.gt2
    public Cursor g0(String str) {
        return s(new hm2(str));
    }

    @Override // defpackage.gt2
    public String getPath() {
        return this.a.getPath();
    }

    @Override // defpackage.gt2
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // defpackage.gt2
    public void l0() {
        this.a.endTransaction();
    }

    @Override // defpackage.gt2
    public void q() {
        this.a.beginTransaction();
    }

    @Override // defpackage.gt2
    public Cursor s(jt2 jt2Var) {
        return this.a.rawQueryWithFactory(new a(jt2Var), jt2Var.a(), c, null);
    }

    @Override // defpackage.gt2
    public boolean v0() {
        return this.a.inTransaction();
    }

    @Override // defpackage.gt2
    public List w() {
        return this.a.getAttachedDbs();
    }

    @Override // defpackage.gt2
    public void y(String str) throws SQLException {
        this.a.execSQL(str);
    }
}
