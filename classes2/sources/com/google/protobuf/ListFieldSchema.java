package com.google.protobuf;

import com.google.protobuf.Internal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@CheckReturnValue
/* loaded from: /content/classes2.dex */
abstract class ListFieldSchema {
    public static final ListFieldSchema a;
    public static final ListFieldSchema b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ListFieldSchemaFull extends ListFieldSchema {
        public static final Class c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

        private ListFieldSchemaFull() {
            super();
        }

        public static List f(Object obj, long j) {
            return (List) UnsafeUtil.H(obj, j);
        }

        public static List g(Object obj, long j, int i) {
            List listF = f(obj, j);
            if (listF.isEmpty()) {
                List lazyStringArrayList = listF instanceof LazyStringList ? new LazyStringArrayList(i) : ((listF instanceof PrimitiveNonBoxingCollection) && (listF instanceof Internal.ProtobufList)) ? ((Internal.ProtobufList) listF).mutableCopyWithCapacity2(i) : new ArrayList(i);
                UnsafeUtil.Y(obj, j, lazyStringArrayList);
                return lazyStringArrayList;
            }
            if (c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i);
                arrayList.addAll(listF);
                UnsafeUtil.Y(obj, j, arrayList);
                return arrayList;
            }
            if (listF instanceof UnmodifiableLazyStringList) {
                LazyStringArrayList lazyStringArrayList2 = new LazyStringArrayList(listF.size() + i);
                lazyStringArrayList2.addAll((UnmodifiableLazyStringList) listF);
                UnsafeUtil.Y(obj, j, lazyStringArrayList2);
                return lazyStringArrayList2;
            }
            if ((listF instanceof PrimitiveNonBoxingCollection) && (listF instanceof Internal.ProtobufList)) {
                Internal.ProtobufList protobufList = (Internal.ProtobufList) listF;
                if (!protobufList.isModifiable()) {
                    Internal.ProtobufList protobufListMutableCopyWithCapacity2 = protobufList.mutableCopyWithCapacity2(listF.size() + i);
                    UnsafeUtil.Y(obj, j, protobufListMutableCopyWithCapacity2);
                    return protobufListMutableCopyWithCapacity2;
                }
            }
            return listF;
        }

        @Override // com.google.protobuf.ListFieldSchema
        public void c(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) UnsafeUtil.H(obj, j);
            if (list instanceof LazyStringList) {
                objUnmodifiableList = ((LazyStringList) list).getUnmodifiableView();
            } else {
                if (c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal.ProtobufList)) {
                    Internal.ProtobufList protobufList = (Internal.ProtobufList) list;
                    if (protobufList.isModifiable()) {
                        protobufList.makeImmutable();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            UnsafeUtil.Y(obj, j, objUnmodifiableList);
        }

        @Override // com.google.protobuf.ListFieldSchema
        public void d(Object obj, Object obj2, long j) {
            List listF = f(obj2, j);
            List listG = g(obj, j, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            UnsafeUtil.Y(obj, j, listF);
        }

        @Override // com.google.protobuf.ListFieldSchema
        public List e(Object obj, long j) {
            return g(obj, j, 10);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class ListFieldSchemaLite extends ListFieldSchema {
        private ListFieldSchemaLite() {
            super();
        }

        public static Internal.ProtobufList f(Object obj, long j) {
            return (Internal.ProtobufList) UnsafeUtil.H(obj, j);
        }

        @Override // com.google.protobuf.ListFieldSchema
        public void c(Object obj, long j) {
            f(obj, j).makeImmutable();
        }

        @Override // com.google.protobuf.ListFieldSchema
        public void d(Object obj, Object obj2, long j) {
            Internal.ProtobufList protobufListF = f(obj, j);
            Internal.ProtobufList protobufListF2 = f(obj2, j);
            int size = protobufListF.size();
            int size2 = protobufListF2.size();
            if (size > 0 && size2 > 0) {
                if (!protobufListF.isModifiable()) {
                    protobufListF = protobufListF.mutableCopyWithCapacity2(size2 + size);
                }
                protobufListF.addAll(protobufListF2);
            }
            if (size > 0) {
                protobufListF2 = protobufListF;
            }
            UnsafeUtil.Y(obj, j, protobufListF2);
        }

        @Override // com.google.protobuf.ListFieldSchema
        public List e(Object obj, long j) {
            Internal.ProtobufList protobufListF = f(obj, j);
            if (protobufListF.isModifiable()) {
                return protobufListF;
            }
            int size = protobufListF.size();
            Internal.ProtobufList protobufListMutableCopyWithCapacity2 = protobufListF.mutableCopyWithCapacity2(size == 0 ? 10 : size * 2);
            UnsafeUtil.Y(obj, j, protobufListMutableCopyWithCapacity2);
            return protobufListMutableCopyWithCapacity2;
        }
    }

    static {
        a = new ListFieldSchemaFull();
        b = new ListFieldSchemaLite();
    }

    public static ListFieldSchema a() {
        return a;
    }

    public static ListFieldSchema b() {
        return b;
    }

    public abstract void c(Object obj, long j);

    public abstract void d(Object obj, Object obj2, long j);

    public abstract List e(Object obj, long j);

    private ListFieldSchema() {
    }
}
