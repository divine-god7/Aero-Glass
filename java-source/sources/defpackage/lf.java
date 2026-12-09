package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lf extends t92 {
    public v15 D;
    public w83 E;
    public mf F;
    public ar3 G;
    public ar3 H;
    public long I;
    public long J;
    public final kf K;
    public final kf L;
    public long M;

    public lf(v15 v15Var, w83 w83Var, mf mfVar) {
        super((byte) 1);
        this.D = v15Var;
        this.E = w83Var;
        this.F = mfVar;
        this.I = 0L;
        this.J = 0L;
        this.K = new kf(this, (byte) 1);
        this.L = new kf(this, (byte) 0);
        this.M = -9223372034707292160L;
    }

    @Override // defpackage.f53
    public final void Y0() {
        this.M = -9223372034707292160L;
    }

    @Override // defpackage.t92, defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        long j2;
        ar3 e = d33Var.e(j);
        if (k33Var.v()) {
            j2 = (e.o << 32) | (e.p & 4294967295L);
        } else {
            v15 v15Var = this.D;
            int i = e.o;
            if (v15Var == null) {
                j2 = (i << 32) | (e.p & 4294967295L);
                this.M = j2;
            } else {
                long j3 = (e.p & 4294967295L) | (i << 32);
                u15 a = v15Var.a(new kf(this, j3), null, null, new q41(this, j3, (byte) 3));
                j2 = ((b92) a.getValue()).a;
                this.M = ((b92) a.getValue()).a;
            }
        }
        boolean v = k33Var.v();
        t31 t31Var = t31.o;
        if (v) {
            this.G = e;
            this.I = j2;
            return k33Var.z0((int) (j2 >> 32), (int) (j2 & 4294967295L), t31Var, this.K);
        }
        this.H = e;
        this.J = j2;
        return k33Var.z0((int) (j2 >> 32), (int) (j2 & 4294967295L), t31Var, this.L);
    }
}
