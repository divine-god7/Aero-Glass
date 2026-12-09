package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class r32 {
    public static final g53 a = th4.k(d53.a, u42.t);

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        if ((r15 & 8) != 0) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final defpackage.d52 r8, java.lang.String r9, defpackage.g53 r10, long r11, defpackage.ih1 r13, final int r14, final int r15) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r32.a(d52, java.lang.String, g53, long, ih1, int, int):void");
    }

    public static final void b(final am3 am3Var, final String str, final g53 g53Var, final long j, ih1 ih1Var, final int i) {
        am3 am3Var2;
        int i2;
        g53 g53Var2;
        g53 g53Var3;
        ih1Var.e0(-2142239481);
        if ((i & 6) == 0) {
            am3Var2 = am3Var;
            i2 = (ih1Var.h(am3Var2) ? 4 : 2) | i;
        } else {
            am3Var2 = am3Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.f(g53Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.e(j) ? 2048 : 1024;
        }
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            ih1Var.Z();
            if ((i & 1) != 0 && !ih1Var.B()) {
                ih1Var.X();
            }
            ih1Var.r();
            boolean z = (((i2 & 7168) ^ 3072) > 2048 && ih1Var.e(j)) || (i2 & 3072) == 2048;
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (z || P == g70Var) {
                P = g45.a(j, b80.l) ? null : new jy(5, j);
                ih1Var.m0(P);
            }
            d80 d80Var = (d80) P;
            d53 d53Var = d53.a;
            if (str != null) {
                ih1Var.d0(-536990979);
                boolean z2 = (i2 & 112) == 32;
                Object P2 = ih1Var.P();
                if (z2 || P2 == g70Var) {
                    P2 = new p32(str, (byte) 0);
                    ih1Var.m0(P2);
                }
                g53 b = va4.b(d53Var, false, (bg1) P2);
                ih1Var.q(false);
                g53Var2 = b;
            } else {
                ih1Var.d0(-536832197);
                ih1Var.q(false);
                g53Var2 = d53Var;
            }
            if (!rh4.a(am3Var2.e(), 9205357640488583168L)) {
                long e = am3Var2.e();
                if (!Float.isInfinite(Float.intBitsToFloat((int) (e >> 32))) || !Float.isInfinite(Float.intBitsToFloat((int) (e & 4294967295L)))) {
                    g53Var3 = d53Var;
                    wz.a(w70.Y(g53Var.f(g53Var3), am3Var2, null, ae0.b, 0.0f, d80Var, 22).f(g53Var2), ih1Var, 0);
                }
            }
            g53Var3 = a;
            wz.a(w70.Y(g53Var.f(g53Var3), am3Var2, null, ae0.b, 0.0f, d80Var, 22).f(g53Var2), ih1Var, 0);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: q32
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    r32.b(am3.this, str, g53Var, j, (ih1) obj, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }
}
