package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class zb0 implements mx3 {
    public boolean o = true;
    public final Object p;

    public /* synthetic */ zb0(Object obj) {
        this.p = obj;
    }

    @Override // defpackage.mx3
    public void a(lx3 lx3Var, int i) {
        StringBuilder sb = (StringBuilder) this.p;
        if (this.o) {
            this.o = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public void b() {
        this.o = false;
    }

    public void c(char c) {
        v90 v90Var = (v90) this.p;
        v90Var.f(v90Var.b, 1);
        char[] cArr = (char[]) v90Var.c;
        int i = v90Var.b;
        v90Var.b = i + 1;
        cArr[i] = c;
    }

    public void d(String str) {
        int i;
        str.getClass();
        v90 v90Var = (v90) this.p;
        v90Var.f(v90Var.b, str.length() + 2);
        char[] cArr = (char[]) v90Var.c;
        int i2 = v90Var.b;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = go4.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    v90Var.f(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = go4.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            ((char[]) v90Var.c)[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = go4.a[charAt];
                                str2.getClass();
                                v90Var.f(i5, str2.length());
                                str2.getChars(0, str2.length(), (char[]) v90Var.c, i5);
                                int length3 = str2.length() + i5;
                                v90Var.b = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = (char[]) v90Var.c;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                v90Var.b = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        ((char[]) v90Var.c)[i5] = charAt;
                    }
                    i5 = i;
                }
                v90Var.f(i5, 1);
                ((char[]) v90Var.c)[i5] = '\"';
                v90Var.b = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        v90Var.b = i4 + 1;
    }

    public void e() {
    }

    public void f() {
    }
}
