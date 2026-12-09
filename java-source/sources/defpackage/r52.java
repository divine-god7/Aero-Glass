package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class r52 extends l0 {
    public final v0 o;
    public final int p;
    public final int q;

    public r52(v0 v0Var, int i, int i2) {
        this.o = v0Var;
        this.p = i;
        n37.c(i, i2, v0Var.b());
        this.q = i2 - i;
    }

    @Override // defpackage.x
    public final int b() {
        return this.q;
    }

    @Override // java.util.List
    public final Object get(int i) {
        n37.a(i, this.q);
        return this.o.get(this.p + i);
    }

    @Override // defpackage.l0, java.util.List
    public final List subList(int i, int i2) {
        n37.c(i, i2, this.q);
        int i3 = this.p;
        return new r52(this.o, i + i3, i3 + i2);
    }
}
