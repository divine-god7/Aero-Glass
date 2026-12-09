package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class o70 extends q70 {
    public final byte[] q;
    public int r;
    public int s;
    public int t;
    public final int u;
    public int v;
    public int w = Integer.MAX_VALUE;

    public o70(byte[] bArr, int i, int i2, boolean z) {
        this.q = bArr;
        this.r = i2 + i;
        this.t = i;
        this.u = i;
    }

    @Override // defpackage.q70
    public final int A() {
        return G();
    }

    @Override // defpackage.q70
    public final long B() {
        return H();
    }

    @Override // defpackage.q70
    public final boolean C(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                K(8);
                return true;
            }
            if (i2 == 2) {
                K(G());
                return true;
            }
            if (i2 == 3) {
                D();
                a(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                return false;
            }
            if (i2 != 5) {
                throw fa2.b();
            }
            K(4);
            return true;
        }
        int i4 = this.r - this.t;
        byte[] bArr = this.q;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.t;
                this.t = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw fa2.c();
        }
        while (i3 < 10) {
            int i6 = this.t;
            if (i6 == this.r) {
                throw fa2.e();
            }
            this.t = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw fa2.c();
        return true;
    }

    public final int E() {
        int i = this.t;
        if (this.r - i < 4) {
            throw fa2.e();
        }
        this.t = i + 4;
        byte[] bArr = this.q;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long F() {
        int i = this.t;
        if (this.r - i < 8) {
            throw fa2.e();
        }
        this.t = i + 8;
        byte[] bArr = this.q;
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public final int G() {
        int i;
        int i2 = this.t;
        int i3 = this.r;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.q;
            byte b = bArr[i2];
            if (b >= 0) {
                this.t = i4;
                return b;
            }
            if (i3 - i4 >= 9) {
                int i5 = i2 + 2;
                int i6 = (bArr[i4] << 7) ^ b;
                if (i6 < 0) {
                    i = i6 ^ (-128);
                } else {
                    int i7 = i2 + 3;
                    int i8 = (bArr[i5] << 14) ^ i6;
                    if (i8 >= 0) {
                        i = i8 ^ 16256;
                    } else {
                        int i9 = i2 + 4;
                        int i10 = i8 ^ (bArr[i7] << 21);
                        if (i10 < 0) {
                            i = (-2080896) ^ i10;
                        } else {
                            i7 = i2 + 5;
                            byte b2 = bArr[i9];
                            int i11 = (i10 ^ (b2 << 28)) ^ 266354560;
                            if (b2 < 0) {
                                i9 = i2 + 6;
                                if (bArr[i7] < 0) {
                                    i7 = i2 + 7;
                                    if (bArr[i9] < 0) {
                                        i9 = i2 + 8;
                                        if (bArr[i7] < 0) {
                                            i7 = i2 + 9;
                                            if (bArr[i9] < 0) {
                                                int i12 = i2 + 10;
                                                if (bArr[i7] >= 0) {
                                                    i5 = i12;
                                                    i = i11;
                                                }
                                            }
                                        }
                                    }
                                }
                                i = i11;
                            }
                            i = i11;
                        }
                        i5 = i9;
                    }
                    i5 = i7;
                }
                this.t = i5;
                return i;
            }
        }
        return (int) I();
    }

    public final long H() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.t;
        int i2 = this.r;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.q;
            byte b = bArr[i];
            if (b >= 0) {
                this.t = i3;
                return b;
            }
            if (i2 - i3 >= 9) {
                int i4 = i + 2;
                int i5 = (bArr[i3] << 7) ^ b;
                if (i5 < 0) {
                    j = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = (bArr[i4] << 14) ^ i5;
                    if (i7 >= 0) {
                        j = i7 ^ 16256;
                        i4 = i6;
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j4 = (-2080896) ^ i9;
                        } else {
                            long j5 = i9;
                            i4 = i + 5;
                            long j6 = j5 ^ (bArr[i8] << 28);
                            if (j6 >= 0) {
                                j3 = 266354560;
                            } else {
                                i8 = i + 6;
                                long j7 = j6 ^ (bArr[i4] << 35);
                                if (j7 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i4 = i + 7;
                                    j6 = j7 ^ (bArr[i8] << 42);
                                    if (j6 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i8 = i + 8;
                                        j7 = j6 ^ (bArr[i4] << 49);
                                        if (j7 < 0) {
                                            j2 = -558586000294016L;
                                        } else {
                                            i4 = i + 9;
                                            long j8 = (j7 ^ (bArr[i8] << 56)) ^ 71499008037633920L;
                                            if (j8 < 0) {
                                                int i10 = i + 10;
                                                if (bArr[i4] >= 0) {
                                                    i4 = i10;
                                                }
                                            }
                                            j = j8;
                                        }
                                    }
                                }
                                j4 = j2 ^ j7;
                            }
                            j = j3 ^ j6;
                        }
                        i4 = i8;
                        j = j4;
                    }
                }
                this.t = i4;
                return j;
            }
        }
        return I();
    }

    public final long I() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            int i2 = this.t;
            if (i2 == this.r) {
                throw fa2.e();
            }
            this.t = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.q[i2] & 128) == 0) {
                return j;
            }
        }
        throw fa2.c();
    }

    public final void J() {
        int i = this.r + this.s;
        this.r = i;
        int i2 = i - this.u;
        int i3 = this.w;
        if (i2 <= i3) {
            this.s = 0;
            return;
        }
        int i4 = i2 - i3;
        this.s = i4;
        this.r = i - i4;
    }

    public final void K(int i) {
        if (i >= 0) {
            int i2 = this.r;
            int i3 = this.t;
            if (i <= i2 - i3) {
                this.t = i3 + i;
                return;
            }
        }
        if (i >= 0) {
            throw fa2.e();
        }
        throw fa2.d();
    }

    @Override // defpackage.q70
    public final void a(int i) {
        if (this.v != i) {
            throw new fa2("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.q70
    public final int c() {
        return this.t - this.u;
    }

    @Override // defpackage.q70
    public final boolean d() {
        return this.t == this.r;
    }

    @Override // defpackage.q70
    public final void i(int i) {
        this.w = i;
        J();
    }

    @Override // defpackage.q70
    public final int j(int i) {
        if (i < 0) {
            throw fa2.d();
        }
        int c = c() + i;
        if (c < 0) {
            throw new fa2("Failed to parse the message.");
        }
        int i2 = this.w;
        if (c > i2) {
            throw fa2.e();
        }
        this.w = c;
        J();
        return i2;
    }

    @Override // defpackage.q70
    public final boolean k() {
        return H() != 0;
    }

    @Override // defpackage.q70
    public final i20 l() {
        byte[] bArr;
        int G = G();
        byte[] bArr2 = this.q;
        if (G > 0) {
            int i = this.r;
            int i2 = this.t;
            if (G <= i - i2) {
                i20 e = i20.e(bArr2, i2, G);
                this.t += G;
                return e;
            }
        }
        if (G == 0) {
            return i20.q;
        }
        if (G > 0) {
            int i3 = this.r;
            int i4 = this.t;
            if (G <= i3 - i4) {
                int i5 = G + i4;
                this.t = i5;
                bArr = Arrays.copyOfRange(bArr2, i4, i5);
                i20 i20Var = i20.q;
                return new i20(bArr);
            }
        }
        if (G > 0) {
            throw fa2.e();
        }
        if (G != 0) {
            throw fa2.d();
        }
        bArr = k92.b;
        i20 i20Var2 = i20.q;
        return new i20(bArr);
    }

    @Override // defpackage.q70
    public final double m() {
        return Double.longBitsToDouble(F());
    }

    @Override // defpackage.q70
    public final int n() {
        return G();
    }

    @Override // defpackage.q70
    public final int o() {
        return E();
    }

    @Override // defpackage.q70
    public final long p() {
        return F();
    }

    @Override // defpackage.q70
    public final float q() {
        return Float.intBitsToFloat(E());
    }

    @Override // defpackage.q70
    public final int r() {
        return G();
    }

    @Override // defpackage.q70
    public final long s() {
        return H();
    }

    @Override // defpackage.q70
    public final int t() {
        return E();
    }

    @Override // defpackage.q70
    public final long u() {
        return F();
    }

    @Override // defpackage.q70
    public final int v() {
        int G = G();
        return (-(G & 1)) ^ (G >>> 1);
    }

    @Override // defpackage.q70
    public final long w() {
        long H = H();
        return (-(H & 1)) ^ (H >>> 1);
    }

    @Override // defpackage.q70
    public final String x() {
        int G = G();
        if (G > 0) {
            int i = this.r;
            int i2 = this.t;
            if (G <= i - i2) {
                String str = new String(this.q, i2, G, k92.a);
                this.t += G;
                return str;
            }
        }
        if (G == 0) {
            return "";
        }
        if (G < 0) {
            throw fa2.d();
        }
        throw fa2.e();
    }

    @Override // defpackage.q70
    public final String y() {
        int G = G();
        if (G > 0) {
            int i = this.r;
            int i2 = this.t;
            if (G <= i - i2) {
                String b = y55.a.b(this.q, i2, G);
                this.t += G;
                return b;
            }
        }
        if (G == 0) {
            return "";
        }
        if (G <= 0) {
            throw fa2.d();
        }
        throw fa2.e();
    }

    @Override // defpackage.q70
    public final int z() {
        if (d()) {
            this.v = 0;
            return 0;
        }
        int G = G();
        this.v = G;
        if ((G >>> 3) != 0) {
            return G;
        }
        throw new fa2("Protocol message contained an invalid tag (zero).");
    }
}
