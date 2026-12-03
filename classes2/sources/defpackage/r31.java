package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class r31 {
    public static final g31 a(Number number, String str, String str2) {
        number.getClass();
        str.getClass();
        str2.getClass();
        return e(-1, k(number, str, str2));
    }

    public static final p31 b(Number number, String str) {
        number.getClass();
        str.getClass();
        return new p31("Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) i(str, 0, 1, null)));
    }

    public static final p31 c(Number number, String str, String str2) {
        number.getClass();
        str.getClass();
        str2.getClass();
        return new p31(k(number, str, str2));
    }

    public static final p31 d(y82 y82Var) {
        y82Var.getClass();
        return new p31("Value of type '" + y82Var.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + y82Var.getKind() + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static final g31 e(int i, String str) {
        str.getClass();
        if (i >= 0) {
            str = "Unexpected JSON token at offset " + i + ": " + str;
        }
        return new g31(str);
    }

    public static final g31 f(int i, String str, CharSequence charSequence) {
        str.getClass();
        charSequence.getClass();
        return e(i, str + "\nJSON input: " + ((Object) h(charSequence, i)));
    }

    public static final g31 g(String str, String str2) {
        str.getClass();
        str2.getClass();
        return e(-1, "Encountered unknown key '" + str + "'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: " + ((Object) i(str2, 0, 1, null)));
    }

    public static final CharSequence h(CharSequence charSequence, int i) {
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                return (i2 <= 0 ? "" : ".....") + charSequence.subSequence(h02.c(i2, 0), h02.e(i3, charSequence.length())).toString() + (i3 >= charSequence.length() ? "" : ".....");
            }
            int length = charSequence.length() - 60;
            if (length > 0) {
                return "....." + charSequence.subSequence(length, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static /* synthetic */ CharSequence i(CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return h(charSequence, i);
    }

    public static final Void j(p pVar, Number number) {
        pVar.getClass();
        number.getClass();
        p.y(pVar, "Unexpected special floating-point value " + number + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new l71();
    }

    public static final String k(Number number, String str, String str2) {
        return "Unexpected special floating-point value " + number + " with key " + str + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) i(str2, 0, 1, null));
    }
}
