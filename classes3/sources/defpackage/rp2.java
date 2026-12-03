package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class rp2 extends tb {
    public static final a j = new a(null);
    public final Class h;
    public final Class i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp2(Class cls, Class cls2, Class cls3) {
        super(cls);
        cls.getClass();
        cls2.getClass();
        cls3.getClass();
        this.h = cls2;
        this.i = cls3;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public static /* synthetic */ po2 b(a aVar, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return aVar.a(str);
        }

        public final po2 a(String str) {
            str.getClass();
            try {
                return new rp2(Class.forName(vz0.h(str, ".OpenSSLSocketImpl")), Class.forName(vz0.h(str, ".OpenSSLSocketFactoryImpl")), Class.forName(vz0.h(str, ".SSLParametersImpl")));
            } catch (Exception e) {
                ds1.a.g().k("unable to load android socket classes", 5, e);
                return null;
            }
        }

        public a() {
        }
    }
}
