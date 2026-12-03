package com.google.android.gms.common.server.response;

import android.os.Parcel;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class FastJsonResponse {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class Field<I, O> extends AbstractSafeParcelable {
        public static final zaj CREATOR = new zaj();
        public final int f;
        public final int g;
        public final boolean h;
        public final int i;
        public final boolean j;
        public final String k;
        public final int l;
        public final Class m;
        public final String n;
        public zan o;
        public final FieldConverter p;

        public Field(int i, int i2, boolean z, int i3, boolean z2, String str, int i4, String str2, com.google.android.gms.common.server.converter.zaa zaaVar) {
            this.f = i;
            this.g = i2;
            this.h = z;
            this.i = i3;
            this.j = z2;
            this.k = str;
            this.l = i4;
            if (str2 == null) {
                this.m = null;
                this.n = null;
            } else {
                this.m = SafeParcelResponse.class;
                this.n = str2;
            }
            if (zaaVar == null) {
                this.p = null;
            } else {
                this.p = zaaVar.f();
            }
        }

        public int f() {
            return this.l;
        }

        public final com.google.android.gms.common.server.converter.zaa g() {
            FieldConverter fieldConverter = this.p;
            if (fieldConverter == null) {
                return null;
            }
            return com.google.android.gms.common.server.converter.zaa.b(fieldConverter);
        }

        public final Object j(Object obj) {
            Preconditions.i(this.p);
            return this.p.a(obj);
        }

        public final String k() {
            String str = this.n;
            if (str == null) {
                return null;
            }
            return str;
        }

        public final Map l() {
            Preconditions.i(this.n);
            Preconditions.i(this.o);
            return (Map) Preconditions.i(this.o.g(this.n));
        }

        public final void m(zan zanVar) {
            this.o = zanVar;
        }

        public final boolean n() {
            return this.p != null;
        }

        public final String toString() {
            Objects.ToStringHelper toStringHelperA = Objects.c(this).a("versionCode", Integer.valueOf(this.f)).a("typeIn", Integer.valueOf(this.g)).a("typeInArray", Boolean.valueOf(this.h)).a("typeOut", Integer.valueOf(this.i)).a("typeOutArray", Boolean.valueOf(this.j)).a("outputFieldName", this.k).a("safeParcelFieldId", Integer.valueOf(this.l)).a("concreteTypeName", k());
            Class cls = this.m;
            if (cls != null) {
                toStringHelperA.a("concreteType.class", cls.getCanonicalName());
            }
            FieldConverter fieldConverter = this.p;
            if (fieldConverter != null) {
                toStringHelperA.a("converterName", fieldConverter.getClass().getCanonicalName());
            }
            return toStringHelperA.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            int i2 = this.f;
            int iA = SafeParcelWriter.a(parcel);
            SafeParcelWriter.i(parcel, 1, i2);
            SafeParcelWriter.i(parcel, 2, this.g);
            SafeParcelWriter.c(parcel, 3, this.h);
            SafeParcelWriter.i(parcel, 4, this.i);
            SafeParcelWriter.c(parcel, 5, this.j);
            SafeParcelWriter.q(parcel, 6, this.k, false);
            SafeParcelWriter.i(parcel, 7, f());
            SafeParcelWriter.q(parcel, 8, k(), false);
            SafeParcelWriter.o(parcel, 9, g(), i, false);
            SafeParcelWriter.b(parcel, iA);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface FieldConverter<I, O> {
        Object a(Object obj);
    }

    public static final Object f(Field field, Object obj) {
        return field.p != null ? field.j(obj) : obj;
    }

    public static final void g(StringBuilder sb, Field field, Object obj) {
        int i = field.g;
        if (i == 11) {
            Class cls = field.m;
            Preconditions.i(cls);
            sb.append(((FastJsonResponse) cls.cast(obj)).toString());
        } else {
            if (i != 7) {
                sb.append(obj);
                return;
            }
            sb.append("\"");
            sb.append(JsonUtils.a((String) obj));
            sb.append("\"");
        }
    }

    public abstract Map a();

    public Object b(Field field) {
        String str = field.k;
        if (field.m == null) {
            return c(str);
        }
        Preconditions.n(c(str) == null, "Concrete field shouldn't be value object: %s", field.k);
        try {
            return getClass().getMethod("get" + Character.toUpperCase(str.charAt(0)) + str.substring(1), null).invoke(this, null);
        } catch (Exception e) {
            cx0.a(e);
            return null;
        }
    }

    public abstract Object c(String str);

    public boolean d(Field field) {
        if (field.i != 11) {
            return e(field.k);
        }
        if (field.j) {
            nk.a("Concrete type arrays not supported");
            return false;
        }
        nk.a("Concrete types not supported");
        return false;
    }

    public abstract boolean e(String str);

    public String toString() {
        Map mapA = a();
        StringBuilder sb = new StringBuilder(100);
        for (String str : mapA.keySet()) {
            Field field = (Field) mapA.get(str);
            if (d(field)) {
                Object objF = f(field, b(field));
                if (sb.length() == 0) {
                    sb.append("{");
                } else {
                    sb.append(",");
                }
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (objF != null) {
                    switch (field.i) {
                        case 8:
                            sb.append("\"");
                            sb.append(Base64Utils.a((byte[]) objF));
                            sb.append("\"");
                            break;
                        case 9:
                            sb.append("\"");
                            sb.append(Base64Utils.b((byte[]) objF));
                            sb.append("\"");
                            break;
                        case 10:
                            MapUtils.a(sb, (HashMap) objF);
                            break;
                        default:
                            if (field.h) {
                                ArrayList arrayList = (ArrayList) objF;
                                sb.append("[");
                                int size = arrayList.size();
                                for (int i = 0; i < size; i++) {
                                    if (i > 0) {
                                        sb.append(",");
                                    }
                                    Object obj = arrayList.get(i);
                                    if (obj != null) {
                                        g(sb, field, obj);
                                    }
                                }
                                sb.append("]");
                                break;
                            } else {
                                g(sb, field, objF);
                                break;
                            }
                    }
                } else {
                    sb.append("null");
                }
            }
        }
        if (sb.length() > 0) {
            sb.append("}");
        } else {
            sb.append("{}");
        }
        return sb.toString();
    }
}
