package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rc3 implements xo, s65 {
    public final int o;
    public int p;
    public final Object q;

    public rc3(int i, int i2, c21 c21Var) {
        this.o = i;
        this.p = i2;
        this.q = new m40(new fa1(i, i2, c21Var));
    }

    @Override // defpackage.xo
    public void b(int i, Object obj) {
        ((xo) this.q).b(i + (this.p == 0 ? this.o : 0), obj);
    }

    @Override // defpackage.xo
    public void c(Object obj) {
        this.p++;
        ((xo) this.q).c(obj);
    }

    @Override // defpackage.xo
    public void e() {
        ((xo) this.q).e();
    }

    @Override // defpackage.xo
    public void f(int i, Object obj) {
        ((xo) this.q).f(i + (this.p == 0 ? this.o : 0), obj);
    }

    @Override // defpackage.xo
    public void h(int i, int i2, int i3) {
        int i4 = this.p == 0 ? this.o : 0;
        ((xo) this.q).h(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.xo
    public Object i() {
        return ((xo) this.q).i();
    }

    @Override // defpackage.xo
    public void j(int i, int i2) {
        ((xo) this.q).j(i + (this.p == 0 ? this.o : 0), i2);
    }

    @Override // defpackage.s65
    public int k() {
        return this.p;
    }

    @Override // defpackage.xo
    public void l(pg1 pg1Var, Object obj) {
        ((xo) this.q).l(pg1Var, obj);
    }

    @Override // defpackage.xo
    public void m() {
        if (this.p <= 0) {
            cc0.a("OffsetApplier up called with no corresponding down");
        }
        this.p--;
        ((xo) this.q).m();
    }

    @Override // defpackage.q65
    public lg n(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        return ((m40) this.q).n(j, lgVar, lgVar2, lgVar3);
    }

    @Override // defpackage.s65
    public int o() {
        return this.o;
    }

    @Override // defpackage.q65
    public lg p(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        return ((m40) this.q).p(j, lgVar, lgVar2, lgVar3);
    }

    public int r() {
        return this.p;
    }

    public zf1 s() {
        return (zf1) this.q;
    }

    public int t() {
        return this.o;
    }

    public rc3(int i, int i2, zf1 zf1Var) {
        this.o = i;
        this.p = i2;
        this.q = zf1Var;
    }

    public rc3(xo xoVar, int i) {
        this.q = xoVar;
        this.o = i;
    }
}
