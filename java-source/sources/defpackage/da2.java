package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class da2 implements k33, q92 {
    public final /* synthetic */ q92 o;
    public final pk2 p;

    public da2(q92 q92Var, pk2 pk2Var) {
        this.o = q92Var;
        this.p = pk2Var;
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
        return this.o.D(f);
    }

    @Override // defpackage.tu0
    public final float L0(int i) {
        return this.o.L0(i);
    }

    @Override // defpackage.tu0
    public final float O0(float f) {
        return this.o.O0(f);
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
        if (i < 0) {
            i = 0;
        }
        if (i2 < 0) {
            i2 = 0;
        }
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            h72.b("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ca2(i, i2, map, bg1Var);
    }

    @Override // defpackage.tu0
    public final float b() {
        return this.o.b();
    }

    @Override // defpackage.tu0
    public final int d0(float f) {
        return this.o.d0(f);
    }

    @Override // defpackage.q92
    public final pk2 getLayoutDirection() {
        return this.p;
    }

    @Override // defpackage.tu0
    public final float n() {
        return this.o.n();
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
}
