package defpackage;

import android.database.Cursor;
import androidx.room.g;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nw1 implements mw1 {
    public final g a;
    public final gc0 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends gc0 {
        public a(g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }

        @Override // defpackage.gc0
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(kt2 kt2Var, lw1 lw1Var) {
            String str = lw1Var.a;
            if (str == null) {
                kt2Var.s0(1);
            } else {
                kt2Var.z(1, str);
            }
            Long l = lw1Var.b;
            if (l == null) {
                kt2Var.s0(2);
            } else {
                kt2Var.V(2, l.longValue());
            }
        }
    }

    public nw1(g gVar) {
        this.a = gVar;
        this.b = new a(gVar);
    }

    @Override // defpackage.mw1
    public Long a(String str) {
        j42 j42VarC = j42.c("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            if (cursorB.moveToFirst() && !cursorB.isNull(0)) {
                lValueOf = Long.valueOf(cursorB.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }

    @Override // defpackage.mw1
    public void b(lw1 lw1Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(lw1Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }
}
