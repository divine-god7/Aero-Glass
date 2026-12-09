package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class z40 extends w40 {
    public final ha1 r;

    public z40(ha1 ha1Var, rh0 rh0Var, int i, b10 b10Var) {
        super(rh0Var, i, b10Var);
        this.r = ha1Var;
    }

    @Override // defpackage.w40, defpackage.ha1
    public final Object b(ia1 ia1Var, ne0 ne0Var) {
        Object b;
        int i = this.p;
        bi0 bi0Var = bi0.o;
        if (i == -3) {
            rh0 g = ne0Var.g();
            Boolean bool = Boolean.FALSE;
            eb0 eb0Var = new eb0((byte) 7);
            rh0 rh0Var = this.o;
            rh0 l = !((Boolean) rh0Var.t(eb0Var, bool)).booleanValue() ? g.l(rh0Var) : x92.v(g, rh0Var, false);
            if (x92.j(l, g)) {
                Object g2 = g(ia1Var, ne0Var);
                if (g2 == bi0Var) {
                    return g2;
                }
            } else {
                za6 za6Var = za6.p;
                if (x92.j(l.q(za6Var), g.q(za6Var))) {
                    b = sq6.b(l, sq6.a(ia1Var, ne0Var.g()), u42.Q(l), new n((Object) this, (ne0) null, (byte) 8), ne0Var);
                    if (b == bi0Var) {
                        return b;
                    }
                }
            }
            return t45.a;
        }
        Object b2 = super.b(ia1Var, ne0Var);
        if (b2 == bi0Var) {
            return b2;
        }
        return t45.a;
    }

    @Override // defpackage.w40
    public final Object d(zv3 zv3Var, ne0 ne0Var) {
        Object g = g(new qb4(zv3Var), ne0Var);
        return g == bi0.o ? g : t45.a;
    }

    public Object g(ia1 ia1Var, ne0 ne0Var) {
        Object b = this.r.b(ia1Var, ne0Var);
        return b == bi0.o ? b : t45.a;
    }

    @Override // defpackage.w40
    public final String toString() {
        return this.r + " -> " + super.toString();
    }
}
