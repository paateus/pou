package ads_mobile_sdk;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.d94;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ac2 extends SQLiteOpenHelper {
    public static final String f = es2.a1("\n      CREATE TABLE offline_buffered_pings (timestamp INTEGER PRIMARY_KEY, gws_query_id TEXT, url TEXT, event_state INTEGER)\n      ").toString();
    public final o20 a;
    public final d94 b;
    public final lc2 c;
    public final vw3 d;
    public final ng1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac2(Context context, o20 o20Var, int i, d94 d94Var, lc2 lc2Var, vw3 vw3Var) {
        super(context, "AdMobOfflineBufferedPings.db", (SQLiteDatabase.CursorFactory) null, i);
        context.getClass();
        o20Var.getClass();
        d94Var.getClass();
        lc2Var.getClass();
        vw3Var.getClass();
        this.a = o20Var;
        this.b = d94Var;
        this.c = lc2Var;
        this.d = vw3Var;
        this.e = tg1.b(false, 1, (Object) null);
    }

    public static final void a(ac2 ac2Var, SQLiteDatabase sQLiteDatabase) {
        ac2Var.getClass();
        sQLiteDatabase.beginTransaction();
        try {
            String[] strArrA = ac2Var.a(sQLiteDatabase);
            rb2 rb2Var = rb2.a;
            sQLiteDatabase.delete("offline_buffered_pings", "event_state = ?", new String[]{String.valueOf(1)});
            sQLiteDatabase.setTransactionSuccessful();
            sQLiteDatabase.endTransaction();
            for (String str : strArrA) {
                if (str != null) {
                    vw3 vw3Var = ac2Var.d;
                    Uri uri = Uri.parse(str);
                    uri.getClass();
                    vw3Var.getClass();
                    uri.getClass();
                    vw3Var.e.u(new defpackage.lo1(uri, null));
                }
            }
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL(f);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        sQLiteDatabase.getClass();
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        sQLiteDatabase.getClass();
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS offline_buffered_pings");
    }

    public final String[] a(SQLiteDatabase sQLiteDatabase) {
        rb2 rb2Var = rb2.a;
        Cursor cursorQuery = sQLiteDatabase.query("offline_buffered_pings", new String[]{"timestamp", "url"}, "event_state = 1", null, null, null, "timestamp ASC", null);
        cursorQuery.getClass();
        String[] strArr = new String[cursorQuery.getCount()];
        int i = 0;
        while (cursorQuery.moveToNext()) {
            int columnIndex = cursorQuery.getColumnIndex("timestamp");
            int columnIndex2 = cursorQuery.getColumnIndex("url");
            if (columnIndex2 != -1) {
                long j = cursorQuery.getLong(columnIndex);
                String string = cursorQuery.getString(columnIndex2);
                string.getClass();
                strArr[i] = a(j, string);
            }
            i++;
        }
        cursorQuery.close();
        return strArr;
    }

    public final String a(long j, String str) {
        if (str == null) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        Uri uri = Uri.parse(str);
        this.b.getClass();
        long jB = d94.b() - j;
        String encodedQuery = uri.getEncodedQuery();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        builderClearQuery.appendQueryParameter("bd", String.valueOf(jB));
        return builderClearQuery.build().toString() + "&" + encodedQuery;
    }
}
