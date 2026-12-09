package defpackage;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sn2 implements k33 {
    public final mn2 o;
    public final hp4 p;
    public final nn2 q;
    public final s73 r;

    public sn2(mn2 mn2Var, hp4 hp4Var) {
        this.o = mn2Var;
        this.p = hp4Var;
        this.q = (nn2) mn2Var.b.a();
        s82.a();
        this.r = new s73();
    }

    @Override // defpackage.tu0
    public final long A(long j) {
        return this.p.A(j);
    }

    @Override // defpackage.tu0
    public final long B0(float f) {
        return this.p.B0(f);
    }

    @Override // defpackage.tu0
    public final float D(float f) {
        return this.p.D(f);
    }

    @Override // defpackage.tu0
    public final float L0(int i) {
        return this.p.L0(i);
    }

    @Override // defpackage.tu0
    public final float O0(float f) {
        return this.p.O0(f);
    }

    @Override // defpackage.tu0
    public final int P(long j) {
        return this.p.P(j);
    }

    @Override // defpackage.tu0
    public final float T(long j) {
        return this.p.T(j);
    }

    @Override // defpackage.k33
    public final j33 Z(int i, int i2, Map map, bg1 bg1Var, bg1 bg1Var2) {
        return this.p.Z(i, i2, map, bg1Var, bg1Var2);
    }

    public final List a(int i) {
        s73 s73Var = this.r;
        List list = (List) s73Var.b(i);
        if (list != null) {
            return list;
        }
        nn2 nn2Var = this.q;
        Object b = nn2Var.b(i);
        List O = this.p.O(this.o.a(i, b, nn2Var.c(i)), b);
        s73Var.i(i, O);
        return O;
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.p.b();
    }

    @Override // defpackage.tu0
    public final int d0(float f) {
        return this.p.d0(f);
    }

    @Override // defpackage.q92
    public final pk2 getLayoutDirection() {
        return this.p.getLayoutDirection();
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.p.n();
    }

    @Override // defpackage.tu0
    public final long t0(long j) {
        return this.p.t0(j);
    }

    @Override // defpackage.q92
    public final boolean v() {
        return this.p.v();
    }

    @Override // defpackage.tu0
    public final float v0(long j) {
        return this.p.v0(j);
    }

    @Override // defpackage.tu0
    public final long z(float f) {
        return this.p.z(f);
    }

    @Override // defpackage.k33
    public final j33 z0(int i, int i2, Map map, bg1 bg1Var) {
        return this.p.z0(i, i2, map, bg1Var);
    }
}
