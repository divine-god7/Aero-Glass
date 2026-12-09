package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hh4 extends f53 implements xk2, wa4 {
    public float C;
    public float D;
    public float E;
    public float F;
    public long G;
    public pf4 H;
    public boolean I;
    public long J;
    public long K;
    public byte L;
    public kk2 M;
    public e6 N;

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        ar3 e = d33Var.e(j);
        return k33Var.z0(e.o, e.p, t31.o, new v4(e, this, (byte) 14));
    }

    @Override // defpackage.wa4
    public final boolean i() {
        return false;
    }

    public final String toString() {
        float f = this.C;
        float f2 = this.D;
        float f3 = this.E;
        float f4 = this.F;
        String b = o15.b(this.G);
        pf4 pf4Var = this.H;
        boolean z = this.I;
        String h = b80.h(this.J);
        String h2 = b80.h(this.K);
        String Z = o35.Z(this.L);
        kk2 kk2Var = this.M;
        StringBuilder r = ru3.r("SimpleGraphicsLayerModifier(scaleX=", f, ", scaleY=", f2, ", alpha = ");
        ge.r(r, f3, ", translationX=0.0, translationY=0.0, shadowElevation=0.0, rotationX=0.0, rotationY=0.0, rotationZ=0.0, cameraDistance=", f4, ", transformOrigin=");
        r.append(b);
        r.append(", shape=");
        r.append(pf4Var);
        r.append(", clip=");
        r.append(z);
        r.append(", renderEffect=null, ambientShadowColor=");
        r.append(h);
        r.append(", spotShadowColor=");
        ru3.y(r, h2, ", compositingStrategy=CompositingStrategy(value=0), blendMode=", Z, ", colorFilter=nulloutsets=");
        r.append(kk2Var);
        r.append(")");
        return r.toString();
    }

    @Override // defpackage.wa4
    public final void w0(hb4 hb4Var) {
        if (this.I) {
            eb4.l(hb4Var, this.H);
        }
    }
}
