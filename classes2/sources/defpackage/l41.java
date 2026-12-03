package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l41 implements v41 {
    public char[] a = ss.a.b();
    public int b;

    @Override // defpackage.v41
    public void a(char c) {
        e(1);
        char[] cArr = this.a;
        int i = this.b;
        this.b = i + 1;
        cArr[i] = c;
    }

    @Override // defpackage.v41
    public void b(String str) {
        str.getClass();
        e(str.length() + 2);
        char[] cArr = this.a;
        int i = this.b;
        int i2 = i + 1;
        cArr[i] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i2);
        int i3 = length + i2;
        for (int i4 = i2; i4 < i3; i4++) {
            char c = cArr[i4];
            if (c < mr2.a().length && mr2.a()[c] != 0) {
                d(i4 - i2, i4, str);
                return;
            }
        }
        cArr[i3] = '\"';
        this.b = i3 + 1;
    }

    @Override // defpackage.v41
    public void c(String str) {
        str.getClass();
        int length = str.length();
        if (length == 0) {
            return;
        }
        e(length);
        str.getChars(0, str.length(), this.a, this.b);
        this.b += length;
    }

    public final void d(int i, int i2, String str) {
        byte b;
        int length = str.length();
        while (i < length) {
            int iF = f(i2, 2);
            char cCharAt = str.charAt(i);
            if (cCharAt >= mr2.a().length || (b = mr2.a()[cCharAt]) == 0) {
                int i3 = iF + 1;
                this.a[iF] = cCharAt;
                i2 = i3;
                i++;
            } else {
                if (b == 1) {
                    String str2 = mr2.b()[cCharAt];
                    str2.getClass();
                    int iF2 = f(iF, str2.length());
                    str2.getChars(0, str2.length(), this.a, iF2);
                    i2 = iF2 + str2.length();
                    this.b = i2;
                } else {
                    char[] cArr = this.a;
                    cArr[iF] = '\\';
                    cArr[iF + 1] = (char) b;
                    i2 = iF + 2;
                    this.b = i2;
                }
                i++;
            }
        }
        int iF3 = f(i2, 1);
        this.a[iF3] = '\"';
        this.b = iF3 + 1;
    }

    public final void e(int i) {
        f(this.b, i);
    }

    public final int f(int i, int i2) {
        int i3 = i2 + i;
        char[] cArr = this.a;
        if (cArr.length <= i3) {
            this.a = Arrays.copyOf(cArr, h02.c(i3, i * 2));
        }
        return i;
    }

    public void g() {
        ss.a.a(this.a);
    }

    public String toString() {
        return new String(this.a, 0, this.b);
    }

    @Override // defpackage.v41
    public void writeLong(long j) {
        c(String.valueOf(j));
    }
}
