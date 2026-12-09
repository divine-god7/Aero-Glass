package defpackage;

import java.io.InputStream;
import java.io.RandomAccessFile;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lx3 extends InputStream {
    public int o;
    public int p;
    public final /* synthetic */ nx3 q;

    public lx3(nx3 nx3Var, kx3 kx3Var) {
        this.q = nx3Var;
        this.o = nx3Var.u(kx3Var.b + 4);
        this.p = kx3Var.c;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            kp.t("buffer");
            return 0;
        }
        if ((i | i2) < 0 || i2 > bArr.length - i) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i3 = this.p;
        if (i3 <= 0) {
            return -1;
        }
        if (i2 > i3) {
            i2 = i3;
        }
        int i4 = this.o;
        nx3 nx3Var = this.q;
        nx3Var.r(i4, bArr, i, i2);
        this.o = nx3Var.u(this.o + i2);
        this.p -= i2;
        return i2;
    }

    @Override // java.io.InputStream
    public final int read() {
        nx3 nx3Var = this.q;
        RandomAccessFile randomAccessFile = nx3Var.o;
        if (this.p == 0) {
            return -1;
        }
        randomAccessFile.seek(this.o);
        int read = randomAccessFile.read();
        this.o = nx3Var.u(this.o + 1);
        this.p--;
        return read;
    }
}
