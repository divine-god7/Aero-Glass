package defpackage;

import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class t70 {
    public static final Logger f = Logger.getLogger(t70.class.getName());
    public static final boolean g = h55.e;
    public k44 a;
    public final byte[] b;
    public final int c;
    public int d;
    public final l45 e;

    public t70(l45 l45Var, int i) {
        if (i < 0) {
            kp.q("bufferSize must be >= 0");
            throw null;
        }
        int max = Math.max(i, 20);
        this.b = new byte[max];
        this.c = max;
        this.e = l45Var;
    }

    public static int A(int i) {
        return H((i >> 31) ^ (i << 1));
    }

    public static int B(int i, long j) {
        return C(j) + F(i);
    }

    public static int C(long j) {
        return J((j >> 63) ^ (j << 1));
    }

    public static int D(int i, String str) {
        return E(str) + F(i);
    }

    public static int E(String str) {
        int length;
        try {
            length = y55.a(str);
        } catch (x55 unused) {
            length = str.getBytes(k92.a).length;
        }
        return H(length) + length;
    }

    public static int F(int i) {
        return H(i << 3);
    }

    public static int G(int i, int i2) {
        return H(i2) + F(i);
    }

    public static int H(int i) {
        return ge.d(i, 9, 352) >>> 6;
    }

    public static int I(int i, long j) {
        return J(j) + F(i);
    }

    public static int J(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public static t70 N(l45 l45Var, int i) {
        return new t70(l45Var, i);
    }

    public static int f(int i) {
        return F(i) + 1;
    }

    public static int g(int i, i20 i20Var) {
        return h(i20Var) + F(i);
    }

    public static int h(i20 i20Var) {
        int size = i20Var.size();
        return H(size) + size;
    }

    public static int i(int i) {
        return F(i) + 8;
    }

    public static int j(int i, int i2) {
        return J(i2) + F(i);
    }

    public static int k(int i) {
        return J(i);
    }

    public static int l(int i) {
        return F(i) + 4;
    }

    public static int m(int i) {
        return F(i) + 8;
    }

    public static int n(int i) {
        return F(i) + 4;
    }

    public static int o(int i, p0 p0Var, z64 z64Var) {
        return p0Var.a(z64Var) + (F(i) * 2);
    }

    public static int p(int i, int i2) {
        return J(i2) + F(i);
    }

    public static int q(int i) {
        return J(i);
    }

    public static int r(int i, long j) {
        return J(j) + F(i);
    }

    public static int s(long j) {
        return J(j);
    }

    public static int t(int i) {
        return H(i) + i;
    }

    public static int u(int i, p0 p0Var, z64 z64Var) {
        return v(p0Var, z64Var) + F(i);
    }

    public static int v(p0 p0Var, z64 z64Var) {
        int a = p0Var.a(z64Var);
        return H(a) + a;
    }

    public static int w(int i) {
        if (i > 4096) {
            return 4096;
        }
        return i;
    }

    public static int x(int i) {
        return F(i) + 4;
    }

    public static int y(int i) {
        return F(i) + 8;
    }

    public static int z(int i, int i2) {
        return A(i2) + F(i);
    }

    public final void K() {
        this.e.write(this.b, 0, this.d);
        this.d = 0;
    }

    public final void L() {
        if (this.d > 0) {
            K();
        }
    }

    public final void M(int i) {
        if (this.c - this.d < i) {
            K();
        }
    }

    public final void O(byte b) {
        if (this.d == this.c) {
            K();
        }
        int i = this.d;
        this.d = i + 1;
        this.b[i] = b;
    }

    public final void P(byte[] bArr, int i, int i2) {
        int i3 = this.d;
        int i4 = this.c;
        int i5 = i4 - i3;
        byte[] bArr2 = this.b;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.d += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        int i7 = i2 - i5;
        this.d = i4;
        K();
        if (i7 > i4) {
            this.e.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.d = i7;
        }
    }

    public final void Q(int i, boolean z) {
        M(11);
        c(i, 0);
        byte b = z ? (byte) 1 : (byte) 0;
        int i2 = this.d;
        this.d = i2 + 1;
        this.b[i2] = b;
    }

    public final void R(int i, i20 i20Var) {
        c0(i, 2);
        S(i20Var);
    }

    public final void S(i20 i20Var) {
        e0(i20Var.size());
        Z(i20Var.p, i20Var.h(), i20Var.size());
    }

    public final void T(int i, int i2) {
        M(14);
        c(i, 5);
        a(i2);
    }

    public final void U(int i) {
        M(4);
        a(i);
    }

    public final void V(int i, long j) {
        M(18);
        c(i, 1);
        b(j);
    }

    public final void W(long j) {
        M(8);
        b(j);
    }

    public final void X(int i, int i2) {
        M(20);
        c(i, 0);
        if (i2 >= 0) {
            d(i2);
        } else {
            e(i2);
        }
    }

    public final void Y(int i) {
        if (i >= 0) {
            e0(i);
        } else {
            g0(i);
        }
    }

    public final void Z(byte[] bArr, int i, int i2) {
        P(bArr, i, i2);
    }

    public final void a(int i) {
        int i2 = this.d;
        int i3 = i2 + 1;
        this.d = i3;
        byte[] bArr = this.b;
        bArr[i2] = (byte) (i & 255);
        int i4 = i2 + 2;
        this.d = i4;
        bArr[i3] = (byte) ((i >> 8) & 255);
        int i5 = i2 + 3;
        this.d = i5;
        bArr[i4] = (byte) ((i >> 16) & 255);
        this.d = i2 + 4;
        bArr[i5] = (byte) ((i >> 24) & 255);
    }

    public final void a0(int i, String str) {
        c0(i, 2);
        b0(str);
    }

    public final void b(long j) {
        int i = this.d;
        int i2 = i + 1;
        this.d = i2;
        byte[] bArr = this.b;
        bArr[i] = (byte) (j & 255);
        int i3 = i + 2;
        this.d = i3;
        bArr[i2] = (byte) ((j >> 8) & 255);
        int i4 = i + 3;
        this.d = i4;
        bArr[i3] = (byte) ((j >> 16) & 255);
        int i5 = i + 4;
        this.d = i5;
        bArr[i4] = (byte) (255 & (j >> 24));
        int i6 = i + 5;
        this.d = i6;
        bArr[i5] = (byte) (((int) (j >> 32)) & 255);
        int i7 = i + 6;
        this.d = i7;
        bArr[i6] = (byte) (((int) (j >> 40)) & 255);
        int i8 = i + 7;
        this.d = i8;
        bArr[i7] = (byte) (((int) (j >> 48)) & 255);
        this.d = i + 8;
        bArr[i8] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void b0(String str) {
        try {
            int length = str.length() * 3;
            int H = H(length);
            int i = H + length;
            int i2 = this.c;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int c = y55.a.c(str, bArr, 0, length);
                e0(c);
                P(bArr, 0, c);
                return;
            }
            if (i > i2 - this.d) {
                K();
            }
            int H2 = H(str.length());
            int i3 = this.d;
            byte[] bArr2 = this.b;
            try {
                if (H2 == H) {
                    int i4 = i3 + H2;
                    this.d = i4;
                    int c2 = y55.a.c(str, bArr2, i4, i2 - i4);
                    this.d = i3;
                    d((c2 - i3) - H2);
                    this.d = c2;
                } else {
                    int a = y55.a(str);
                    d(a);
                    this.d = y55.a.c(str, bArr2, this.d, a);
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new s70(e);
            } catch (x55 e2) {
                this.d = i3;
                throw e2;
            }
        } catch (x55 e3) {
            f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(k92.a);
            try {
                e0(bytes.length);
                Z(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e4) {
                throw new s70(e4);
            }
        }
    }

    public final void c(int i, int i2) {
        d((i << 3) | i2);
    }

    public final void c0(int i, int i2) {
        e0((i << 3) | i2);
    }

    public final void d(int i) {
        boolean z = g;
        byte[] bArr = this.b;
        if (z) {
            while (true) {
                int i2 = i & (-128);
                int i3 = this.d;
                if (i2 == 0) {
                    this.d = i3 + 1;
                    h55.j(bArr, i3, (byte) i);
                    return;
                } else {
                    this.d = i3 + 1;
                    h55.j(bArr, i3, (byte) ((i | 128) & 255));
                    i >>>= 7;
                }
            }
        } else {
            while (true) {
                int i4 = i & (-128);
                int i5 = this.d;
                if (i4 == 0) {
                    this.d = i5 + 1;
                    bArr[i5] = (byte) i;
                    return;
                } else {
                    this.d = i5 + 1;
                    bArr[i5] = (byte) ((i | 128) & 255);
                    i >>>= 7;
                }
            }
        }
    }

    public final void d0(int i, int i2) {
        M(20);
        c(i, 0);
        d(i2);
    }

    public final void e(long j) {
        boolean z = g;
        byte[] bArr = this.b;
        if (z) {
            while (true) {
                long j2 = j & (-128);
                int i = this.d;
                if (j2 == 0) {
                    this.d = i + 1;
                    h55.j(bArr, i, (byte) j);
                    return;
                } else {
                    this.d = i + 1;
                    h55.j(bArr, i, (byte) ((((int) j) | 128) & 255));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                long j3 = j & (-128);
                int i2 = this.d;
                if (j3 == 0) {
                    this.d = i2 + 1;
                    bArr[i2] = (byte) j;
                    return;
                } else {
                    this.d = i2 + 1;
                    bArr[i2] = (byte) ((((int) j) | 128) & 255);
                    j >>>= 7;
                }
            }
        }
    }

    public final void e0(int i) {
        M(5);
        d(i);
    }

    public final void f0(int i, long j) {
        M(20);
        c(i, 0);
        e(j);
    }

    public final void g0(long j) {
        M(10);
        e(j);
    }
}
