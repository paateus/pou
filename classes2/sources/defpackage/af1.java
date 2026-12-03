package defpackage;

import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class af1 {
    public static int a;
    public static String b;
    public static int c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kf1 {
        public final /* synthetic */ nf1 a;
        public final /* synthetic */ m32 b;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: af1$a$a, reason: collision with other inner class name */
        public class C0001a implements kf1 {
            public final /* synthetic */ mf1 a;
            public final /* synthetic */ a b;

            public C0001a(a aVar, mf1 mf1Var) {
                this.a = mf1Var;
                this.b = aVar;
            }

            @Override // defpackage.kf1
            public void a(mf1 mf1Var, JSONObject jSONObject) {
                this.a.d = jSONObject.optString("n");
                this.b.a.a(this.a);
            }
        }

        public a(nf1 nf1Var, m32 m32Var) {
            this.a = nf1Var;
            this.b = m32Var;
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) throws JSONException {
            int iOptInt = jSONObject.optInt("pI");
            af1.a = iOptInt;
            if (!jSONObject.optString("mC").equals(n23.x("p0v" + iOptInt + InneractiveMediationDefs.GENDER_MALE))) {
                mf1Var.a.e();
                this.b.q0();
                return;
            }
            mf1Var.a.j(Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, new C0001a(this, mf1Var));
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("n", af1.b());
                jSONObject2.put("mC", n23.x("p0v" + iOptInt + "s"));
                mf1Var.a.i(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, jSONObject2.toString());
            } catch (JSONException unused) {
                this.b.q0();
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements nf1 {
        public final /* synthetic */ m32 a;

        public b(m32 m32Var) {
            this.a = m32Var;
        }

        @Override // defpackage.nf1
        public void a(mf1 mf1Var) {
            this.a.q0();
        }
    }

    public static int a() {
        int iRandom = c + ((int) (Math.random() * 5.0d)) + 1;
        c = iRandom;
        return iRandom;
    }

    public static String b() {
        String str = App.n2().i;
        if (!str.equals("")) {
            return str;
        }
        if (b == null) {
            b = "Pou " + ((int) (Math.random() * 1000.0d));
        }
        return b;
    }

    public static void c(mf1 mf1Var, nf1 nf1Var, m32 m32Var) {
        mf1Var.a.j(211, new a(nf1Var, m32Var));
        mf1Var.a.k = new b(m32Var);
    }
}
