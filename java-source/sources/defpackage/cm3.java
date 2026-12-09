package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class cm3 extends f53 implements xk2, g01 {
    public am3 C;
    public boolean D;
    public h4 E;
    public be0 F;
    public float G;
    public d80 H;

    public static boolean f1(long j) {
        return !rh4.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L))) & Integer.MAX_VALUE) < 2139095040;
    }

    public static boolean g1(long j) {
        return !rh4.a(j, 9205357640488583168L) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32))) & Integer.MAX_VALUE) < 2139095040;
    }

    @Override // defpackage.xk2
    public final int K(u03 u03Var, d33 d33Var, int i) {
        if (!e1()) {
            return d33Var.j0(i);
        }
        long h1 = h1(pd0.b(0, i, 0, 0, 13));
        return Math.max(od0.i(h1), d33Var.j0(i));
    }

    @Override // defpackage.f53
    public final boolean T0() {
        return false;
    }

    @Override // defpackage.g01
    public final void Y(il2 il2Var) {
        d40 d40Var = il2Var.o;
        long e = this.C.e();
        long floatToRawIntBits = (Float.floatToRawIntBits(g1(e) ? Float.intBitsToFloat((int) (e >> 32)) : Float.intBitsToFloat((int) (d40Var.d() >> 32))) << 32) | (Float.floatToRawIntBits(f1(e) ? Float.intBitsToFloat((int) (e & 4294967295L)) : Float.intBitsToFloat((int) (d40Var.d() & 4294967295L))) & 4294967295L);
        long W = (Float.intBitsToFloat((int) (d40Var.d() >> 32)) == 0.0f || Float.intBitsToFloat((int) (d40Var.d() & 4294967295L)) == 0.0f) ? 0L : kp0.W(floatToRawIntBits, this.F.e(floatToRawIntBits, d40Var.d()));
        long a = this.E.a((Math.round(Float.intBitsToFloat((int) (W >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (W & 4294967295L))) & 4294967295L), (Math.round(Float.intBitsToFloat((int) (d40Var.d() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (d40Var.d() & 4294967295L))) & 4294967295L), il2Var.getLayoutDirection());
        float f = (int) (a >> 32);
        float f2 = (int) (a & 4294967295L);
        ((m04) d40Var.p.o).s(f, f2);
        try {
            this.C.c(il2Var, W, this.G, this.H);
            ((m04) d40Var.p.o).s(-f, -f2);
            il2Var.a();
        } catch (Throwable th) {
            ((m04) d40Var.p.o).s(-f, -f2);
            throw th;
        }
    }

    @Override // defpackage.xk2
    public final j33 e(k33 k33Var, d33 d33Var, long j) {
        ar3 e = d33Var.e(h1(j));
        return k33Var.z0(e.o, e.p, t31.o, new f6(e, (byte) 4));
    }

    @Override // defpackage.xk2
    public final int e0(u03 u03Var, d33 d33Var, int i) {
        if (!e1()) {
            return d33Var.V(i);
        }
        long h1 = h1(pd0.b(0, 0, 0, i, 7));
        return Math.max(od0.j(h1), d33Var.V(i));
    }

    public final boolean e1() {
        return this.D && this.C.e() != 9205357640488583168L;
    }

    @Override // defpackage.xk2
    public final int g(u03 u03Var, d33 d33Var, int i) {
        if (!e1()) {
            return d33Var.g0(i);
        }
        long h1 = h1(pd0.b(0, 0, 0, i, 7));
        return Math.max(od0.j(h1), d33Var.g0(i));
    }

    public final long h1(long j) {
        boolean z = false;
        boolean z2 = od0.d(j) && od0.c(j);
        if (od0.f(j) && od0.e(j)) {
            z = true;
        }
        if ((!e1() && z2) || z) {
            return od0.a(j, od0.h(j), 0, od0.g(j), 0, 10);
        }
        long e = this.C.e();
        int round = g1(e) ? Math.round(Float.intBitsToFloat((int) (e >> 32))) : od0.j(j);
        int round2 = f1(e) ? Math.round(Float.intBitsToFloat((int) (e & 4294967295L))) : od0.i(j);
        int g = pd0.g(round, j);
        long floatToRawIntBits = (Float.floatToRawIntBits(pd0.f(round2, j)) & 4294967295L) | (Float.floatToRawIntBits(g) << 32);
        if (e1()) {
            long floatToRawIntBits2 = (Float.floatToRawIntBits(!g1(this.C.e()) ? Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) : Float.intBitsToFloat((int) (this.C.e() >> 32))) << 32) | (Float.floatToRawIntBits(!f1(this.C.e()) ? Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) : Float.intBitsToFloat((int) (this.C.e() & 4294967295L))) & 4294967295L);
            floatToRawIntBits = (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) == 0.0f || Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) == 0.0f) ? 0L : kp0.W(floatToRawIntBits2, this.F.e(floatToRawIntBits2, floatToRawIntBits));
        }
        return od0.a(j, pd0.g(Math.round(Float.intBitsToFloat((int) (floatToRawIntBits >> 32))), j), 0, pd0.f(Math.round(Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L))), j), 0, 10);
    }

    @Override // defpackage.xk2
    public final int p(u03 u03Var, d33 d33Var, int i) {
        if (!e1()) {
            return d33Var.g(i);
        }
        long h1 = h1(pd0.b(0, i, 0, 0, 13));
        return Math.max(od0.i(h1), d33Var.g(i));
    }

    public final String toString() {
        return "PainterModifier(painter=" + this.C + ", sizeToIntrinsics=" + this.D + ", alignment=" + this.E + ", alpha=" + this.G + ", colorFilter=" + this.H + ")";
    }
}
