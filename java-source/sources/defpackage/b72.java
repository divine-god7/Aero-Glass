package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b72 implements hn4 {
    public Float o;
    public Float p;
    public final tm3 q;
    public hs4 r;
    public boolean s;
    public boolean t;
    public long u;
    public final /* synthetic */ c72 v;

    public b72(c72 c72Var, Float f, Float f2, a72 a72Var) {
        n35 n35Var = w70.f;
        this.v = c72Var;
        this.o = f;
        this.p = f2;
        this.q = ux5.x(f);
        this.r = new hs4(a72Var, n35Var, this.o, this.p, null);
    }

    @Override // defpackage.hn4
    public final Object getValue() {
        return this.q.getValue();
    }
}
