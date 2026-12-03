package ads_mobile_sdk;

import ads_mobile_sdk.eo;
import ads_mobile_sdk.f;
import ads_mobile_sdk.f.a;
import defpackage.en3;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class f<MessageType extends f<MessageType, BuilderType>, BuilderType extends a> implements eo {
    protected transient int a = 0;

    private String a(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public abstract int a(vc vcVar);

    public xv3 b() {
        return new xv3(this);
    }

    public byte[] c() {
        try {
            int serializedSize = getSerializedSize();
            if (serializedSize == 0) {
                return yh1.a;
            }
            byte[] bArr = new byte[serializedSize];
            oy oyVarB = oy.b(bArr);
            a(oyVarB);
            oyVarB.a();
            return bArr;
        } catch (IOException e) {
            en3.a(a("byte array"), e);
            return null;
        }
    }

    @Override // ads_mobile_sdk.eo
    public void writeTo(OutputStream outputStream) {
        oy oyVarA = oy.a(outputStream, oy.e(getSerializedSize()));
        a(oyVarA);
        oyVarA.b();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class a implements eo.a {
        public static <T> void a(Iterable<T> iterable, List<? super T> list) {
            yh1.a(iterable);
            if (iterable instanceof defpackage.nz3) {
                list.addAll((Collection) iterable);
            } else {
                d(iterable, list);
            }
        }

        public static void c(List list, int i) {
            String str = "Element at index " + (list.size() - i) + " is null.";
            for (int size = list.size() - 1; size >= i; size--) {
                list.remove(size);
            }
            throw new NullPointerException(str);
        }

        public static void d(Iterable iterable, List list) {
            if (iterable instanceof Collection) {
                int size = ((Collection) iterable).size();
                if (list instanceof ArrayList) {
                    ((ArrayList) list).ensureCapacity(list.size() + size);
                } else if (list instanceof bw2) {
                    ((bw2) list).e(list.size() + size);
                }
            }
            int size2 = list.size();
            if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
                for (Object obj : iterable) {
                    if (obj == null) {
                        c(list, size2);
                    }
                    list.add(obj);
                }
                return;
            }
            List list2 = (List) iterable;
            int size3 = list2.size();
            for (int i = 0; i < size3; i++) {
                Object obj2 = list2.get(i);
                if (obj2 == null) {
                    c(list, size2);
                }
                list.add(obj2);
            }
        }

        public static xv3 a(eo eoVar) {
            return new xv3(eoVar);
        }
    }

    public static <T> void a(Iterable<T> iterable, List<? super T> list) {
        a.a(iterable, list);
    }
}
