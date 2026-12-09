package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class m72 extends w03 {
    public m72(n72 n72Var) {
        super(n72Var);
    }

    @Override // defpackage.u03
    public final int A0(i4 i4Var) {
        a13 a13Var = this.I.I.U.q;
        a13Var.getClass();
        q03 q03Var = a13Var.F;
        if (!a13Var.y) {
            kl2 kl2Var = a13Var.t;
            if (kl2Var.d == cl2.p) {
                q03Var.f = true;
                if (q03Var.b) {
                    kl2Var.f = true;
                    kl2Var.g = true;
                }
            } else {
                q03Var.g = true;
            }
        }
        m72 m72Var = a13Var.p().q0;
        Boolean valueOf = m72Var != null ? Boolean.valueOf(m72Var.C) : null;
        m72 m72Var2 = a13Var.p().q0;
        if (m72Var2 != null) {
            m72Var2.C = true;
        }
        a13Var.r();
        m72 m72Var3 = a13Var.p().q0;
        if (m72Var3 != null) {
            m72Var3.C = valueOf != null ? valueOf.booleanValue() : false;
        }
        Integer num = (Integer) q03Var.i.get(i4Var);
        int intValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.N.h(intValue, i4Var);
        return intValue;
    }

    @Override // defpackage.d33
    public final int V(int i) {
        q72 t = this.I.I.t();
        i33 l = t.l();
        gl2 gl2Var = (gl2) t.p;
        return l.e(gl2Var.T.d, gl2Var.l(), i);
    }

    @Override // defpackage.w03
    public final void c1() {
        a13 a13Var = this.I.I.U.q;
        a13Var.getClass();
        a13Var.K0();
    }

    @Override // defpackage.d33
    public final ar3 e(long j) {
        x0(j);
        cb3 cb3Var = this.I;
        z83 z = cb3Var.I.z();
        Object[] objArr = z.o;
        int i = z.q;
        for (int i2 = 0; i2 < i; i2++) {
            a13 a13Var = ((gl2) objArr[i2]).U.q;
            a13Var.getClass();
            a13Var.x = el2.q;
        }
        gl2 gl2Var = cb3Var.I;
        g1(gl2Var.K.c(this, gl2Var.l(), j));
        return this;
    }

    @Override // defpackage.d33
    public final int g(int i) {
        q72 t = this.I.I.t();
        i33 l = t.l();
        gl2 gl2Var = (gl2) t.p;
        return l.a(gl2Var.T.d, gl2Var.l(), i);
    }

    @Override // defpackage.d33
    public final int g0(int i) {
        q72 t = this.I.I.t();
        i33 l = t.l();
        gl2 gl2Var = (gl2) t.p;
        return l.b(gl2Var.T.d, gl2Var.l(), i);
    }

    @Override // defpackage.d33
    public final int j0(int i) {
        q72 t = this.I.I.t();
        i33 l = t.l();
        gl2 gl2Var = (gl2) t.p;
        return l.d(gl2Var.T.d, gl2Var.l(), i);
    }
}
