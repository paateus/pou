package defpackage;

import android.database.Cursor;
import androidx.room.g;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pa3 implements oa3 {
    public final g a;
    public final gc0 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends gc0 {
        public a(g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }

        @Override // defpackage.gc0
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(kt2 kt2Var, na3 na3Var) {
            String str = na3Var.a;
            if (str == null) {
                kt2Var.s0(1);
            } else {
                kt2Var.z(1, str);
            }
            String str2 = na3Var.b;
            if (str2 == null) {
                kt2Var.s0(2);
            } else {
                kt2Var.z(2, str2);
            }
        }
    }

    public pa3(g gVar) {
        this.a = gVar;
        this.b = new a(gVar);
    }

    @Override // defpackage.oa3
    public void a(na3 na3Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(na3Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.oa3
    public List b(String str) {
        j42 j42VarC = j42.c("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            return arrayList;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }
}
