package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface ht2 extends Closeable {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public final Context a;
        public final String b;
        public final a c;
        public final boolean d;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static class a {
            public Context a;
            public String b;
            public a c;
            public boolean d;

            public a(Context context) {
                this.a = context;
            }

            public b a() {
                if (this.c == null) {
                    kn.a("Must set a callback to create the configuration.");
                    return null;
                }
                if (this.a == null) {
                    kn.a("Must set a non-null context to create the configuration.");
                    return null;
                }
                if (!this.d || !TextUtils.isEmpty(this.b)) {
                    return new b(this.a, this.b, this.c, this.d);
                }
                kn.a("Must set a non-null database name to a configuration that uses the no backup directory.");
                return null;
            }

            public a b(a aVar) {
                this.c = aVar;
                return this;
            }

            public a c(String str) {
                this.b = str;
                return this;
            }

            public a d(boolean z) {
                this.d = z;
                return this;
            }
        }

        public b(Context context, String str, a aVar, boolean z) {
            this.a = context;
            this.b = str;
            this.c = aVar;
            this.d = z;
        }

        public static a a(Context context) {
            return new a(context);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface c {
        ht2 a(b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    gt2 f0();

    String getDatabaseName();

    void setWriteAheadLoggingEnabled(boolean z);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class a {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public final void a(String str) {
            if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: ".concat(str));
            try {
                SQLiteDatabase.deleteDatabase(new File(str));
            } catch (Exception e) {
                Log.w("SupportSQLite", "delete failed: ", e);
            }
        }

        public void c(gt2 gt2Var) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + gt2Var.getPath());
            if (!gt2Var.isOpen()) {
                a(gt2Var.getPath());
                return;
            }
            List listW = null;
            try {
                try {
                    listW = gt2Var.w();
                } finally {
                    if (listW != null) {
                        Iterator it = listW.iterator();
                        while (it.hasNext()) {
                            a((String) ((Pair) it.next()).second);
                        }
                    } else {
                        a(gt2Var.getPath());
                    }
                }
            } catch (SQLiteException unused) {
            }
            try {
                gt2Var.close();
            } catch (IOException unused2) {
            }
        }

        public abstract void d(gt2 gt2Var);

        public abstract void e(gt2 gt2Var, int i, int i2);

        public abstract void g(gt2 gt2Var, int i, int i2);

        public void b(gt2 gt2Var) {
        }

        public void f(gt2 gt2Var) {
        }
    }
}
