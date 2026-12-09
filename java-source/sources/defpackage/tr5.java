package defpackage;

import java.io.OutputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tr5 extends ur5 {
    public final byte[] p;
    public final int q;
    public int r;
    public final OutputStream s;

    public tr5(OutputStream outputStream, int i) {
        if (outputStream == null) {
            kp.t("out");
            throw null;
        }
        this.s = outputStream;
        if (i < 0) {
            kp.q("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.p = bArr;
        this.q = bArr.length;
    }

    @Override // defpackage.ur5
    public final void A(int i, long j) {
        W(20);
        Y(i << 3);
        S(j);
    }

    @Override // defpackage.ur5
    public final void C(int i, long j) {
        W(18);
        Y((i << 3) | 1);
        U(j);
    }

    @Override // defpackage.ur5
    public final void D(int i, boolean z) {
        W(11);
        Y(i << 3);
        int i2 = this.r;
        this.p[i2] = z ? (byte) 1 : (byte) 0;
        this.r = i2 + 1;
    }

    @Override // defpackage.ur5
    public final void E(int i, String str) {
        M((i << 3) | 2);
        Q(str);
    }

    @Override // defpackage.ur5
    public final void F(int i, ir5 ir5Var) {
        M((i << 3) | 2);
        H(ir5Var);
    }

    @Override // defpackage.ur5
    public final void H(ir5 ir5Var) {
        M(ir5Var.d());
        ir5Var.h(this);
    }

    @Override // defpackage.ur5
    public final void I(int i, byte[] bArr) {
        M(i);
        V(bArr, 0, i);
    }

    @Override // defpackage.ur5
    public final void J(br5 br5Var) {
        M(((ds5) br5Var).c(null));
        ((ds5) br5Var).f(this);
    }

    @Override // defpackage.ur5
    public final void K(byte b) {
        if (this.r == this.q) {
            X();
        }
        int i = this.r;
        this.p[i] = b;
        this.r = i + 1;
    }

    @Override // defpackage.ur5
    public final void L(int i) {
        if (i >= 0) {
            M(i);
        } else {
            O(i);
        }
    }

    @Override // defpackage.ur5
    public final void M(int i) {
        W(5);
        Y(i);
    }

    @Override // defpackage.ur5
    public final void N(int i) {
        W(4);
        T(i);
    }

    @Override // defpackage.ur5
    public final void O(long j) {
        W(10);
        S(j);
    }

    @Override // defpackage.ur5
    public final void P(long j) {
        W(8);
        U(j);
    }

    @Override // defpackage.ur5
    public final void Q(String str) {
        int length = str.length() * 3;
        int d = ge.d(length, 9, 352) >>> 6;
        int i = d + length;
        int i2 = this.q;
        if (i > i2) {
            byte[] bArr = new byte[length];
            int c = vt5.c(str, bArr, 0, length);
            M(c);
            V(bArr, 0, c);
            return;
        }
        if (i > i2 - this.r) {
            X();
        }
        int numberOfLeadingZeros = Integer.numberOfLeadingZeros(str.length()) * 9;
        int i3 = this.r;
        int i4 = (352 - numberOfLeadingZeros) >>> 6;
        byte[] bArr2 = this.p;
        try {
            if (i4 == d) {
                int i5 = i3 + i4;
                this.r = i5;
                int c2 = vt5.c(str, bArr2, i5, i2 - i5);
                this.r = i3;
                Y((c2 - i3) - i4);
                this.r = c2;
            } else {
                int b = vt5.b(str);
                Y(b);
                this.r = vt5.c(str, bArr2, this.r, b);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new s70(e);
        }
    }

    public final void S(long j) {
        int i = this.r;
        int i2 = i + 1;
        long j2 = j & (-128);
        int i3 = (int) j;
        byte[] bArr = this.p;
        if (j2 == 0) {
            bArr[i] = (byte) i3;
            this.r = i2;
            return;
        }
        int i4 = i + 2;
        bArr[i] = (byte) (i3 | 128);
        long j3 = j >>> 7;
        long j4 = j3 & (-128);
        int i5 = (int) j3;
        if (j4 == 0) {
            bArr[i2] = (byte) i5;
            this.r = i4;
            return;
        }
        int i6 = i + 3;
        bArr[i2] = (byte) (i5 | 128);
        long j5 = j >>> 14;
        long j6 = j5 & (-128);
        int i7 = (int) j5;
        if (j6 == 0) {
            bArr[i4] = (byte) i7;
            this.r = i6;
            return;
        }
        int i8 = i + 4;
        bArr[i4] = (byte) (i7 | 128);
        long j7 = j >>> 21;
        long j8 = j7 & (-128);
        int i9 = (int) j7;
        if (j8 == 0) {
            bArr[i6] = (byte) i9;
            this.r = i8;
            return;
        }
        int i10 = i + 5;
        bArr[i6] = (byte) (i9 | 128);
        long j9 = j >>> 28;
        long j10 = j9 & (-128);
        int i11 = (int) j9;
        if (j10 == 0) {
            bArr[i8] = (byte) i11;
            this.r = i10;
            return;
        }
        int i12 = i + 6;
        bArr[i8] = (byte) (i11 | 128);
        long j11 = j >>> 35;
        long j12 = j11 & (-128);
        int i13 = (int) j11;
        if (j12 == 0) {
            bArr[i10] = (byte) i13;
            this.r = i12;
            return;
        }
        int i14 = i + 7;
        bArr[i10] = (byte) (i13 | 128);
        long j13 = j >>> 42;
        long j14 = j13 & (-128);
        int i15 = (int) j13;
        if (j14 == 0) {
            bArr[i12] = (byte) i15;
            this.r = i14;
            return;
        }
        int i16 = i + 8;
        bArr[i12] = (byte) (i15 | 128);
        long j15 = j >>> 49;
        long j16 = j15 & (-128);
        int i17 = (int) j15;
        if (j16 == 0) {
            bArr[i14] = (byte) i17;
            this.r = i16;
            return;
        }
        int i18 = i + 9;
        bArr[i14] = (byte) (i17 | 128);
        long j17 = j >>> 56;
        int i19 = (int) j17;
        if ((j17 & (-128)) == 0) {
            bArr[i16] = (byte) i19;
            this.r = i18;
        } else {
            bArr[i16] = (byte) (i19 | 128);
            bArr[i18] = (byte) (j >>> 63);
            this.r = i + 10;
        }
    }

    public final void T(int i) {
        int i2 = this.r;
        byte[] bArr = this.p;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.r = i2 + 4;
    }

    public final void U(long j) {
        int i = this.r;
        byte[] bArr = this.p;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.r = i + 8;
    }

    public final void V(byte[] bArr, int i, int i2) {
        int i3 = this.r;
        int i4 = this.q;
        int i5 = i4 - i3;
        byte[] bArr2 = this.p;
        if (i5 >= i2) {
            System.arraycopy(bArr, i, bArr2, i3, i2);
            this.r += i2;
            return;
        }
        System.arraycopy(bArr, i, bArr2, i3, i5);
        int i6 = i + i5;
        this.r = i4;
        X();
        int i7 = i2 - i5;
        if (i7 > i4) {
            this.s.write(bArr, i6, i7);
        } else {
            System.arraycopy(bArr, i6, bArr2, 0, i7);
            this.r = i7;
        }
    }

    public final void W(int i) {
        if (this.q - this.r < i) {
            X();
        }
    }

    public final void X() {
        this.s.write(this.p, 0, this.r);
        this.r = 0;
    }

    public final void Y(int i) {
        int i2 = this.r;
        int i3 = i2 + 1;
        int i4 = i & (-128);
        byte[] bArr = this.p;
        if (i4 == 0) {
            bArr[i2] = (byte) i;
            this.r = i3;
            return;
        }
        int i5 = i2 + 2;
        bArr[i2] = (byte) (i | 128);
        int i6 = i >>> 7;
        if ((i6 & (-128)) == 0) {
            bArr[i3] = (byte) i6;
            this.r = i5;
            return;
        }
        int i7 = i2 + 3;
        bArr[i3] = (byte) (i6 | 128);
        int i8 = i >>> 14;
        if ((i8 & (-128)) == 0) {
            bArr[i5] = (byte) i8;
            this.r = i7;
            return;
        }
        int i9 = i2 + 4;
        bArr[i5] = (byte) (i8 | 128);
        int i10 = i >>> 21;
        if ((i10 & (-128)) == 0) {
            bArr[i7] = (byte) i10;
            this.r = i9;
        } else {
            bArr[i7] = (byte) (i10 | 128);
            bArr[i9] = (byte) (i >>> 28);
            this.r = i2 + 5;
        }
    }

    @Override // defpackage.ur5
    public final void m(byte[] bArr, int i, int i2) {
        V(bArr, i, i2);
    }

    @Override // defpackage.ur5
    public final void p(int i, int i2) {
        M((i << 3) | i2);
    }

    @Override // defpackage.ur5
    public final void t(int i, int i2) {
        W(20);
        Y(i << 3);
        if (i2 >= 0) {
            Y(i2);
        } else {
            S(i2);
        }
    }

    @Override // defpackage.ur5
    public final void v(int i, int i2) {
        W(20);
        Y(i << 3);
        Y(i2);
    }

    @Override // defpackage.ur5
    public final void z(int i, int i2) {
        W(14);
        Y((i << 3) | 5);
        T(i2);
    }
}
