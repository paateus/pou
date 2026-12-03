package androidx.room;

import android.database.Cursor;
import defpackage.gt2;
import defpackage.h42;
import defpackage.he1;
import defpackage.hm2;
import defpackage.ht2;
import defpackage.i42;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class h extends ht2.a {
    public androidx.room.a b;
    public final a c;
    public final String d;
    public final String e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class a {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        public abstract void a(gt2 gt2Var);

        public abstract void b(gt2 gt2Var);

        public abstract void c(gt2 gt2Var);

        public abstract void d(gt2 gt2Var);

        public abstract void e(gt2 gt2Var);

        public abstract void f(gt2 gt2Var);

        public abstract b g(gt2 gt2Var);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class b {
        public final boolean a;
        public final String b;

        public b(boolean z, String str) {
            this.a = z;
            this.b = str;
        }
    }

    public h(androidx.room.a aVar, a aVar2, String str, String str2) {
        super(aVar2.a);
        this.b = aVar;
        this.c = aVar2;
        this.d = str;
        this.e = str2;
    }

    public static boolean j(gt2 gt2Var) {
        Cursor cursorG0 = gt2Var.g0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cursorG0.moveToFirst()) {
                if (cursorG0.getInt(0) == 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorG0.close();
        }
    }

    public static boolean k(gt2 gt2Var) {
        Cursor cursorG0 = gt2Var.g0("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (cursorG0.moveToFirst()) {
                if (cursorG0.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorG0.close();
        }
    }

    @Override // ht2.a
    public void b(gt2 gt2Var) {
        super.b(gt2Var);
    }

    @Override // ht2.a
    public void d(gt2 gt2Var) {
        boolean zJ = j(gt2Var);
        this.c.a(gt2Var);
        if (!zJ) {
            b bVarG = this.c.g(gt2Var);
            if (!bVarG.a) {
                i42.a("Pre-packaged database has an invalid schema: ", bVarG.b);
                return;
            }
        }
        l(gt2Var);
        this.c.c(gt2Var);
    }

    @Override // ht2.a
    public void e(gt2 gt2Var, int i, int i2) {
        g(gt2Var, i, i2);
    }

    @Override // ht2.a
    public void f(gt2 gt2Var) {
        super.f(gt2Var);
        h(gt2Var);
        this.c.d(gt2Var);
        this.b = null;
    }

    @Override // ht2.a
    public void g(gt2 gt2Var, int i, int i2) {
        List listC;
        androidx.room.a aVar = this.b;
        if (aVar != null && (listC = aVar.d.c(i, i2)) != null) {
            this.c.f(gt2Var);
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                ((he1) it.next()).a(gt2Var);
            }
            b bVarG = this.c.g(gt2Var);
            if (!bVarG.a) {
                i42.a("Migration didn't properly handle: ", bVarG.b);
                return;
            } else {
                this.c.e(gt2Var);
                l(gt2Var);
                return;
            }
        }
        androidx.room.a aVar2 = this.b;
        if (aVar2 != null && !aVar2.a(i, i2)) {
            this.c.b(gt2Var);
            this.c.a(gt2Var);
            return;
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    public final void h(gt2 gt2Var) {
        if (!k(gt2Var)) {
            b bVarG = this.c.g(gt2Var);
            if (!bVarG.a) {
                i42.a("Pre-packaged database has an invalid schema: ", bVarG.b);
                return;
            } else {
                this.c.e(gt2Var);
                l(gt2Var);
                return;
            }
        }
        Cursor cursorS = gt2Var.s(new hm2("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorS.moveToFirst() ? cursorS.getString(0) : null;
            cursorS.close();
            if (this.d.equals(string) || this.e.equals(string)) {
                return;
            }
            t72.a("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
        } catch (Throwable th) {
            cursorS.close();
            throw th;
        }
    }

    public final void i(gt2 gt2Var) {
        gt2Var.y("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    public final void l(gt2 gt2Var) {
        i(gt2Var);
        gt2Var.y(h42.a(this.d));
    }
}
