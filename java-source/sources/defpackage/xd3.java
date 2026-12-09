package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class xd3 extends f53 implements nc3, a55 {
    public bg1 C;
    public ay4 D;
    public zm4 E;
    public boolean F;
    public boolean G;
    public tz3 H;
    public final iz1 I = new iz1(this, 21);

    public xd3(bg1 bg1Var) {
        this.C = bg1Var;
    }

    @Override // defpackage.a55
    public final void R0() {
        f1();
    }

    @Override // defpackage.f53
    public final void W0() {
        ay4 ay4Var = this.D;
        if (ay4Var != null) {
            ay4Var.b();
        }
        this.D = nm3.c(this, this.I);
    }

    @Override // defpackage.f53
    public final void X0() {
        ay4 ay4Var = this.D;
        if (ay4Var != null) {
            ay4Var.b();
        }
        f1();
    }

    @Override // defpackage.f53
    public final void Y0() {
        f1();
        zm4 zm4Var = this.E;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        this.E = null;
        this.F = false;
        this.H = null;
    }

    public final void e1(tz3 tz3Var) {
        this.H = tz3Var;
        long j = tz3Var.e;
        int i = (int) (j >> 32);
        int i2 = (int) j;
        long j2 = tz3Var.a;
        int i3 = (int) (j2 >> 32);
        int min = Math.min(Math.max(i3, 0), i);
        int i4 = (int) j2;
        int min2 = Math.min(Math.max(i4, 0), i2);
        long j3 = tz3Var.b;
        int i5 = (int) (j3 >> 32);
        int max = Math.max(Math.min(i5, i), 0);
        int i6 = (int) j3;
        int max2 = Math.max(Math.min(i6, i2), 0);
        int i7 = (i6 - i4) * (i5 - i3);
        float max3 = Math.max((max2 - min2) * (max - min), 0) / Math.min((i2 - 0) * (i - 0), i7);
        boolean z = max3 > 0.05f || max3 == 1.0f;
        if (z != this.F) {
            this.F = z;
            zm4 zm4Var = this.E;
            if (zm4Var != null) {
                zm4Var.e(null);
            }
            this.E = null;
            if (z != this.G) {
                g1();
            }
        }
    }

    public final void f1() {
        zm4 zm4Var = this.E;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        this.E = null;
        this.F = false;
        if (this.G) {
            g1();
        }
    }

    public final void g1() {
        zm4 zm4Var = this.E;
        if (zm4Var != null) {
            zm4Var.e(null);
        }
        this.E = null;
        this.C.k(Boolean.valueOf(this.F));
        this.G = this.F;
    }

    @Override // defpackage.nc3
    public final void U() {
    }
}
