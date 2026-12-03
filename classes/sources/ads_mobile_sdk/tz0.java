package ads_mobile_sdk;

import ads_mobile_sdk.er0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class tz0<T extends er0> {
    private static String a = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";

    public static <T extends er0> T a(Class<T> cls) {
        ClassLoader classLoader = tz0.class.getClassLoader();
        if (cls.equals(er0.class)) {
            try {
                try {
                    defpackage.hl3.a(Class.forName(a, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (ReflectiveOperationException e) {
                    throw new IllegalStateException(e);
                }
            } catch (ClassNotFoundException unused) {
            }
        }
        Iterator it = ServiceLoader.load(tz0.class, classLoader).iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            try {
                defpackage.hl3.a(it.next());
                throw null;
            } catch (ServiceConfigurationError e2) {
                Logger.getLogger(oy.class.getName()).log(Level.SEVERE, "Unable to load ".concat(cls.getSimpleName()), (Throwable) e2);
            }
        }
        if (arrayList.size() == 1) {
            return (T) arrayList.get(0);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        try {
            return (T) cls.getMethod("combine", Collection.class).invoke(null, arrayList);
        } catch (ReflectiveOperationException e3) {
            defpackage.jr3.a(e3);
            return null;
        }
    }
}
