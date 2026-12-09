package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nx3 implements Closeable {
    public static final Logger u = Logger.getLogger(nx3.class.getName());
    public final RandomAccessFile o;
    public int p;
    public int q;
    public kx3 r;
    public kx3 s;
    public final byte[] t;

    public nx3(File file) {
        byte[] bArr = new byte[16];
        this.t = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {4096, 0, 0, 0};
                int i = 0;
                for (int i2 = 0; i2 < 4; i2++) {
                    x(bArr2, i, iArr[i2]);
                    i += 4;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.o = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int l = l(0, bArr);
        this.p = l;
        if (l <= randomAccessFile2.length()) {
            this.q = l(4, bArr);
            int l2 = l(8, bArr);
            int l3 = l(12, bArr);
            this.r = k(l2);
            this.s = k(l3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.p + ", Actual length: " + randomAccessFile2.length());
    }

    public static int l(int i, byte[] bArr) {
        return ((bArr[i] & 255) << 24) + ((bArr[i + 1] & 255) << 16) + ((bArr[i + 2] & 255) << 8) + (bArr[i + 3] & 255);
    }

    public static void x(byte[] bArr, int i, int i2) {
        bArr[i] = (byte) (i2 >> 24);
        bArr[i + 1] = (byte) (i2 >> 16);
        bArr[i + 2] = (byte) (i2 >> 8);
        bArr[i + 3] = (byte) i2;
    }

    public final void b(byte[] bArr) {
        int u2;
        int length = bArr.length;
        synchronized (this) {
            if (length >= 0) {
                if (length <= bArr.length) {
                    e(length);
                    boolean j = j();
                    if (j) {
                        u2 = 16;
                    } else {
                        kx3 kx3Var = this.s;
                        u2 = u(kx3Var.b + 4 + kx3Var.c);
                    }
                    kx3 kx3Var2 = new kx3(u2, length, (byte) 0);
                    x(this.t, 0, length);
                    s(this.t, u2, 4);
                    s(bArr, u2 + 4, length);
                    w(this.p, this.q + 1, j ? u2 : this.r.b, u2);
                    this.s = kx3Var2;
                    this.q++;
                    if (j) {
                        this.r = kx3Var2;
                    }
                }
            }
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.o.close();
    }

    public final void e(int i) {
        int i2 = i + 4;
        int t = this.p - t();
        if (t >= i2) {
            return;
        }
        int i3 = this.p;
        do {
            t += i3;
            i3 <<= 1;
        } while (t < i2);
        RandomAccessFile randomAccessFile = this.o;
        randomAccessFile.setLength(i3);
        randomAccessFile.getChannel().force(true);
        kx3 kx3Var = this.s;
        int u2 = u(kx3Var.b + 4 + kx3Var.c);
        if (u2 < this.r.b) {
            FileChannel channel = randomAccessFile.getChannel();
            channel.position(this.p);
            long j = u2 - 4;
            if (channel.transferTo(16L, j, channel) != j) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i4 = this.s.b;
        int i5 = this.r.b;
        if (i4 < i5) {
            int i6 = (this.p + i4) - 16;
            w(i3, this.q, i5, i6);
            this.s = new kx3(i6, this.s.c, (byte) 0);
        } else {
            w(i3, this.q, i5, i4);
        }
        this.p = i3;
    }

    public final synchronized void f(mx3 mx3Var) {
        int i = this.r.b;
        for (int i2 = 0; i2 < this.q; i2++) {
            kx3 k = k(i);
            mx3Var.a(new lx3(this, k), k.c);
            i = u(k.b + 4 + k.c);
        }
    }

    public final synchronized boolean j() {
        return this.q == 0;
    }

    public final kx3 k(int i) {
        if (i == 0) {
            return kx3.d;
        }
        RandomAccessFile randomAccessFile = this.o;
        randomAccessFile.seek(i);
        return new kx3(i, randomAccessFile.readInt(), (byte) 0);
    }

    public final synchronized void q() {
        if (j()) {
            throw new NoSuchElementException();
        }
        if (this.q == 1) {
            synchronized (this) {
                w(4096, 0, 0, 0);
                this.q = 0;
                kx3 kx3Var = kx3.d;
                this.r = kx3Var;
                this.s = kx3Var;
                if (this.p > 4096) {
                    RandomAccessFile randomAccessFile = this.o;
                    randomAccessFile.setLength(4096L);
                    randomAccessFile.getChannel().force(true);
                }
                this.p = 4096;
            }
        } else {
            kx3 kx3Var2 = this.r;
            int u2 = u(kx3Var2.b + 4 + kx3Var2.c);
            r(u2, this.t, 0, 4);
            int l = l(0, this.t);
            w(this.p, this.q - 1, u2, this.s.b);
            this.q--;
            this.r = new kx3(u2, l, (byte) 0);
        }
    }

    public final void r(int i, byte[] bArr, int i2, int i3) {
        int u2 = u(i);
        int i4 = u2 + i3;
        int i5 = this.p;
        RandomAccessFile randomAccessFile = this.o;
        if (i4 <= i5) {
            randomAccessFile.seek(u2);
            randomAccessFile.readFully(bArr, i2, i3);
            return;
        }
        int i6 = i5 - u2;
        randomAccessFile.seek(u2);
        randomAccessFile.readFully(bArr, i2, i6);
        randomAccessFile.seek(16L);
        randomAccessFile.readFully(bArr, i2 + i6, i3 - i6);
    }

    public final void s(byte[] bArr, int i, int i2) {
        int u2 = u(i);
        int i3 = u2 + i2;
        int i4 = this.p;
        RandomAccessFile randomAccessFile = this.o;
        if (i3 <= i4) {
            randomAccessFile.seek(u2);
            randomAccessFile.write(bArr, 0, i2);
            return;
        }
        int i5 = i4 - u2;
        randomAccessFile.seek(u2);
        randomAccessFile.write(bArr, 0, i5);
        randomAccessFile.seek(16L);
        randomAccessFile.write(bArr, i5, i2 - i5);
    }

    public final int t() {
        if (this.q == 0) {
            return 16;
        }
        kx3 kx3Var = this.s;
        int i = kx3Var.b;
        int i2 = this.r.b;
        return i >= i2 ? (i - i2) + 4 + kx3Var.c + 16 : (((i + 4) + kx3Var.c) + this.p) - i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(nx3.class.getSimpleName());
        sb.append("[fileLength=");
        sb.append(this.p);
        sb.append(", size=");
        sb.append(this.q);
        sb.append(", first=");
        sb.append(this.r);
        sb.append(", last=");
        sb.append(this.s);
        sb.append(", element lengths=[");
        try {
            f(new zb0(sb));
        } catch (IOException e) {
            u.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public final int u(int i) {
        int i2 = this.p;
        return i < i2 ? i : (i + 16) - i2;
    }

    public final void w(int i, int i2, int i3, int i4) {
        int[] iArr = {i, i2, i3, i4};
        int i5 = 0;
        int i6 = 0;
        while (true) {
            byte[] bArr = this.t;
            if (i5 >= 4) {
                RandomAccessFile randomAccessFile = this.o;
                randomAccessFile.seek(0L);
                randomAccessFile.write(bArr);
                return;
            } else {
                x(bArr, i6, iArr[i5]);
                i6 += 4;
                i5++;
            }
        }
    }
}
