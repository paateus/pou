package defpackage;

import android.database.Cursor;
import androidx.room.g;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tt2 implements st2 {
    public final g a;
    public final gc0 b;
    public final jk2 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends gc0 {
        public a(g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)";
        }

        @Override // defpackage.gc0
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(kt2 kt2Var, rt2 rt2Var) {
            String str = rt2Var.a;
            if (str == null) {
                kt2Var.s0(1);
            } else {
                kt2Var.z(1, str);
            }
            kt2Var.V(2, rt2Var.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends jk2 {
        public b(g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public tt2(g gVar) {
        this.a = gVar;
        this.b = new a(gVar);
        this.c = new b(gVar);
    }

    @Override // defpackage.st2
    public List a() {
        j42 j42VarC = j42.c("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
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

    @Override // defpackage.st2
    public void b(rt2 rt2Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(rt2Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.st2
    public rt2 c(String str) {
        j42 j42VarC = j42.c("SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            return cursorB.moveToFirst() ? new rt2(cursorB.getString(y30.b(cursorB, "work_spec_id")), cursorB.getInt(y30.b(cursorB, "system_id"))) : null;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }

    @Override // defpackage.st2
    public void d(String str) {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.c.a();
        if (str == null) {
            kt2VarA.s0(1);
        } else {
            kt2VarA.z(1, str);
        }
        this.a.beginTransaction();
        try {
            kt2VarA.C();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.c.f(kt2VarA);
        }
    }
}
