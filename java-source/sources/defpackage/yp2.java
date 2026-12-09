package defpackage;

import java.io.OutputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yp2 extends OutputStream {
    public final /* synthetic */ byte o;
    public long p;

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        int length;
        int i4;
        int length2;
        int i5;
        switch (this.o) {
            case u42.s /* 0 */:
                if (i < 0 || i > bArr.length || i2 < 0 || (i3 = i + i2) > bArr.length || i3 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.p += i2;
                return;
            case 1:
                if (i < 0 || i > (length = bArr.length) || i2 < 0 || (i4 = i + i2) > length || i4 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.p += i2;
                return;
            default:
                if (i < 0 || i > (length2 = bArr.length) || i2 < 0 || (i5 = i + i2) > length2 || i5 < 0) {
                    throw new IndexOutOfBoundsException();
                }
                this.p += i2;
                return;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.o) {
            case u42.s /* 0 */:
                this.p += bArr.length;
                break;
            case 1:
                this.p += bArr.length;
                break;
            default:
                this.p += bArr.length;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        switch (this.o) {
            case u42.s /* 0 */:
                this.p++;
                break;
            case 1:
                this.p++;
                break;
            default:
                this.p++;
                break;
        }
    }
}
