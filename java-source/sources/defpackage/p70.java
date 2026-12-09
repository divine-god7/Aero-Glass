package defpackage;

import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class p70 extends q70 {
    public final FileInputStream q;
    public final byte[] r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x = Integer.MAX_VALUE;

    public p70(FileInputStream fileInputStream) {
        Charset charset = k92.a;
        this.q = fileInputStream;
        this.r = new byte[4096];
        this.s = 0;
        this.u = 0;
        this.w = 0;
    }

    @Override // defpackage.q70
    public final int A() {
        return J();
    }

    @Override // defpackage.q70
    public final long B() {
        return K();
    }

    @Override // defpackage.q70
    public final boolean C(int i) {
        int i2 = i & 7;
        int i3 = 0;
        if (i2 != 0) {
            if (i2 == 1) {
                O(8);
                return true;
            }
            if (i2 == 2) {
                O(J());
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
            O(4);
            return true;
        }
        int i4 = this.s - this.u;
        byte[] bArr = this.r;
        if (i4 >= 10) {
            while (i3 < 10) {
                int i5 = this.u;
                this.u = i5 + 1;
                if (bArr[i5] < 0) {
                    i3++;
                }
            }
            throw fa2.c();
        }
        while (i3 < 10) {
            if (this.u == this.s) {
                N(1);
            }
            int i6 = this.u;
            this.u = i6 + 1;
            if (bArr[i6] < 0) {
                i3++;
            }
        }
        throw fa2.c();
        return true;
    }

    public final byte[] E(int i) {
        byte[] F = F(i);
        if (F != null) {
            return F;
        }
        int i2 = this.u;
        int i3 = this.s;
        int i4 = i3 - i2;
        this.w += i3;
        this.u = 0;
        this.s = 0;
        ArrayList G = G(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.r, i2, bArr, 0, i4);
        int size = G.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = G.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            System.arraycopy(bArr2, 0, bArr, i4, bArr2.length);
            i4 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] F(int i) {
        if (i == 0) {
            return k92.b;
        }
        if (i < 0) {
            throw fa2.d();
        }
        int i2 = this.w;
        int i3 = this.u;
        int i4 = i2 + i3 + i;
        if (i4 - Integer.MAX_VALUE > 0) {
            throw new fa2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i5 = this.x;
        if (i4 > i5) {
            O((i5 - i2) - i3);
            throw fa2.e();
        }
        int i6 = this.s - i3;
        int i7 = i - i6;
        FileInputStream fileInputStream = this.q;
        if (i7 >= 4096) {
            try {
                if (i7 > fileInputStream.available()) {
                    return null;
                }
            } catch (fa2 e) {
                e.o = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.r, this.u, bArr, 0, i6);
        this.w += this.s;
        this.u = 0;
        this.s = 0;
        while (i6 < i) {
            try {
                int read = fileInputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    throw fa2.e();
                }
                this.w += read;
                i6 += read;
            } catch (fa2 e2) {
                e2.o = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList G(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                int read = this.q.read(bArr, i2, min - i2);
                if (read == -1) {
                    throw fa2.e();
                }
                this.w += read;
                i2 += read;
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int H() {
        int i = this.u;
        if (this.s - i < 4) {
            N(4);
            i = this.u;
        }
        this.u = i + 4;
        byte[] bArr = this.r;
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final long I() {
        int i = this.u;
        if (this.s - i < 8) {
            N(8);
            i = this.u;
        }
        this.u = i + 8;
        byte[] bArr = this.r;
        return ((bArr[i + 1] & 255) << 8) | (bArr[i] & 255) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 3] & 255) << 24) | ((bArr[i + 4] & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48) | ((bArr[i + 7] & 255) << 56);
    }

    public final int J() {
        int i;
        int i2 = this.u;
        int i3 = this.s;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.r;
            byte b = bArr[i2];
            if (b >= 0) {
                this.u = i4;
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
                this.u = i5;
                return i;
            }
        }
        return (int) L();
    }

    public final long K() {
        long j;
        long j2;
        long j3;
        long j4;
        int i = this.u;
        int i2 = this.s;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.r;
            byte b = bArr[i];
            if (b >= 0) {
                this.u = i3;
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
                this.u = i4;
                return j;
            }
        }
        return L();
    }

    public final long L() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.u == this.s) {
                N(1);
            }
            int i2 = this.u;
            this.u = i2 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i;
            if ((this.r[i2] & 128) == 0) {
                return j;
            }
        }
        throw fa2.c();
    }

    public final void M() {
        int i = this.s + this.t;
        this.s = i;
        int i2 = this.w + i;
        int i3 = this.x;
        if (i2 <= i3) {
            this.t = 0;
            return;
        }
        int i4 = i2 - i3;
        this.t = i4;
        this.s = i - i4;
    }

    public final void N(int i) {
        if (P(i)) {
            return;
        }
        if (i <= (Integer.MAX_VALUE - this.w) - this.u) {
            throw fa2.e();
        }
        throw new fa2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void O(int i) {
        int i2 = this.s;
        int i3 = this.u;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.u = i3 + i;
            return;
        }
        FileInputStream fileInputStream = this.q;
        if (i < 0) {
            throw fa2.d();
        }
        int i5 = this.w;
        int i6 = i5 + i3;
        int i7 = i6 + i;
        int i8 = this.x;
        if (i7 > i8) {
            O((i8 - i5) - i3);
            throw fa2.e();
        }
        this.w = i6;
        this.s = 0;
        this.u = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long skip = fileInputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i4 += (int) skip;
                    }
                } catch (fa2 e) {
                    e.o = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.w += i4;
                M();
                throw th;
            }
        }
        this.w += i4;
        M();
        if (i4 >= i) {
            return;
        }
        int i9 = this.s;
        int i10 = i9 - this.u;
        this.u = i9;
        N(1);
        while (true) {
            int i11 = i - i10;
            int i12 = this.s;
            if (i11 <= i12) {
                this.u = i11;
                return;
            } else {
                i10 += i12;
                this.u = i12;
                N(1);
            }
        }
    }

    public final boolean P(int i) {
        FileInputStream fileInputStream = this.q;
        int i2 = this.u;
        int i3 = i2 + i;
        int i4 = this.s;
        if (i3 <= i4) {
            kp.w(ru3.k(i, "refillBuffer() called when ", " bytes were already available in buffer"));
            return false;
        }
        int i5 = this.w;
        if (i <= (Integer.MAX_VALUE - i5) - i2 && i5 + i2 + i <= this.x) {
            byte[] bArr = this.r;
            if (i2 > 0) {
                if (i4 > i2) {
                    System.arraycopy(bArr, i2, bArr, 0, i4 - i2);
                }
                i5 = this.w + i2;
                this.w = i5;
                i4 = this.s - i2;
                this.s = i4;
                this.u = 0;
            }
            try {
                int read = fileInputStream.read(bArr, i4, Math.min(bArr.length - i4, (Integer.MAX_VALUE - i5) - i4));
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.s += read;
                    M();
                    if (this.s >= i) {
                        return true;
                    }
                    return P(i);
                }
            } catch (fa2 e) {
                e.o = true;
                throw e;
            }
        }
        return false;
    }

    @Override // defpackage.q70
    public final void a(int i) {
        if (this.v != i) {
            throw new fa2("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // defpackage.q70
    public final int c() {
        return this.w + this.u;
    }

    @Override // defpackage.q70
    public final boolean d() {
        return this.u == this.s && !P(1);
    }

    @Override // defpackage.q70
    public final void i(int i) {
        this.x = i;
        M();
    }

    @Override // defpackage.q70
    public final int j(int i) {
        if (i < 0) {
            throw fa2.d();
        }
        int i2 = this.w + this.u + i;
        if (i2 < 0) {
            throw new fa2("Failed to parse the message.");
        }
        int i3 = this.x;
        if (i2 > i3) {
            throw fa2.e();
        }
        this.x = i2;
        M();
        return i3;
    }

    @Override // defpackage.q70
    public final boolean k() {
        return K() != 0;
    }

    @Override // defpackage.q70
    public final i20 l() {
        int J = J();
        int i = this.s;
        int i2 = this.u;
        int i3 = i - i2;
        byte[] bArr = this.r;
        if (J <= i3 && J > 0) {
            i20 e = i20.e(bArr, i2, J);
            this.u += J;
            return e;
        }
        if (J == 0) {
            return i20.q;
        }
        if (J < 0) {
            throw fa2.d();
        }
        byte[] F = F(J);
        if (F != null) {
            return i20.e(F, 0, F.length);
        }
        int i4 = this.u;
        int i5 = this.s;
        int i6 = i5 - i4;
        this.w += i5;
        this.u = 0;
        this.s = 0;
        ArrayList G = G(J - i6);
        byte[] bArr2 = new byte[J];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        int size = G.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = G.get(i7);
            i7++;
            byte[] bArr3 = (byte[]) obj;
            System.arraycopy(bArr3, 0, bArr2, i6, bArr3.length);
            i6 += bArr3.length;
        }
        i20 i20Var = i20.q;
        return new i20(bArr2);
    }

    @Override // defpackage.q70
    public final double m() {
        return Double.longBitsToDouble(I());
    }

    @Override // defpackage.q70
    public final int n() {
        return J();
    }

    @Override // defpackage.q70
    public final int o() {
        return H();
    }

    @Override // defpackage.q70
    public final long p() {
        return I();
    }

    @Override // defpackage.q70
    public final float q() {
        return Float.intBitsToFloat(H());
    }

    @Override // defpackage.q70
    public final int r() {
        return J();
    }

    @Override // defpackage.q70
    public final long s() {
        return K();
    }

    @Override // defpackage.q70
    public final int t() {
        return H();
    }

    @Override // defpackage.q70
    public final long u() {
        return I();
    }

    @Override // defpackage.q70
    public final int v() {
        int J = J();
        return (-(J & 1)) ^ (J >>> 1);
    }

    @Override // defpackage.q70
    public final long w() {
        long K = K();
        return (-(K & 1)) ^ (K >>> 1);
    }

    @Override // defpackage.q70
    public final String x() {
        int J = J();
        byte[] bArr = this.r;
        if (J > 0) {
            int i = this.s;
            int i2 = this.u;
            if (J <= i - i2) {
                String str = new String(bArr, i2, J, k92.a);
                this.u += J;
                return str;
            }
        }
        if (J == 0) {
            return "";
        }
        if (J < 0) {
            throw fa2.d();
        }
        if (J > this.s) {
            return new String(E(J), k92.a);
        }
        N(J);
        String str2 = new String(bArr, this.u, J, k92.a);
        this.u += J;
        return str2;
    }

    @Override // defpackage.q70
    public final String y() {
        int J = J();
        int i = this.u;
        int i2 = this.s;
        int i3 = i2 - i;
        byte[] bArr = this.r;
        if (J <= i3 && J > 0) {
            this.u = i + J;
        } else {
            if (J == 0) {
                return "";
            }
            if (J < 0) {
                throw fa2.d();
            }
            i = 0;
            if (J <= i2) {
                N(J);
                this.u = J;
            } else {
                bArr = E(J);
            }
        }
        return y55.a.b(bArr, i, J);
    }

    @Override // defpackage.q70
    public final int z() {
        if (d()) {
            this.v = 0;
            return 0;
        }
        int J = J();
        this.v = J;
        if ((J >>> 3) != 0) {
            return J;
        }
        throw new fa2("Protocol message contained an invalid tag (zero).");
    }
}
