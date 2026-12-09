package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ix6 extends oz6 {
    public final transient int t;
    public final transient int u;
    public final /* synthetic */ oz6 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ix6(oz6 oz6Var, int i, int i2) {
        super((byte) 2);
        this.v = oz6Var;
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
        tn4.l(i, this.u);
        return this.v.get(i + this.t);
    }

    @Override // defpackage.oz6, java.util.List
    /* renamed from: h */
    public final oz6 subList(int i, int i2) {
        tn4.m(i, i2, this.u);
        int i3 = this.t;
        return this.v.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u;
    }
}
