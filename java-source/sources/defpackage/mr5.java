package defpackage;

import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mr5 extends ur5 {
    public final byte[] p;
    public final int q;
    public int r;

    public mr5(int i, byte[] bArr) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            kp.q(ru3.i(length, i, "Array range is invalid. Buffer.length=", ", offset=0, length="));
            throw null;
        }
        this.p = bArr;
        this.r = 0;
        this.q = i;
    }

    @Override // defpackage.ur5
    public final void A(int i, long j) {
        M(i << 3);
        O(j);
    }

    @Override // defpackage.ur5
    public final void C(int i, long j) {
        M((i << 3) | 1);
        P(j);
    }

    @Override // defpackage.ur5
    public final void D(int i, boolean z) {
        M(i << 3);
        K(z ? (byte) 1 : (byte) 0);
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
        S(bArr, 0, i);
    }

    @Override // defpackage.ur5
    public final void J(br5 br5Var) {
        M(((ds5) br5Var).c(null));
        ((ds5) br5Var).f(this);
    }

    @Override // defpackage.ur5
    public final void K(byte b) {
        int i = this.r;
        try {
            int i2 = i + 1;
            try {
                this.p[i] = b;
                this.r = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new s70(i, this.q, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // defpackage.ur5
    public final void L(int i) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i >= 0) {
            M(i);
            return;
        }
        int i2 = this.r;
        try {
            byte[] bArr = this.p;
            long j = i;
            int i3 = i2 + 1;
            try {
                bArr[i2] = (byte) (((int) j) | 128);
                int i4 = i2 + 2;
                try {
                    bArr[i3] = (byte) (((int) (j >>> 7)) | 128);
                    int i5 = i2 + 3;
                    bArr[i4] = (byte) (((int) (j >>> 14)) | 128);
                    i4 = i2 + 4;
                    bArr[i5] = (byte) (((int) (j >>> 21)) | 128);
                    int i6 = i2 + 5;
                    bArr[i4] = (byte) (((int) (j >>> 28)) | 128);
                    int i7 = i2 + 6;
                    try {
                        bArr[i6] = -1;
                        int i8 = i2 + 7;
                        bArr[i7] = -1;
                        i7 = i2 + 8;
                        bArr[i8] = -1;
                        i3 = i2 + 9;
                        bArr[i7] = -1;
                        i2 += 10;
                        bArr[i3] = 1;
                        this.r = i2;
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i2 = i7;
                        throw new s70(i2, this.q, 10, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i2 = i4;
                }
            } catch (IndexOutOfBoundsException e3) {
                i2 = i3;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    @Override // defpackage.ur5
    public final void M(int i) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i2 = this.r;
        int i3 = i & (-128);
        byte[] bArr = this.p;
        try {
            if (i3 == 0) {
                int i4 = i2 + 1;
                bArr[i2] = (byte) i;
                this.r = i4;
                return;
            }
            int i5 = i2 + 1;
            bArr[i2] = (byte) (i | 128);
            int i6 = i >>> 7;
            try {
                if ((i6 & (-128)) == 0) {
                    int i7 = i2 + 2;
                    bArr[i5] = (byte) i6;
                    this.r = i7;
                    return;
                }
                int i8 = i2 + 2;
                try {
                    bArr[i5] = (byte) (i6 | 128);
                    int i9 = i >>> 14;
                    if ((i9 & (-128)) == 0) {
                        int i10 = i2 + 3;
                        bArr[i8] = (byte) i9;
                        this.r = i10;
                        return;
                    }
                    int i11 = i2 + 3;
                    try {
                        bArr[i8] = (byte) (i9 | 128);
                        int i12 = i >>> 21;
                        if ((i12 & (-128)) == 0) {
                            int i13 = i2 + 4;
                            bArr[i11] = (byte) i12;
                            this.r = i13;
                        } else {
                            i8 = i2 + 4;
                            bArr[i11] = (byte) (i12 | 128);
                            int i14 = i2 + 5;
                            bArr[i8] = (byte) (i >>> 28);
                            this.r = i14;
                        }
                    } catch (IndexOutOfBoundsException e) {
                        indexOutOfBoundsException = e;
                        i3 = i11;
                        throw new s70(i3, this.q, 1, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e2) {
                    indexOutOfBoundsException = e2;
                    i3 = i8;
                }
            } catch (IndexOutOfBoundsException e3) {
                i3 = i;
                indexOutOfBoundsException = e3;
            }
        } catch (IndexOutOfBoundsException e4) {
            indexOutOfBoundsException = e4;
        }
    }

    @Override // defpackage.ur5
    public final void N(int i) {
        int i2 = this.r;
        try {
            byte[] bArr = this.p;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.r = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new s70(i2, this.q, 4, e);
        }
    }

    @Override // defpackage.ur5
    public final void O(long j) {
        long j2 = j & (-128);
        int i = this.r;
        byte[] bArr = this.p;
        try {
            if (j2 == 0) {
                bArr[i] = (byte) j;
                this.r = i + 1;
                return;
            }
            bArr[i] = (byte) (((int) j) | 128);
            int i2 = i + 1;
            long j3 = j >>> 7;
            long j4 = j3 & (-128);
            int i3 = (int) j3;
            if (j4 == 0) {
                bArr[i2] = (byte) i3;
                this.r = i + 2;
                return;
            }
            bArr[i2] = (byte) (i3 | 128);
            int i4 = i + 2;
            long j5 = j >>> 14;
            long j6 = j5 & (-128);
            int i5 = (int) j5;
            if (j6 == 0) {
                bArr[i4] = (byte) i5;
                this.r = i + 3;
                return;
            }
            bArr[i4] = (byte) (i5 | 128);
            int i6 = i + 3;
            long j7 = j >>> 21;
            long j8 = j7 & (-128);
            int i7 = (int) j7;
            if (j8 == 0) {
                bArr[i6] = (byte) i7;
                this.r = i + 4;
                return;
            }
            bArr[i6] = (byte) (i7 | 128);
            int i8 = i + 4;
            long j9 = j >>> 28;
            long j10 = j9 & (-128);
            int i9 = (int) j9;
            if (j10 == 0) {
                bArr[i8] = (byte) i9;
                this.r = i + 5;
                return;
            }
            bArr[i8] = (byte) (i9 | 128);
            int i10 = i + 5;
            long j11 = j >>> 35;
            long j12 = j11 & (-128);
            int i11 = (int) j11;
            if (j12 == 0) {
                bArr[i10] = (byte) i11;
                this.r = i + 6;
                return;
            }
            bArr[i10] = (byte) (i11 | 128);
            int i12 = i + 6;
            long j13 = j >>> 42;
            long j14 = j13 & (-128);
            int i13 = (int) j13;
            if (j14 == 0) {
                bArr[i12] = (byte) i13;
                this.r = i + 7;
                return;
            }
            bArr[i12] = (byte) (i13 | 128);
            int i14 = i + 7;
            long j15 = j >>> 49;
            long j16 = j15 & (-128);
            int i15 = (int) j15;
            if (j16 == 0) {
                bArr[i14] = (byte) i15;
                this.r = i + 8;
                return;
            }
            bArr[i14] = (byte) (i15 | 128);
            int i16 = i + 8;
            long j17 = j >>> 56;
            int i17 = (int) j17;
            if (((-128) & j17) == 0) {
                bArr[i16] = (byte) i17;
                this.r = i + 9;
            } else {
                bArr[i16] = (byte) (i17 | 128);
                bArr[i + 9] = (byte) (j >>> 63);
                this.r = i + 10;
            }
        } catch (IndexOutOfBoundsException e) {
            throw new s70(i, this.q, 1, e);
        }
    }

    @Override // defpackage.ur5
    public final void P(long j) {
        int i = this.r;
        try {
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
        } catch (IndexOutOfBoundsException e) {
            throw new s70(i, this.q, 8, e);
        }
    }

    @Override // defpackage.ur5
    public final void Q(String str) {
        int i = vt5.a;
        int i2 = this.r;
        try {
            int numberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i3 = i2 + numberOfLeadingZeros;
            this.r = i3;
            byte[] bArr = this.p;
            int c = (vt5.c(str, bArr, i3, bArr.length - i3) - i2) - numberOfLeadingZeros;
            int numberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(c) * 9)) >>> 6;
            if (numberOfLeadingZeros2 != numberOfLeadingZeros) {
                System.arraycopy(bArr, i3, bArr, i2 + numberOfLeadingZeros2, c);
            }
            this.r = i2;
            M(c);
            this.r = i2 + numberOfLeadingZeros2 + c;
        } catch (IndexOutOfBoundsException e) {
            throw new s70(e);
        }
    }

    @Override // defpackage.ur5
    public final int R() {
        return this.q - this.r;
    }

    public final void S(byte[] bArr, int i, int i2) {
        try {
            System.arraycopy(bArr, i, this.p, this.r, i2);
            this.r += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new s70(this.r, this.q, i2, e);
        }
    }

    @Override // defpackage.ur5
    public final void m(byte[] bArr, int i, int i2) {
        S(bArr, i, i2);
    }

    @Override // defpackage.ur5
    public final void p(int i, int i2) {
        M((i << 3) | i2);
    }

    @Override // defpackage.ur5
    public final void t(int i, int i2) {
        M(i << 3);
        L(i2);
    }

    @Override // defpackage.ur5
    public final void v(int i, int i2) {
        M(i << 3);
        M(i2);
    }

    @Override // defpackage.ur5
    public final void z(int i, int i2) {
        M((i << 3) | 5);
        N(i2);
    }
}
