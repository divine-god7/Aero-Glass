package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class pq0 implements q84 {
    public final bg1 a;
    public final oq0 b = new oq0(this);
    public final i93 c = new i93();
    public final tm3 d;
    public final tm3 e;
    public final tm3 f;

    public pq0(bg1 bg1Var) {
        this.a = bg1Var;
        Boolean bool = Boolean.FALSE;
        this.d = ux5.x(bool);
        this.e = ux5.x(bool);
        this.f = ux5.x(bool);
    }

    @Override // defpackage.q84
    public final boolean b() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @Override // defpackage.q84
    public final Object d(b93 b93Var, pg1 pg1Var, pe0 pe0Var) {
        Object o = n63.o(new s4(this, b93Var, pg1Var, null, (byte) 3), pe0Var);
        return o == bi0.o ? o : t45.a;
    }

    @Override // defpackage.q84
    public final float e(float f) {
        return ((Number) this.a.k(Float.valueOf(f))).floatValue();
    }
}
