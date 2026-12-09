package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gs5 extends xs5 {
    public final transient int q;
    public final transient int r;
    public final /* synthetic */ xs5 s;

    public gs5(xs5 xs5Var, int i, int i2) {
        this.s = xs5Var;
        this.q = i;
        this.r = i2;
    }

    @Override // defpackage.gp5
    public final Object[] b() {
        return this.s.b();
    }

    @Override // defpackage.gp5
    public final int d() {
        return this.s.d() + this.q;
    }

    @Override // defpackage.gp5
    public final int e() {
        return this.s.d() + this.q + this.r;
    }

    @Override // java.util.List
    public final Object get(int i) {
        os6.b(i, this.r);
        return this.s.get(i + this.q);
    }

    @Override // defpackage.xs5, java.util.List
    /* renamed from: i */
    public final xs5 subList(int i, int i2) {
        os6.c(i, i2, this.r);
        int i3 = this.q;
        return this.s.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r;
    }
}
