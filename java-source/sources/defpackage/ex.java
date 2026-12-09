package defpackage;

import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class ex {
    public static final dx c;
    public final bx a;
    public final Character b;

    static {
        new dx("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        c = new dx("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new ex("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new ex("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new cx();
    }

    public ex(bx bxVar, Character ch) {
        boolean z;
        this.a = bxVar;
        if (ch != null) {
            char charValue = ch.charValue();
            byte[] bArr = bxVar.g;
            if (charValue < bArr.length && bArr[charValue] != -1) {
                z = false;
                uy5.c(z, "Padding character %s was already in alphabet", ch);
                this.b = ch;
            }
        }
        z = true;
        uy5.c(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final String a(byte[] bArr) {
        int length = bArr.length;
        uy5.g(0, length, bArr.length);
        bx bxVar = this.a;
        int i = bxVar.e;
        int i2 = bxVar.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(a17.a(length, i2) * i);
        try {
            c(sb, bArr, length);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final void b(StringBuilder sb, byte[] bArr, int i, int i2) {
        uy5.g(i, i + i2, bArr.length);
        bx bxVar = this.a;
        int i3 = bxVar.f;
        int i4 = bxVar.d;
        int i5 = 0;
        uy5.b(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | (bArr[i + i6] & 255)) << 8;
        }
        int i7 = ((i2 + 1) * 8) - i4;
        while (i5 < i2 * 8) {
            sb.append(bxVar.b[((int) (j >>> (i7 - i5))) & bxVar.c]);
            i5 += i4;
        }
        Character ch = this.b;
        if (ch != null) {
            while (i5 < bxVar.f * 8) {
                sb.append(ch.charValue());
                i5 += i4;
            }
        }
    }

    public void c(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        uy5.g(0, i, bArr.length);
        while (i2 < i) {
            bx bxVar = this.a;
            b(sb, bArr, i2, Math.min(bxVar.f, i - i2));
            i2 += bxVar.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ex) {
            ex exVar = (ex) obj;
            if (this.a.equals(exVar.a) && Objects.equals(this.b, exVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) ^ this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        bx bxVar = this.a;
        sb.append(bxVar);
        if (8 % bxVar.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public ex(String str, String str2) {
        this(new bx(str, str2.toCharArray()), (Character) '=');
    }
}
