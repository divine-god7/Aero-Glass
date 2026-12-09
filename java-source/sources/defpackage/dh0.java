package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dh0 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ tu4 p;

    public /* synthetic */ dh0(tu4 tu4Var, byte b) {
        this.o = b;
        this.p = tu4Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        vy3 vy3Var;
        vp2 vp2Var;
        ok2 c;
        char c2;
        long j;
        long j2;
        float f;
        ok2 c3;
        ok2 c4;
        ok2 c5;
        ok2 c6;
        byte b = this.o;
        tu4 tu4Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                return new va(tu4Var, (byte) 4);
            case 1:
                tu4Var.s();
                return t45.a;
            default:
                ok2 ok2Var = (ok2) obj;
                vp2 vp2Var2 = tu4Var.d;
                vy3 vy3Var2 = vy3.e;
                if (vp2Var2 != null) {
                    if (vp2Var2.p) {
                        vp2Var2 = null;
                    }
                    if (vp2Var2 != null) {
                        kx3 kx3Var = tu4Var.b;
                        long j3 = tu4Var.l().b;
                        int i = aw4.c;
                        kx3Var.a((int) (j3 >> 32));
                        tu4Var.b.a((int) (tu4Var.l().b & 4294967295L));
                        vp2 vp2Var3 = tu4Var.d;
                        long j4 = 0;
                        long U = (vp2Var3 == null || (c6 = vp2Var3.c()) == null) ? 0L : c6.U(tu4Var.j(true));
                        vp2 vp2Var4 = tu4Var.d;
                        if (vp2Var4 != null && (c5 = vp2Var4.c()) != null) {
                            j4 = c5.U(tu4Var.j(false));
                        }
                        vp2 vp2Var5 = tu4Var.d;
                        float f2 = 0.0f;
                        if (vp2Var5 == null || (c4 = vp2Var5.c()) == null) {
                            c2 = ' ';
                            j = j4;
                            j2 = 4294967295L;
                            f = 0.0f;
                        } else {
                            c2 = ' ';
                            j = j4;
                            j2 = 4294967295L;
                            f = Float.intBitsToFloat((int) (c4.U((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(vp2Var2.d() != null ? r4.a.c(r6).b : 0.0f) & 4294967295L)) & 4294967295L));
                        }
                        vp2 vp2Var6 = tu4Var.d;
                        if (vp2Var6 != null && (c3 = vp2Var6.c()) != null) {
                            f2 = Float.intBitsToFloat((int) (c3.U((Float.floatToRawIntBits(0.0f) << c2) | (Float.floatToRawIntBits(vp2Var2.d() != null ? r6.a.c(r7).b : 0.0f) & j2)) & j2));
                        }
                        int i2 = (int) (U >> c2);
                        int i3 = (int) (j >> c2);
                        vy3Var = new vy3(Math.min(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), Math.min(f, f2), Math.max(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3)), (vp2Var2.a.g.b() * 25.0f) + Math.max(Float.intBitsToFloat((int) (U & j2)), Float.intBitsToFloat((int) (j & j2))));
                        vp2Var = tu4Var.d;
                        if (vp2Var != null || (c = vp2Var.c()) == null) {
                            return null;
                        }
                        return (c.e0() && ok2Var.e0()) ? o35.i(ok2Var.x(w70.B(c).c(vy3Var.f())), vy3Var.e()) : vy3Var2;
                    }
                }
                vy3Var = vy3Var2;
                vp2Var = tu4Var.d;
                if (vp2Var != null) {
                }
                return null;
        }
    }
}
