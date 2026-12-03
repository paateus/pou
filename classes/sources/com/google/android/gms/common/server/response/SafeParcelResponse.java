package com.google.android.gms.common.server.response;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.JsonUtils;
import com.google.android.gms.common.util.MapUtils;
import defpackage.oz3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class SafeParcelResponse extends FastSafeParcelableJsonResponse {
    public static final Parcelable.Creator<SafeParcelResponse> CREATOR = new zaq();
    public final int a;
    public final Parcel b;
    public final int c = 2;
    public final zan d;
    public final String e;
    public int f;
    public int g;

    public SafeParcelResponse(int i, Parcel parcel, zan zanVar) {
        this.a = i;
        this.b = (Parcel) Preconditions.i(parcel);
        this.d = zanVar;
        this.e = zanVar == null ? null : zanVar.f();
        this.f = 2;
    }

    public static final void j(StringBuilder sb, int i, Object obj) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                sb.append(obj);
                break;
            case 7:
                sb.append("\"");
                sb.append(JsonUtils.a(Preconditions.i(obj).toString()));
                sb.append("\"");
                break;
            case 8:
                sb.append("\"");
                sb.append(Base64Utils.a((byte[]) obj));
                sb.append("\"");
                break;
            case 9:
                sb.append("\"");
                sb.append(Base64Utils.b((byte[]) obj));
                sb.append("\"");
                break;
            case 10:
                MapUtils.a(sb, (HashMap) Preconditions.i(obj));
                break;
            case 11:
                kn.a("Method does not accept concrete type.");
                break;
            default:
                oz3.a("Unknown type = ", i);
                break;
        }
    }

    public static final void k(StringBuilder sb, FastJsonResponse.Field field, Object obj) {
        if (!field.h) {
            j(sb, field.g, obj);
            return;
        }
        ArrayList arrayList = (ArrayList) obj;
        sb.append("[");
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (i != 0) {
                sb.append(",");
            }
            j(sb, field.g, arrayList.get(i));
        }
        sb.append("]");
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final Map a() {
        zan zanVar = this.d;
        if (zanVar == null) {
            return null;
        }
        return zanVar.g((String) Preconditions.i(this.e));
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final Object c(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    @Override // com.google.android.gms.common.server.response.FastSafeParcelableJsonResponse, com.google.android.gms.common.server.response.FastJsonResponse
    public final boolean e(String str) {
        throw new UnsupportedOperationException("Converting to JSON does not require this method.");
    }

    public final Parcel h() {
        int i = this.f;
        if (i == 0) {
            int iA = SafeParcelWriter.a(this.b);
            this.g = iA;
            SafeParcelWriter.b(this.b, iA);
            this.f = 2;
        } else if (i == 1) {
            SafeParcelWriter.b(this.b, this.g);
            this.f = 2;
        }
        return this.b;
    }

    public final void i(StringBuilder sb, Map map, Parcel parcel) {
        SparseArray sparseArray = new SparseArray();
        for (Map.Entry entry : map.entrySet()) {
            sparseArray.put(((FastJsonResponse.Field) entry.getValue()).f(), entry);
        }
        sb.append('{');
        int iH = SafeParcelReader.H(parcel);
        boolean z = false;
        while (parcel.dataPosition() < iH) {
            int iY = SafeParcelReader.y(parcel);
            Map.Entry entry2 = (Map.Entry) sparseArray.get(SafeParcelReader.u(iY));
            if (entry2 != null) {
                if (z) {
                    sb.append(",");
                }
                String str = (String) entry2.getKey();
                FastJsonResponse.Field field = (FastJsonResponse.Field) entry2.getValue();
                sb.append("\"");
                sb.append(str);
                sb.append("\":");
                if (field.n()) {
                    int i = field.i;
                    switch (i) {
                        case 0:
                            k(sb, field, FastJsonResponse.f(field, Integer.valueOf(SafeParcelReader.A(parcel, iY))));
                            break;
                        case 1:
                            k(sb, field, FastJsonResponse.f(field, SafeParcelReader.c(parcel, iY)));
                            break;
                        case 2:
                            k(sb, field, FastJsonResponse.f(field, Long.valueOf(SafeParcelReader.C(parcel, iY))));
                            break;
                        case 3:
                            k(sb, field, FastJsonResponse.f(field, Float.valueOf(SafeParcelReader.x(parcel, iY))));
                            break;
                        case 4:
                            k(sb, field, FastJsonResponse.f(field, Double.valueOf(SafeParcelReader.w(parcel, iY))));
                            break;
                        case 5:
                            k(sb, field, FastJsonResponse.f(field, SafeParcelReader.a(parcel, iY)));
                            break;
                        case 6:
                            k(sb, field, FastJsonResponse.f(field, Boolean.valueOf(SafeParcelReader.v(parcel, iY))));
                            break;
                        case 7:
                            k(sb, field, FastJsonResponse.f(field, SafeParcelReader.o(parcel, iY)));
                            break;
                        case 8:
                        case 9:
                            k(sb, field, FastJsonResponse.f(field, SafeParcelReader.g(parcel, iY)));
                            break;
                        case 10:
                            Bundle bundleF = SafeParcelReader.f(parcel, iY);
                            HashMap map2 = new HashMap();
                            for (String str2 : bundleF.keySet()) {
                                map2.put(str2, (String) Preconditions.i(bundleF.getString(str2)));
                            }
                            k(sb, field, FastJsonResponse.f(field, map2));
                            break;
                        case 11:
                            kn.a("Method does not accept concrete type.");
                            return;
                        default:
                            oz3.a("Unknown field out type = ", i);
                            return;
                    }
                } else if (field.j) {
                    sb.append("[");
                    switch (field.i) {
                        case 0:
                            ArrayUtils.e(sb, SafeParcelReader.j(parcel, iY));
                            break;
                        case 1:
                            ArrayUtils.g(sb, SafeParcelReader.d(parcel, iY));
                            break;
                        case 2:
                            ArrayUtils.f(sb, SafeParcelReader.k(parcel, iY));
                            break;
                        case 3:
                            ArrayUtils.d(sb, SafeParcelReader.i(parcel, iY));
                            break;
                        case 4:
                            ArrayUtils.c(sb, SafeParcelReader.h(parcel, iY));
                            break;
                        case 5:
                            ArrayUtils.g(sb, SafeParcelReader.b(parcel, iY));
                            break;
                        case 6:
                            ArrayUtils.h(sb, SafeParcelReader.e(parcel, iY));
                            break;
                        case 7:
                            ArrayUtils.i(sb, SafeParcelReader.p(parcel, iY));
                            break;
                        case 8:
                        case 9:
                        case 10:
                            nk.a("List of type BASE64, BASE64_URL_SAFE, or STRING_MAP is not supported");
                            return;
                        case 11:
                            Parcel[] parcelArrM = SafeParcelReader.m(parcel, iY);
                            int length = parcelArrM.length;
                            for (int i2 = 0; i2 < length; i2++) {
                                if (i2 > 0) {
                                    sb.append(",");
                                }
                                parcelArrM[i2].setDataPosition(0);
                                i(sb, field.l(), parcelArrM[i2]);
                            }
                            break;
                        default:
                            t72.a("Unknown field type out.");
                            return;
                    }
                    sb.append("]");
                } else {
                    switch (field.i) {
                        case 0:
                            sb.append(SafeParcelReader.A(parcel, iY));
                            break;
                        case 1:
                            sb.append(SafeParcelReader.c(parcel, iY));
                            break;
                        case 2:
                            sb.append(SafeParcelReader.C(parcel, iY));
                            break;
                        case 3:
                            sb.append(SafeParcelReader.x(parcel, iY));
                            break;
                        case 4:
                            sb.append(SafeParcelReader.w(parcel, iY));
                            break;
                        case 5:
                            sb.append(SafeParcelReader.a(parcel, iY));
                            break;
                        case 6:
                            sb.append(SafeParcelReader.v(parcel, iY));
                            break;
                        case 7:
                            String strO = SafeParcelReader.o(parcel, iY);
                            sb.append("\"");
                            sb.append(JsonUtils.a(strO));
                            sb.append("\"");
                            break;
                        case 8:
                            byte[] bArrG = SafeParcelReader.g(parcel, iY);
                            sb.append("\"");
                            sb.append(Base64Utils.a(bArrG));
                            sb.append("\"");
                            break;
                        case 9:
                            byte[] bArrG2 = SafeParcelReader.g(parcel, iY);
                            sb.append("\"");
                            sb.append(Base64Utils.b(bArrG2));
                            sb.append("\"");
                            break;
                        case 10:
                            Bundle bundleF2 = SafeParcelReader.f(parcel, iY);
                            Set<String> setKeySet = bundleF2.keySet();
                            sb.append("{");
                            boolean z2 = true;
                            for (String str3 : setKeySet) {
                                if (!z2) {
                                    sb.append(",");
                                }
                                sb.append("\"");
                                sb.append(str3);
                                sb.append("\":\"");
                                sb.append(JsonUtils.a(bundleF2.getString(str3)));
                                sb.append("\"");
                                z2 = false;
                            }
                            sb.append("}");
                            break;
                        case 11:
                            Parcel parcelL = SafeParcelReader.l(parcel, iY);
                            parcelL.setDataPosition(0);
                            i(sb, field.l(), parcelL);
                            break;
                        default:
                            t72.a("Unknown field type out");
                            return;
                    }
                }
                z = true;
            }
        }
        if (parcel.dataPosition() != iH) {
            throw new SafeParcelReader.ParseException("Overread allowed size end=" + iH, parcel);
        }
        sb.append('}');
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    public final String toString() {
        Preconditions.j(this.d, "Cannot convert to JSON on client side.");
        Parcel parcelH = h();
        parcelH.setDataPosition(0);
        StringBuilder sb = new StringBuilder(100);
        i(sb, (Map) Preconditions.i(this.d.g((String) Preconditions.i(this.e))), parcelH);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.a;
        int iA = SafeParcelWriter.a(parcel);
        SafeParcelWriter.i(parcel, 1, i2);
        SafeParcelWriter.n(parcel, 2, h(), false);
        SafeParcelWriter.o(parcel, 3, this.c != 0 ? this.d : null, i, false);
        SafeParcelWriter.b(parcel, iA);
    }
}
