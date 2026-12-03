package com.google.gson;

import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.internal.NumberLimits;
import defpackage.nk;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class JsonPrimitive extends JsonElement {
    public final Object a;

    public JsonPrimitive(Boolean bool) {
        Objects.requireNonNull(bool);
        this.a = bool;
    }

    public static boolean C(JsonPrimitive jsonPrimitive) {
        Object obj = jsonPrimitive.a;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public boolean B() {
        return this.a instanceof Boolean;
    }

    public boolean D() {
        return this.a instanceof Number;
    }

    public boolean E() {
        return this.a instanceof String;
    }

    @Override // com.google.gson.JsonElement
    public boolean d() {
        return B() ? ((Boolean) this.a).booleanValue() : Boolean.parseBoolean(r());
    }

    @Override // com.google.gson.JsonElement
    public double e() {
        return D() ? q().doubleValue() : Double.parseDouble(r());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JsonPrimitive.class != obj.getClass()) {
            return false;
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) obj;
        if (this.a == null) {
            return jsonPrimitive.a == null;
        }
        if (C(this) && C(jsonPrimitive)) {
            return ((this.a instanceof BigInteger) || (jsonPrimitive.a instanceof BigInteger)) ? z().equals(jsonPrimitive.z()) : q().longValue() == jsonPrimitive.q().longValue();
        }
        Object obj2 = this.a;
        if (obj2 instanceof Number) {
            Object obj3 = jsonPrimitive.a;
            if (obj3 instanceof Number) {
                if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                    return y().compareTo(jsonPrimitive.y()) == 0;
                }
                double dE = e();
                double dE2 = jsonPrimitive.e();
                return dE == dE2 || (Double.isNaN(dE) && Double.isNaN(dE2));
            }
        }
        return obj2.equals(jsonPrimitive.a);
    }

    @Override // com.google.gson.JsonElement
    public float f() {
        return D() ? q().floatValue() : Float.parseFloat(r());
    }

    @Override // com.google.gson.JsonElement
    public int g() {
        return D() ? q().intValue() : Integer.parseInt(r());
    }

    public int hashCode() {
        long jDoubleToLongBits;
        if (this.a == null) {
            return 31;
        }
        if (C(this)) {
            jDoubleToLongBits = q().longValue();
        } else {
            Object obj = this.a;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(q().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    @Override // com.google.gson.JsonElement
    public long o() {
        return D() ? q().longValue() : Long.parseLong(r());
    }

    @Override // com.google.gson.JsonElement
    public Number q() {
        Object obj = this.a;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new LazilyParsedNumber((String) obj);
        }
        nk.a("Primitive is neither a number nor a string");
        return null;
    }

    @Override // com.google.gson.JsonElement
    public String r() {
        Object obj = this.a;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (D()) {
            return q().toString();
        }
        boolean zB = B();
        Object obj2 = this.a;
        if (zB) {
            return ((Boolean) obj2).toString();
        }
        throw new AssertionError("Unexpected value type: " + obj2.getClass());
    }

    public BigDecimal y() {
        Object obj = this.a;
        return obj instanceof BigDecimal ? (BigDecimal) obj : NumberLimits.b(r());
    }

    public BigInteger z() {
        Object obj = this.a;
        return obj instanceof BigInteger ? (BigInteger) obj : C(this) ? BigInteger.valueOf(q().longValue()) : NumberLimits.c(r());
    }

    public JsonPrimitive(Number number) {
        Objects.requireNonNull(number);
        this.a = number;
    }

    public JsonPrimitive(String str) {
        Objects.requireNonNull(str);
        this.a = str;
    }

    @Override // com.google.gson.JsonElement
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public JsonPrimitive c() {
        return this;
    }
}
