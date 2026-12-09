package defpackage;

import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k0 extends l0 implements RandomAccess {
    public final l0 o;
    public final int p;
    public final int q;

    public k0(l0 l0Var, int i, int i2) {
        this.o = l0Var;
        this.p = i;
        ux5.h(i, i2, l0Var.b());
        this.q = i2 - i;
    }

    @Override // defpackage.x
    public final int b() {
        return this.q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.q;
        if (i < 0 || i >= i2) {
            kp.m(ru3.i(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.o.get(this.p + i);
    }

    @Override // defpackage.l0, java.util.List
    public final List subList(int i, int i2) {
        ux5.h(i, i2, this.q);
        int i3 = this.p;
        return new k0(this.o, i + i3, i3 + i2);
    }
}
