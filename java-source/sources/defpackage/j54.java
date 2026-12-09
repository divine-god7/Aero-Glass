package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j54 extends pe0 implements ia1 {
    public final ia1 r;
    public final rh0 s;
    public final int t;
    public rh0 u;
    public ne0 v;

    public j54(ia1 ia1Var, rh0 rh0Var) {
        super(s90.q, p31.o);
        this.r = ia1Var;
        this.s = rh0Var;
        this.t = ((Number) rh0Var.t(new eb0((byte) 16), 0)).intValue();
    }

    @Override // defpackage.ax, defpackage.ci0
    public final ci0 d() {
        ne0 ne0Var = this.v;
        if (ne0Var instanceof ci0) {
            return (ci0) ne0Var;
        }
        return null;
    }

    @Override // defpackage.pe0, defpackage.ne0
    public final rh0 g() {
        rh0 rh0Var = this.u;
        return rh0Var == null ? p31.o : rh0Var;
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        try {
            Object v = v(ne0Var, obj);
            return v == bi0.o ? v : t45.a;
        } catch (Throwable th) {
            this.u = new dy0(ne0Var.g(), th);
            throw th;
        }
    }

    @Override // defpackage.ax
    public final StackTraceElement s() {
        return null;
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Throwable a = l24.a(obj);
        if (a != null) {
            this.u = new dy0(g(), a);
        }
        ne0 ne0Var = this.v;
        if (ne0Var != null) {
            ne0Var.h(obj);
        }
        return bi0.o;
    }

    public final Object v(ne0 ne0Var, Object obj) {
        rh0 g = ne0Var.g();
        or4.q(g);
        rh0 rh0Var = this.u;
        if (rh0Var != g) {
            if (rh0Var instanceof dy0) {
                throw new IllegalStateException(mo4.h("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((dy0) rh0Var).p + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) g.t(new y(this, (byte) 8), 0)).intValue() != this.t) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.s + ",\n\t\tbut emission happened in " + g + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.u = g;
        }
        this.v = ne0Var;
        qg1 qg1Var = l54.a;
        ia1 ia1Var = this.r;
        ia1Var.getClass();
        Object e = qg1Var.e(ia1Var, obj, this);
        if (!x92.j(e, bi0.o)) {
            this.v = null;
        }
        return e;
    }
}
