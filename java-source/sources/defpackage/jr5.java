package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jr5 extends lr5 {
    public final byte[] d;
    public int g;
    public int h = Integer.MAX_VALUE;
    public int e = 0;
    public int f = 0;

    public /* synthetic */ jr5(byte[] bArr) {
        this.d = bArr;
    }

    @Override // defpackage.lr5
    public final int A() {
        return F();
    }

    @Override // defpackage.lr5
    public final int B() {
        return I();
    }

    @Override // defpackage.lr5
    public final long C() {
        return J();
    }

    @Override // defpackage.lr5
    public final int D() {
        int F = F();
        return (-(F & 1)) ^ (F >>> 1);
    }

    @Override // defpackage.lr5
    public final long E() {
        long G = G();
        return (-(G & 1)) ^ (G >>> 1);
    }

    @Override // defpackage.lr5
    public final int F() {
        try {
            int i = this.f;
            byte[] bArr = this.d;
            int i2 = i + 1;
            int i3 = bArr[i];
            if (i3 < 0) {
                int i4 = i + 2;
                int i5 = (bArr[i2] << 7) ^ i3;
                if (i5 < 0) {
                    i3 = i5 ^ (-128);
                } else {
                    int i6 = i + 3;
                    int i7 = i5 ^ (bArr[i4] << 14);
                    if (i7 >= 0) {
                        int i8 = i7 ^ 16256;
                        i2 = i6;
                        i3 = i8;
                    } else {
                        i4 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            i3 = i9 ^ (-2080896);
                        } else {
                            int i10 = i + 5;
                            int i11 = bArr[i4];
                            int i12 = (i9 ^ (i11 << 28)) ^ 266354560;
                            if (i11 < 0) {
                                i4 = i + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i + 7;
                                    if (bArr[i4] < 0) {
                                        i4 = i + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i + 9;
                                            if (bArr[i4] < 0) {
                                                int i13 = i + 10;
                                                if (bArr[i10] < 0) {
                                                    throw new rs5("CodedInputStream encountered a malformed varint.");
                                                }
                                                i3 = i12;
                                                i2 = i13;
                                            }
                                        }
                                    }
                                }
                                i3 = i12;
                            }
                            int i14 = i10;
                            i3 = i12;
                            i2 = i14;
                        }
                    }
                }
                i2 = i4;
            }
            this.f = i2;
            if (i2 <= this.e) {
                return i3;
            }
            throw new rs5("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (IndexOutOfBoundsException unused) {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        } catch (rs5 e) {
            if (this.f <= this.e) {
                throw e;
            }
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
    }

    @Override // defpackage.lr5
    public final long G() {
        long j;
        long j2;
        long j3;
        int i = this.f;
        int i2 = this.e;
        byte[] bArr = this.d;
        if (i2 != i) {
            int i3 = i + 1;
            byte b = bArr[i];
            if (b >= 0) {
                this.f = i3;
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
                    } else {
                        int i8 = i + 4;
                        int i9 = i7 ^ (bArr[i6] << 21);
                        if (i9 < 0) {
                            j = (-2080896) ^ i9;
                            i4 = i8;
                        } else {
                            i6 = i + 5;
                            long j4 = (bArr[i8] << 28) ^ i9;
                            if (j4 >= 0) {
                                j = j4 ^ 266354560;
                            } else {
                                i4 = i + 6;
                                long j5 = (bArr[i6] << 35) ^ j4;
                                if (j5 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    int i10 = i + 7;
                                    long j6 = j5 ^ (bArr[i4] << 42);
                                    if (j6 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i4 = i + 8;
                                        j5 = j6 ^ (bArr[i10] << 49);
                                        if (j5 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i10 = i + 9;
                                            j6 = j5 ^ (bArr[i4] << 56);
                                            if (j6 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                byte b2 = bArr[i10];
                                                long j7 = j6 ^ (b2 << 63);
                                                if (j7 >= 0) {
                                                    int i11 = i + 10;
                                                    if (b2 >= 0) {
                                                        j = j7 ^ (-9151873028817141888L);
                                                        i4 = i11;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j = j6 ^ j2;
                                    i4 = i10;
                                }
                                j = j3 ^ j5;
                            }
                        }
                    }
                    i4 = i6;
                }
                this.f = i4;
                return j;
            }
        }
        long j8 = 0;
        for (int i12 = 0; i12 < 64; i12 += 7) {
            int i13 = this.f;
            if (i13 == this.e) {
                g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return 0L;
            }
            this.f = i13 + 1;
            j8 |= (r1 & Byte.MAX_VALUE) << i12;
            if ((bArr[i13] & 128) == 0) {
                return j8;
            }
        }
        g24.f("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    @Override // defpackage.lr5
    public final int H(int i) {
        if (i < 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.f;
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
            if (i > Integer.MAX_VALUE - i2) {
                g24.f("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
                return 0;
            }
        }
        int i4 = this.h;
        if (i3 > i4) {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.h = i3;
        if (i3 > 0) {
            i3 = 0;
        }
        this.e = i3;
        return i4;
    }

    public final int I() {
        int i = this.f;
        if (this.e - i < 4) {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.f = i + 4;
        byte[] bArr = this.d;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    public final long J() {
        int i = this.f;
        if (this.e - i < 8) {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0L;
        }
        this.f = i + 8;
        byte[] bArr = this.d;
        long j = bArr[i];
        long j2 = bArr[i + 2];
        long j3 = bArr[i + 3];
        long j4 = bArr[i + 4];
        return ((bArr[i + 7] & 255) << 56) | ((bArr[i + 1] & 255) << 8) | (j & 255) | ((j2 & 255) << 16) | ((j3 & 255) << 24) | ((j4 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    @Override // defpackage.lr5
    public final void a(int i) {
        this.h = i;
        if (i > 0) {
            i = 0;
        }
        this.e = i;
    }

    @Override // defpackage.lr5
    public final int b() {
        int i = this.h;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - this.f;
    }

    @Override // defpackage.lr5
    public final boolean c() {
        return this.f == this.e;
    }

    @Override // defpackage.lr5
    public final int d() {
        return this.f;
    }

    @Override // defpackage.lr5
    public final byte[] e(int i) {
        if (i > 0) {
            int i2 = this.e;
            int i3 = this.f;
            if (i <= i2 - i3) {
                int i4 = i + i3;
                this.f = i4;
                return Arrays.copyOfRange(this.d, i3, i4);
            }
        }
        if (i > 0) {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        if (i == 0) {
            return ms5.a;
        }
        g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return null;
    }

    @Override // defpackage.lr5
    public final int f(byte[] bArr, int i, int i2) {
        if ((bArr.length - i) - i2 < 0 || (i | i2) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int min = Math.min(i2, this.e - this.f);
        if (min == 0) {
            return -1;
        }
        System.arraycopy(this.d, this.f, bArr, i, min);
        this.f += min;
        return min;
    }

    @Override // defpackage.lr5
    public final void g(int i) {
        if (i >= 0) {
            int i2 = this.e;
            int i3 = this.f;
            if (i <= i2 - i3) {
                this.f = i3 + i;
                return;
            }
        }
        if (i < 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        } else {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // defpackage.lr5
    public final int k() {
        if (c()) {
            this.g = 0;
            return 0;
        }
        int F = F();
        this.g = F;
        if ((F >>> 3) != 0) {
            return F;
        }
        g24.f("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.lr5
    public final void l(int i) {
        if (this.g == i) {
            return;
        }
        g24.f("Protocol message end-group tag did not match expected tag.");
    }

    @Override // defpackage.lr5
    public final boolean m(int i) {
        int i2 = i & 7;
        if (i2 != 0) {
            if (i2 == 1) {
                g(8);
                return true;
            }
            if (i2 == 2) {
                g(F());
                return true;
            }
            if (i2 == 3) {
                j();
                l(((i >>> 3) << 3) | 4);
                return true;
            }
            if (i2 == 4) {
                if (this.b == 0) {
                    l(0);
                }
                return false;
            }
            if (i2 == 5) {
                g(4);
                return true;
            }
            g24.i();
            return false;
        }
        int i3 = this.e - this.f;
        byte[] bArr = this.d;
        if (i3 >= 10) {
            for (int i4 = 0; i4 < 10; i4++) {
                int i5 = this.f;
                this.f = i5 + 1;
                if (bArr[i5] < 0) {
                }
            }
            g24.f("CodedInputStream encountered a malformed varint.");
            return false;
        }
        for (int i6 = 0; i6 < 10; i6++) {
            int i7 = this.f;
            if (i7 == this.e) {
                g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return false;
            }
            this.f = i7 + 1;
            if (bArr[i7] < 0) {
            }
        }
        g24.f("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    @Override // defpackage.lr5
    public final double n() {
        return Double.longBitsToDouble(J());
    }

    @Override // defpackage.lr5
    public final float o() {
        return Float.intBitsToFloat(I());
    }

    @Override // defpackage.lr5
    public final long p() {
        return G();
    }

    @Override // defpackage.lr5
    public final long q() {
        return G();
    }

    @Override // defpackage.lr5
    public final int r() {
        return F();
    }

    @Override // defpackage.lr5
    public final long s() {
        return J();
    }

    @Override // defpackage.lr5
    public final int t() {
        return I();
    }

    @Override // defpackage.lr5
    public final boolean u() {
        return G() != 0;
    }

    @Override // defpackage.lr5
    public final String v() {
        int F = F();
        if (F > 0) {
            int i = this.e;
            int i2 = this.f;
            if (F <= i - i2) {
                String str = new String(this.d, i2, F, StandardCharsets.UTF_8);
                this.f += F;
                return str;
            }
        }
        if (F == 0) {
            return "";
        }
        if (F < 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.lr5
    public final String w() {
        int F = F();
        if (F > 0) {
            int i = this.e;
            int i2 = this.f;
            if (F <= i - i2) {
                String d = vt5.d(this.d, i2, F);
                this.f += F;
                return d;
            }
        }
        if (F == 0) {
            return "";
        }
        if (F <= 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        return null;
    }

    @Override // defpackage.lr5
    public final hr5 x() {
        int F = F();
        if (F > 0) {
            int i = this.e;
            int i2 = this.f;
            if (F <= i - i2) {
                hr5 o = ir5.o(this.d, i2, F);
                this.f += F;
                return o;
            }
        }
        if (F == 0) {
            return ir5.p;
        }
        byte[] e = e(F);
        hr5 hr5Var = ir5.p;
        return e.length == 0 ? ir5.p : new hr5(e);
    }

    @Override // defpackage.lr5
    public final byte[] y() {
        return e(F());
    }

    @Override // defpackage.lr5
    public final int z() {
        return F();
    }
}
