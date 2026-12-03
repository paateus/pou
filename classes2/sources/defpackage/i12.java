package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i12 implements Serializable {
    public static final a b = new a(null);
    public final Pattern a;

    /* JADX WARN: Illegal instructions before constructor call */
    public i12(String str) {
        str.getClass();
        Pattern patternCompile = Pattern.compile(str);
        patternCompile.getClass();
        this(patternCompile);
    }

    public static /* synthetic */ wc1 c(i12 i12Var, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return i12Var.b(charSequence, i);
    }

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        String strPattern = this.a.pattern();
        strPattern.getClass();
        return new b(strPattern, this.a.flags());
    }

    public final boolean a(CharSequence charSequence) {
        charSequence.getClass();
        return this.a.matcher(charSequence).find();
    }

    public final wc1 b(CharSequence charSequence, int i) {
        charSequence.getClass();
        Matcher matcher = this.a.matcher(charSequence);
        matcher.getClass();
        return j12.e(matcher, i, charSequence);
    }

    public final wc1 d(CharSequence charSequence) {
        charSequence.getClass();
        Matcher matcher = this.a.matcher(charSequence);
        matcher.getClass();
        return j12.f(matcher, charSequence);
    }

    public final boolean e(CharSequence charSequence) {
        charSequence.getClass();
        return this.a.matcher(charSequence).matches();
    }

    public final String f(CharSequence charSequence, nm0 nm0Var) {
        charSequence.getClass();
        nm0Var.getClass();
        int iIntValue = 0;
        wc1 wc1VarC = c(this, charSequence, 0, 2, null);
        if (wc1VarC == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, wc1VarC.d().d().intValue());
            sb.append((CharSequence) nm0Var.invoke(wc1VarC));
            iIntValue = wc1VarC.d().e().intValue() + 1;
            wc1VarC = wc1VarC.next();
            if (iIntValue >= length) {
                break;
            }
        } while (wc1VarC != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        return sb.toString();
    }

    public final String g(CharSequence charSequence, String str) {
        charSequence.getClass();
        str.getClass();
        String strReplaceAll = this.a.matcher(charSequence).replaceAll(str);
        strReplaceAll.getClass();
        return strReplaceAll;
    }

    public final List h(CharSequence charSequence, int i) {
        charSequence.getClass();
        es2.A0(i);
        Matcher matcher = this.a.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return sv.e(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? h02.e(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.a.toString();
        string.getClass();
        return string;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements Serializable {
        public static final a c = new a(null);
        private static final long serialVersionUID = 0;
        public final String a;
        public final int b;

        public b(String str, int i) {
            str.getClass();
            this.a = str;
            this.b = i;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.a, this.b);
            patternCompile.getClass();
            return new i12(patternCompile);
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a {
            public /* synthetic */ a(d50 d50Var) {
                this();
            }

            public a() {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    public i12(Pattern pattern) {
        pattern.getClass();
        this.a = pattern;
    }
}
