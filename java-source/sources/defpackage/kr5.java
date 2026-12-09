package defpackage;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kr5 extends lr5 {
    public final InputStream d;
    public int g;
    public int i;
    public int k = Integer.MAX_VALUE;
    public final byte[] e = new byte[4096];
    public int f = 0;
    public int h = 0;
    public int j = 0;

    public /* synthetic */ kr5(InputStream inputStream) {
        this.d = inputStream;
    }

    public static boolean P(int i, int i2, int i3) {
        return i3 < i || i2 > i3 - i;
    }

    @Override // defpackage.lr5
    public final int A() {
        return F();
    }

    @Override // defpackage.lr5
    public final int B() {
        return R();
    }

    @Override // defpackage.lr5
    public final long C() {
        return I();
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
        int i;
        int i2 = this.h;
        int i3 = this.f;
        if (i3 != i2) {
            int i4 = i2 + 1;
            byte[] bArr = this.e;
            byte b = bArr[i2];
            if (b >= 0) {
                this.h = i4;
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
                this.h = i5;
                return i;
            }
        }
        return (int) Q();
    }

    @Override // defpackage.lr5
    public final long G() {
        long j;
        long j2;
        long j3;
        int i = this.h;
        int i2 = this.f;
        if (i2 != i) {
            int i3 = i + 1;
            byte[] bArr = this.e;
            byte b = bArr[i];
            if (b >= 0) {
                this.h = i3;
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
                            long j4 = (-2080896) ^ i9;
                            i4 = i8;
                            j = j4;
                        } else {
                            i6 = i + 5;
                            long j5 = i9 ^ (bArr[i8] << 28);
                            if (j5 >= 0) {
                                j2 = 266354560;
                            } else {
                                int i10 = i + 6;
                                long j6 = j5 ^ (bArr[i6] << 35);
                                if (j6 < 0) {
                                    j3 = -34093383808L;
                                } else {
                                    i6 = i + 7;
                                    j5 = j6 ^ (bArr[i10] << 42);
                                    if (j5 >= 0) {
                                        j2 = 4363953127296L;
                                    } else {
                                        i10 = i + 8;
                                        j6 = j5 ^ (bArr[i6] << 49);
                                        if (j6 < 0) {
                                            j3 = -558586000294016L;
                                        } else {
                                            i6 = i + 9;
                                            j5 = j6 ^ (bArr[i10] << 56);
                                            if (j5 >= 0) {
                                                j2 = 71499008037633920L;
                                            } else {
                                                byte b2 = bArr[i6];
                                                long j7 = j5 ^ (b2 << 63);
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
                                }
                                j = j6 ^ j3;
                                i4 = i10;
                            }
                            j = j5 ^ j2;
                        }
                    }
                    i4 = i6;
                }
                this.h = i4;
                return j;
            }
        }
        return Q();
    }

    @Override // defpackage.lr5
    public final int H(int i) {
        if (i < 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return 0;
        }
        int i2 = this.j + this.h;
        if (i > Integer.MAX_VALUE - i2) {
            g24.f("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return 0;
        }
        int i3 = this.k;
        if (P(i2, i, i3)) {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return 0;
        }
        this.k = i2 + i;
        J();
        return i3;
    }

    public final long I() {
        int i = this.h;
        if (this.f - i < 8) {
            K(8);
            i = this.h;
        }
        this.h = i + 8;
        byte[] bArr = this.e;
        long j = bArr[i];
        long j2 = bArr[i + 2];
        long j3 = bArr[i + 3];
        long j4 = bArr[i + 4];
        return ((bArr[i + 7] & 255) << 56) | ((bArr[i + 1] & 255) << 8) | (j & 255) | ((j2 & 255) << 16) | ((j3 & 255) << 24) | ((j4 & 255) << 32) | ((bArr[i + 5] & 255) << 40) | ((bArr[i + 6] & 255) << 48);
    }

    public final void J() {
        int i = this.f + this.g;
        this.f = i;
        int i2 = this.j + i;
        int i3 = this.k;
        if (i2 <= i3) {
            this.g = 0;
            return;
        }
        int i4 = i2 - i3;
        this.g = i4;
        this.f = i - i4;
    }

    public final void K(int i) {
        if (L(i)) {
            return;
        }
        if (P(this.j + this.h, i, Integer.MAX_VALUE)) {
            g24.f("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        } else {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x009d, code lost:
    
        throw new java.lang.IllegalStateException(r0.toString());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean L(int r8) {
        /*
            r7 = this;
            java.io.InputStream r0 = r7.d
            int r1 = r7.h
            int r2 = r1 + r8
            int r3 = r7.f
            if (r2 <= r3) goto La3
            int r2 = r7.j
            int r2 = r2 + r1
            r4 = 2147483647(0x7fffffff, float:NaN)
            boolean r5 = P(r2, r8, r4)
            r6 = 0
            if (r5 == 0) goto L18
            goto L5c
        L18:
            int r5 = r7.k
            boolean r2 = P(r2, r8, r5)
            if (r2 == 0) goto L21
            goto L5c
        L21:
            byte[] r2 = r7.e
            if (r1 > 0) goto L26
            goto L38
        L26:
            if (r3 <= r1) goto L2c
            int r3 = r3 - r1
            java.lang.System.arraycopy(r2, r1, r2, r6, r3)
        L2c:
            int r3 = r7.j
            int r3 = r3 + r1
            r7.j = r3
            int r3 = r7.f
            int r3 = r3 - r1
            r7.f = r3
            r7.h = r6
        L38:
            int r1 = r7.f
            r3 = 1
            if (r1 >= r8) goto La2
            int r5 = r7.j
            int r5 = r4 - r5
            int r5 = r5 - r1
            if (r5 > 0) goto L45
            goto L5c
        L45:
            int r1 = 4096 - r1
            int r1 = java.lang.Math.min(r1, r5)
            int r5 = r7.f
            int r1 = r0.read(r2, r5, r1)     // Catch: defpackage.rs5 -> L9e
            if (r1 == 0) goto L66
            r3 = -1
            if (r1 < r3) goto L66
            r3 = 4096(0x1000, float:5.74E-42)
            if (r1 > r3) goto L66
            if (r1 > 0) goto L5d
        L5c:
            return r6
        L5d:
            int r3 = r7.f
            int r3 = r3 + r1
            r7.f = r3
            r7.J()
            goto L38
        L66:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.Class r8 = r0.getClass()
            java.lang.String r8 = java.lang.String.valueOf(r8)
            int r0 = r8.length()
            java.lang.String r2 = java.lang.String.valueOf(r1)
            int r0 = r0 + 39
            int r2 = r2.length()
            int r2 = r2 + r0
            int r2 = r2 + 41
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r8)
            java.lang.String r8 = "#read(byte[]) returned invalid result: "
            r0.append(r8)
            r0.append(r1)
            java.lang.String r8 = "\nThe InputStream implementation is buggy."
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            r7.<init>(r8)
            throw r7
        L9e:
            r7 = move-exception
            r7.o = r3
            throw r7
        La2:
            return r3
        La3:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = java.lang.String.valueOf(r8)
            int r0 = r0.length()
            int r0 = r0 + 66
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r0)
            java.lang.String r0 = "refillBuffer() called when "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r8 = " bytes were already available in buffer"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kr5.L(int):boolean");
    }

    public final byte[] M(int i) {
        byte[] N = N(i);
        if (N != null) {
            return N;
        }
        int i2 = this.h;
        int i3 = this.f;
        int i4 = i3 - i2;
        this.j += i3;
        this.h = 0;
        this.f = 0;
        ArrayList O = O(i - i4);
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, i2, bArr, 0, i4);
        int size = O.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = O.get(i5);
            i5++;
            byte[] bArr2 = (byte[]) obj;
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i4 += length;
        }
        return bArr;
    }

    public final byte[] N(int i) {
        if (i == 0) {
            return ms5.a;
        }
        if (i < 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        int i2 = this.j;
        int i3 = this.h;
        int i4 = i2 + i3;
        if (P(i4, i, Integer.MAX_VALUE)) {
            g24.f("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return null;
        }
        int i5 = this.k;
        if (P(i4, i, i5)) {
            if (i5 >= i4) {
                g(i5 - i4);
            }
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
        int i6 = this.f - i3;
        int i7 = i - i6;
        InputStream inputStream = this.d;
        if (i7 >= 4096) {
            try {
                if (i7 > inputStream.available()) {
                    return null;
                }
            } catch (rs5 e) {
                e.o = true;
                throw e;
            }
        }
        byte[] bArr = new byte[i];
        System.arraycopy(this.e, this.h, bArr, 0, i6);
        this.j += this.f;
        this.h = 0;
        this.f = 0;
        while (i6 < i) {
            try {
                int read = inputStream.read(bArr, i6, i - i6);
                if (read == -1) {
                    g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    return null;
                }
                this.j += read;
                i6 += read;
            } catch (rs5 e2) {
                e2.o = true;
                throw e2;
            }
        }
        return bArr;
    }

    public final ArrayList O(int i) {
        ArrayList arrayList = new ArrayList();
        while (i > 0) {
            int min = Math.min(i, 4096);
            byte[] bArr = new byte[min];
            int i2 = 0;
            while (i2 < min) {
                try {
                    int read = this.d.read(bArr, i2, min - i2);
                    if (read == -1) {
                        g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                        return null;
                    }
                    this.j += read;
                    i2 += read;
                } catch (rs5 e) {
                    e.o = true;
                    throw e;
                }
            }
            i -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final long Q() {
        long j = 0;
        for (int i = 0; i < 64; i += 7) {
            if (this.h == this.f) {
                K(1);
            }
            int i2 = this.h;
            this.h = i2 + 1;
            j |= (r5 & Byte.MAX_VALUE) << i;
            if ((this.e[i2] & 128) == 0) {
                return j;
            }
        }
        g24.f("CodedInputStream encountered a malformed varint.");
        return 0L;
    }

    public final int R() {
        int i = this.h;
        if (this.f - i < 4) {
            K(4);
            i = this.h;
        }
        this.h = i + 4;
        byte[] bArr = this.e;
        int i2 = bArr[i] & 255;
        int i3 = bArr[i + 1] & 255;
        int i4 = bArr[i + 2] & 255;
        return ((bArr[i + 3] & 255) << 24) | (i3 << 8) | i2 | (i4 << 16);
    }

    @Override // defpackage.lr5
    public final void a(int i) {
        this.k = i;
        J();
    }

    @Override // defpackage.lr5
    public final int b() {
        int i = this.k;
        if (i == Integer.MAX_VALUE) {
            return -1;
        }
        return i - (this.j + this.h);
    }

    @Override // defpackage.lr5
    public final boolean c() {
        return this.h == this.f && !L(1);
    }

    @Override // defpackage.lr5
    public final int d() {
        return this.j + this.h;
    }

    @Override // defpackage.lr5
    public final byte[] e(int i) {
        int i2 = this.h;
        if (i > this.f - i2 || i <= 0) {
            return M(i);
        }
        int i3 = i + i2;
        this.h = i3;
        return Arrays.copyOfRange(this.e, i2, i3);
    }

    @Override // defpackage.lr5
    public final int f(byte[] bArr, int i, int i2) {
        if ((bArr.length - i) - i2 < 0 || (i | i2) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f;
        int i4 = this.h;
        int i5 = i3 - i4;
        if (i5 > 0) {
            int min = Math.min(i2, i5);
            System.arraycopy(this.e, this.h, bArr, i, min);
            this.h += min;
            return min;
        }
        int min2 = Math.min(this.k, Integer.MAX_VALUE) - (this.j + i4);
        if (min2 <= 0) {
            return -1;
        }
        try {
            int read = this.d.read(bArr, i, Math.min(i2, min2));
            if (read != -1) {
                this.j += read;
            }
            return read;
        } catch (rs5 e) {
            e.o = true;
            throw e;
        }
    }

    @Override // defpackage.lr5
    public final void g(int i) {
        InputStream inputStream = this.d;
        int i2 = this.f;
        int i3 = this.h;
        int i4 = i2 - i3;
        if (i <= i4 && i >= 0) {
            this.h = i3 + i;
            return;
        }
        if (i < 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return;
        }
        int i5 = this.j + i3;
        if (P(i5, i, Integer.MAX_VALUE)) {
            g24.f("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            return;
        }
        int i6 = this.k;
        if (P(i5, i, i6)) {
            if (i6 >= i5) {
                g(i6 - i5);
            }
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return;
        }
        this.j = i5;
        this.f = 0;
        this.h = 0;
        while (i4 < i) {
            long j = i - i4;
            try {
                try {
                    long skip = inputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        String valueOf = String.valueOf(inputStream.getClass());
                        StringBuilder sb = new StringBuilder(valueOf.length() + 31 + String.valueOf(skip).length() + 41);
                        sb.append(valueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(skip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i4 += (int) skip;
                    }
                } catch (rs5 e) {
                    e.o = true;
                    throw e;
                }
            } catch (Throwable th) {
                this.j += i4;
                J();
                throw th;
            }
        }
        this.j += i4;
        J();
        if (i4 >= i) {
            return;
        }
        int i7 = this.f;
        int i8 = i7 - this.h;
        this.h = i7;
        K(1);
        while (true) {
            int i9 = i - i8;
            int i10 = this.f;
            if (i9 <= i10) {
                this.h = i9;
                return;
            } else {
                i8 += i10;
                this.h = i10;
                K(1);
            }
        }
    }

    @Override // defpackage.lr5
    public final int k() {
        if (c()) {
            this.i = 0;
            return 0;
        }
        int F = F();
        this.i = F;
        if ((F >>> 3) != 0) {
            return F;
        }
        g24.f("Protocol message contained an invalid tag (zero).");
        return 0;
    }

    @Override // defpackage.lr5
    public final void l(int i) {
        if (this.i == i) {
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
        int i3 = this.f - this.h;
        byte[] bArr = this.e;
        if (i3 >= 10) {
            for (int i4 = 0; i4 < 10; i4++) {
                int i5 = this.h;
                this.h = i5 + 1;
                if (bArr[i5] < 0) {
                }
            }
            g24.f("CodedInputStream encountered a malformed varint.");
            return false;
        }
        for (int i6 = 0; i6 < 10; i6++) {
            if (this.h == this.f) {
                K(1);
            }
            int i7 = this.h;
            this.h = i7 + 1;
            if (bArr[i7] < 0) {
            }
        }
        g24.f("CodedInputStream encountered a malformed varint.");
        return false;
        return true;
    }

    @Override // defpackage.lr5
    public final double n() {
        return Double.longBitsToDouble(I());
    }

    @Override // defpackage.lr5
    public final float o() {
        return Float.intBitsToFloat(R());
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
        return I();
    }

    @Override // defpackage.lr5
    public final int t() {
        return R();
    }

    @Override // defpackage.lr5
    public final boolean u() {
        return G() != 0;
    }

    @Override // defpackage.lr5
    public final String v() {
        int F = F();
        byte[] bArr = this.e;
        if (F > 0) {
            int i = this.f;
            int i2 = this.h;
            if (F <= i - i2) {
                String str = new String(bArr, i2, F, StandardCharsets.UTF_8);
                this.h += F;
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
        if (F > this.f) {
            return new String(M(F), StandardCharsets.UTF_8);
        }
        K(F);
        String str2 = new String(bArr, this.h, F, StandardCharsets.UTF_8);
        this.h += F;
        return str2;
    }

    @Override // defpackage.lr5
    public final String w() {
        int F = F();
        int i = this.h;
        int i2 = this.f;
        int i3 = i2 - i;
        byte[] bArr = this.e;
        if (F <= i3 && F > 0) {
            this.h = i + F;
        } else {
            if (F == 0) {
                return "";
            }
            if (F < 0) {
                g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
                return null;
            }
            i = 0;
            if (F <= i2) {
                K(F);
                this.h = F;
            } else {
                bArr = M(F);
            }
        }
        return vt5.d(bArr, i, F);
    }

    @Override // defpackage.lr5
    public final hr5 x() {
        int F = F();
        int i = this.f;
        int i2 = this.h;
        int i3 = i - i2;
        byte[] bArr = this.e;
        if (F <= i3 && F > 0) {
            hr5 o = ir5.o(bArr, i2, F);
            this.h += F;
            return o;
        }
        if (F == 0) {
            return ir5.p;
        }
        if (F < 0) {
            g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            return null;
        }
        byte[] N = N(F);
        if (N != null) {
            return ir5.o(N, 0, N.length);
        }
        int i4 = this.h;
        int i5 = this.f;
        int i6 = i5 - i4;
        this.j += i5;
        this.h = 0;
        this.f = 0;
        ArrayList O = O(F - i6);
        byte[] bArr2 = new byte[F];
        System.arraycopy(bArr, i4, bArr2, 0, i6);
        int size = O.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = O.get(i7);
            i7++;
            byte[] bArr3 = (byte[]) obj;
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i6, length);
            i6 += length;
        }
        try {
            hr5 hr5Var = ir5.p;
            return F == 0 ? ir5.p : new hr5(bArr2);
        } catch (rs5 e) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e);
        }
    }

    @Override // defpackage.lr5
    public final byte[] y() {
        int F = F();
        int i = this.f;
        int i2 = this.h;
        if (F <= i - i2 && F > 0) {
            byte[] copyOfRange = Arrays.copyOfRange(this.e, i2, i2 + F);
            this.h += F;
            return copyOfRange;
        }
        if (F >= 0) {
            return M(F);
        }
        g24.f("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        return null;
    }

    @Override // defpackage.lr5
    public final int z() {
        return F();
    }
}
