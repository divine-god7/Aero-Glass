package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d84 implements q84 {
    public static final f44 k = new f44(new nk3(23), new c84(0), 15);
    public final qm3 a;
    public float g;
    public final qm3 b = new qm3(0);
    public final qm3 c = new qm3(0);
    public final tm3 d = ux5.x(Boolean.FALSE);
    public final u73 e = new u73();
    public final qm3 f = new qm3(Integer.MAX_VALUE);
    public final pq0 h = new pq0(new iz1(this, 28));
    public final ov0 i = mj4.b(new b84(this, (byte) 0));
    public final ov0 j = mj4.b(new b84(this, (byte) 1));

    public d84(int i) {
        this.a = new qm3(i);
    }

    @Override // defpackage.q84
    public final boolean a() {
        return ((Boolean) this.j.getValue()).booleanValue();
    }

    @Override // defpackage.q84
    public final boolean b() {
        return this.h.b();
    }

    @Override // defpackage.q84
    public final boolean c() {
        return ((Boolean) this.i.getValue()).booleanValue();
    }

    @Override // defpackage.q84
    public final Object d(b93 b93Var, pg1 pg1Var, pe0 pe0Var) {
        Object d = this.h.d(b93Var, pg1Var, pe0Var);
        return d == bi0.o ? d : t45.a;
    }

    @Override // defpackage.q84
    public final float e(float f) {
        return this.h.e(f);
    }
}
