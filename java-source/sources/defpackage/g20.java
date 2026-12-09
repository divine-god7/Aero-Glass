package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class g20 extends i20 {
    public final int s;
    public final int t;

    public g20(byte[] bArr, int i, int i2) {
        super(bArr);
        i20.d(i, i + i2, bArr.length);
        this.s = i;
        this.t = i2;
    }

    @Override // defpackage.i20
    public final byte b(int i) {
        int i2 = this.t;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.p[this.s + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(ru3.j(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(ru3.i(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.i20
    public final void f(int i, byte[] bArr) {
        System.arraycopy(this.p, this.s, bArr, 0, i);
    }

    @Override // defpackage.i20
    public final int h() {
        return this.s;
    }

    @Override // defpackage.i20
    public final byte i(int i) {
        return this.p[this.s + i];
    }

    @Override // defpackage.i20
    public final int size() {
        return this.t;
    }
}
