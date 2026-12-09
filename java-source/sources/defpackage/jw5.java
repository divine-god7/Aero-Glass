package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jw5 extends nw5 {
    public final transient int t;
    public final transient int u;
    public final /* synthetic */ nw5 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jw5(nw5 nw5Var, int i, int i2) {
        super((byte) 0);
        this.v = nw5Var;
        this.t = i;
        this.u = i2;
    }

    @Override // defpackage.cw5
    public final int d() {
        return this.v.e() + this.t + this.u;
    }

    @Override // defpackage.cw5
    public final int e() {
        return this.v.e() + this.t;
    }

    @Override // defpackage.cw5
    public final Object[] f() {
        return this.v.f();
    }

    @Override // java.util.List
    public final Object get(int i) {
        im4.i(i, this.u);
        return this.v.get(i + this.t);
    }

    @Override // defpackage.nw5, java.util.List
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final nw5 subList(int i, int i2) {
        im4.k(i, i2, this.u);
        int i3 = this.t;
        return this.v.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u;
    }
}
