package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
final class ut1 extends m53 {
    public final float a;
    public final long b;
    public final pf4 c;
    public final long d;
    public final long e;
    public final kk2 f;

    public ut1(float f, long j, pf4 pf4Var, long j2, long j3, kk2 kk2Var) {
        this.a = f;
        this.b = j;
        this.c = pf4Var;
        this.d = j2;
        this.e = j3;
        this.f = kk2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ut1)) {
            return false;
        }
        ut1 ut1Var = (ut1) obj;
        if (Float.compare(1.0f, 1.0f) != 0 || Float.compare(1.0f, 1.0f) != 0 || Float.compare(this.a, ut1Var.a) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(0.0f, 0.0f) != 0 || Float.compare(8.0f, 8.0f) != 0 || !o15.a(this.b, ut1Var.b) || !x92.j(this.c, ut1Var.c)) {
            return false;
        }
        long j = ut1Var.d;
        int i = b80.m;
        return g45.a(this.d, j) && g45.a(this.e, ut1Var.e) && x92.j(this.f, ut1Var.f);
    }

    @Override // defpackage.m53
    public final f53 h() {
        hh4 hh4Var = new hh4();
        hh4Var.C = 1.0f;
        hh4Var.D = 1.0f;
        hh4Var.E = this.a;
        hh4Var.F = 8.0f;
        hh4Var.G = this.b;
        hh4Var.H = this.c;
        hh4Var.I = true;
        hh4Var.J = this.d;
        hh4Var.K = this.e;
        hh4Var.L = (byte) 3;
        hh4Var.M = this.f;
        hh4Var.N = new e6(hh4Var, (byte) 27);
        return hh4Var;
    }

    public final int hashCode() {
        int c = ge.c(8.0f, ge.c(0.0f, ge.c(0.0f, ge.c(0.0f, ge.c(0.0f, ge.c(0.0f, ge.c(0.0f, ge.c(this.a, ge.c(1.0f, Float.hashCode(1.0f) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        int i = o15.c;
        int c2 = yk2.c((this.c.hashCode() + yk2.b(c, 31, this.b)) * 31, 961, true);
        int i2 = b80.m;
        return this.f.hashCode() + ru3.c(3, ru3.c(0, yk2.b(yk2.b(c2, 31, this.d), 31, this.e), 31), 961);
    }

    @Override // defpackage.m53
    public final void i(f53 f53Var) {
        cb3 cb3Var;
        hh4 hh4Var = (hh4) f53Var;
        hh4Var.C = 1.0f;
        hh4Var.D = 1.0f;
        hh4Var.E = this.a;
        hh4Var.F = 8.0f;
        hh4Var.G = this.b;
        hh4Var.H = this.c;
        hh4Var.I = true;
        hh4Var.J = this.d;
        hh4Var.K = this.e;
        hh4Var.L = (byte) 3;
        hh4Var.M = this.f;
        e6 e6Var = hh4Var.N;
        if (hh4Var.o.B && (cb3Var = x92.U(hh4Var, 2).J) != null) {
            cb3Var.K1(e6Var, true);
        }
    }

    public final String toString() {
        String b = o15.b(this.b);
        String h = b80.h(this.d);
        String h2 = b80.h(this.e);
        String Z = o35.Z(3);
        StringBuilder sb = new StringBuilder("GraphicsLayerElement(scaleX=1.0, scaleY=1.0, alpha=");
        sb.append(this.a);
        sb.append(", translationX=0.0, translationY=0.0, shadowElevation=0.0, rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=8.0, transformOrigin=");
        sb.append(b);
        sb.append(", shape=");
        sb.append(this.c);
        sb.append(", clip=true, renderEffect=null, ambientShadowColor=");
        sb.append(h);
        sb.append(", spotShadowColor=");
        ru3.y(sb, h2, ", compositingStrategy=CompositingStrategy(value=0), blendMode=", Z, ", colorFilter=null, outsets=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
