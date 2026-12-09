package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ll2 implements hp4, k33 {
    public final /* synthetic */ ol2 o;
    public final /* synthetic */ ul2 p;

    public ll2(ul2 ul2Var) {
        this.p = ul2Var;
        this.o = ul2Var.v;
    }

    @Override // defpackage.tu0
    public final long A(long j) {
        return this.o.A(j);
    }

    @Override // defpackage.tu0
    public final long B0(float f) {
        return this.o.B0(f);
    }

    @Override // defpackage.tu0
    public final float D(float f) {
        return this.o.b() * f;
    }

    @Override // defpackage.tu0
    public final float L0(int i) {
        return this.o.L0(i);
    }

    @Override // defpackage.hp4
    public final List O(pg1 pg1Var, Object obj) {
        ul2 ul2Var = this.p;
        gl2 gl2Var = ul2Var.o;
        q83 q83Var = ul2Var.u;
        gl2 gl2Var2 = (gl2) q83Var.g(obj);
        if (gl2Var2 != null && ((y83) gl2Var.o()).o.i(gl2Var2) < ul2Var.r) {
            return gl2Var2.m();
        }
        q83 q83Var2 = ul2Var.z;
        q83 q83Var3 = ul2Var.x;
        z83 z83Var = ul2Var.A;
        if (z83Var.q < ul2Var.s) {
            h72.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        gl2 gl2Var3 = (gl2) q83Var.g(obj);
        int i = z83Var.q;
        int i2 = ul2Var.s;
        if (i == i2) {
            z83Var.b(obj);
        } else {
            Object[] objArr = z83Var.o;
            Object obj2 = objArr[i2];
            objArr[i2] = obj;
        }
        ul2Var.s++;
        boolean b = q83Var3.b(obj);
        if (b || gl2Var3 != null) {
            if (!b && gl2Var3 != null) {
                ul2Var.j(((y83) gl2Var.o()).o.i(gl2Var3), ((y83) gl2Var.o()).o.q);
                ul2Var.C++;
                q83Var.k(obj);
                q83Var3.m(obj, gl2Var3);
                q83Var2.m(obj, ul2Var.e(obj));
                if (gl2Var.I()) {
                    ul2Var.h();
                }
            }
            gl2 gl2Var4 = (gl2) q83Var3.g(obj);
            ml2 ml2Var = gl2Var4 != null ? (ml2) ul2Var.t.g(gl2Var4) : null;
            if (ml2Var != null && ml2Var.d) {
                ul2Var.m(gl2Var4, obj, false, pg1Var);
            }
            if ((ml2Var != null ? ml2Var.f : null) != null) {
                ul2Var.b(ml2Var, true);
            }
        } else {
            ul2Var.k(obj, pg1Var, false);
            q83Var2.m(obj, ul2Var.e(obj));
        }
        gl2 gl2Var5 = (gl2) q83Var3.g(obj);
        if (gl2Var5 == null) {
            return s31.o;
        }
        List y0 = gl2Var5.U.p.y0();
        int size = y0.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((h33) ((y83) y0).get(i3)).t.b = true;
        }
        return y0;
    }

    @Override // defpackage.tu0
    public final float O0(float f) {
        return f / this.o.b();
    }

    @Override // defpackage.tu0
    public final int P(long j) {
        return this.o.P(j);
    }

    @Override // defpackage.tu0
    public final float T(long j) {
        return this.o.T(j);
    }

    @Override // defpackage.k33
    public final j33 Z(int i, int i2, Map map, bg1 bg1Var, bg1 bg1Var2) {
        return this.o.Z(i, i2, map, bg1Var, bg1Var2);
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.o.p;
    }

    @Override // defpackage.tu0
    public final int d0(float f) {
        return this.o.d0(f);
    }

    @Override // defpackage.q92
    public final pk2 getLayoutDirection() {
        return this.o.o;
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.o.q;
    }

    @Override // defpackage.tu0
    public final long t0(long j) {
        return this.o.t0(j);
    }

    @Override // defpackage.q92
    public final boolean v() {
        return this.o.v();
    }

    @Override // defpackage.tu0
    public final float v0(long j) {
        return this.o.v0(j);
    }

    @Override // defpackage.tu0
    public final long z(float f) {
        return this.o.z(f);
    }

    @Override // defpackage.k33
    public final j33 z0(int i, int i2, Map map, bg1 bg1Var) {
        return this.o.Z(i, i2, map, null, bg1Var);
    }
}
