package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tl5 extends sx3 implements Serializable {
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;

    @Override // defpackage.sx3
    public final int a(int i) {
        return nz5.k(c(), i);
    }

    @Override // defpackage.sx3
    public final int c() {
        int i = this.p;
        int i2 = i ^ (i >>> 2);
        this.p = this.q;
        this.q = this.r;
        this.r = this.s;
        int i3 = this.t;
        this.s = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.t = i4;
        int i5 = this.u + 362437;
        this.u = i5;
        return i4 + i5;
    }
}
