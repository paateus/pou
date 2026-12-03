package defpackage;

import androidx.room.g;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ga3 implements fa3 {
    public final g a;
    public final gc0 b;
    public final jk2 c;
    public final jk2 d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends gc0 {
        public a(g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }

        @Override // defpackage.gc0
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(kt2 kt2Var, ea3 ea3Var) throws Throwable {
            String str = ea3Var.a;
            if (str == null) {
                kt2Var.s0(1);
            } else {
                kt2Var.z(1, str);
            }
            byte[] bArrM = androidx.work.b.m(ea3Var.b);
            if (bArrM == null) {
                kt2Var.s0(2);
            } else {
                kt2Var.b0(2, bArrM);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends jk2 {
        public b(g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends jk2 {
        public c(g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "DELETE FROM WorkProgress";
        }
    }

    public ga3(g gVar) {
        this.a = gVar;
        this.b = new a(gVar);
        this.c = new b(gVar);
        this.d = new c(gVar);
    }

    @Override // defpackage.fa3
    public void a(String str) {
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

    @Override // defpackage.fa3
    public void b(ea3 ea3Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(ea3Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.fa3
    public void c() {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.d.a();
        this.a.beginTransaction();
        try {
            kt2VarA.C();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.f(kt2VarA);
        }
    }
}
