package defpackage;

import defpackage.q50;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tb implements po2 {
    public static final a f;
    public static final q50.a g;
    public final Class a;
    public final Method b;
    public final Method c;
    public final Method d;
    public final Method e;

    static {
        a aVar = new a(null);
        f = aVar;
        g = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public tb(Class cls) throws NoSuchMethodException, SecurityException {
        cls.getClass();
        this.a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        declaredMethod.getClass();
        this.b = declaredMethod;
        this.c = cls.getMethod("setHostname", String.class);
        this.d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // defpackage.po2
    public boolean a(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return this.a.isInstance(sSLSocket);
    }

    @Override // defpackage.po2
    public String b(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        if (!a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.d.invoke(sSLSocket, null);
            if (bArr == null) {
                return null;
            }
            return new String(bArr, zs.b);
        } catch (IllegalAccessException e) {
            mn.a(e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if ((cause instanceof NullPointerException) && vz0.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            mn.a(e2);
            return null;
        }
    }

    @Override // defpackage.po2
    public void c(SSLSocket sSLSocket, String str, List list) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        sSLSocket.getClass();
        list.getClass();
        if (a(sSLSocket)) {
            try {
                this.b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.c.invoke(sSLSocket, str);
                }
                this.e.invoke(sSLSocket, ds1.a.c(list));
            } catch (IllegalAccessException e) {
                mn.a(e);
            } catch (InvocationTargetException e2) {
                mn.a(e2);
            }
        }
    }

    @Override // defpackage.po2
    public boolean isSupported() {
        return pb.f.b();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: tb$a$a, reason: collision with other inner class name */
        public static final class C0018a implements q50.a {
            public final /* synthetic */ String a;

            public C0018a(String str) {
                this.a = str;
            }

            @Override // q50.a
            public boolean a(SSLSocket sSLSocket) {
                sSLSocket.getClass();
                return as2.L(sSLSocket.getClass().getName(), vz0.h(this.a, "."), false, 2, (Object) null);
            }

            @Override // q50.a
            public po2 b(SSLSocket sSLSocket) {
                sSLSocket.getClass();
                return tb.f.b(sSLSocket.getClass());
            }
        }

        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final tb b(Class cls) {
            Class superclass = cls;
            while (superclass != null && !vz0.a(superclass.getSimpleName(), "OpenSSLSocketImpl")) {
                superclass = superclass.getSuperclass();
                if (superclass == null) {
                    mn.a(vz0.h("No OpenSSLSocketImpl superclass of socket of type ", cls));
                    return null;
                }
            }
            superclass.getClass();
            return new tb(superclass);
        }

        public final q50.a c(String str) {
            str.getClass();
            return new C0018a(str);
        }

        public final q50.a d() {
            return tb.g;
        }

        public a() {
        }
    }
}
