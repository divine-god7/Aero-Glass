package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class jm6 {
    public static final void a(uc3 uc3Var, h4 h4Var, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-1090171650);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ih1Var.f(uc3Var) : ih1Var.h(uc3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.f(h4Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 256 : 128;
        }
        boolean z = true;
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            boolean z2 = (i2 & 112) == 32;
            if ((i2 & 14) != 4 && ((i2 & 8) == 0 || !ih1Var.f(uc3Var))) {
                z = false;
            }
            boolean z3 = z2 | z;
            Object P = ih1Var.P();
            if (z3 || P == yb0.a) {
                P = new mu1(h4Var, uc3Var);
                ih1Var.m0(P);
            }
            bb.a((mu1) P, null, new au3(false, t94.o, false), ab0Var, ih1Var, ((i2 << 3) & 7168) | 384, 2);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new kb((byte) 0, i, uc3Var, h4Var, ab0Var);
        }
    }

    public static final void b(final uc3 uc3Var, final boolean z, final u14 u14Var, final boolean z2, long j, final float f, final g53 g53Var, ih1 ih1Var, final int i) {
        int i2;
        final long j2;
        int i3;
        long j3;
        final boolean z3;
        ih1Var.e0(-466280168);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ih1Var.f(uc3Var) : ih1Var.h(uc3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.d(u14Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= ih1Var.g(z2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= 8192;
        }
        if ((1572864 & i) == 0) {
            i2 |= ih1Var.f(g53Var) ? 1048576 : 524288;
        }
        if (ih1Var.U(i2 & 1, (533651 & i2) != 533650)) {
            ih1Var.Z();
            if ((i & 1) == 0 || ih1Var.B()) {
                i3 = i2 & (-57345);
                j3 = 9205357640488583168L;
            } else {
                ih1Var.X();
                i3 = i2 & (-57345);
                j3 = j;
            }
            ih1Var.r();
            u14 u14Var2 = u14.p;
            u14 u14Var3 = u14.o;
            if (z) {
                gb4 gb4Var = oa4.a;
                z3 = (u14Var == u14Var3 && !z2) || (u14Var == u14Var2 && z2);
            } else {
                gb4 gb4Var2 = oa4.a;
                z3 = (u14Var != u14Var3 || z2) && !(u14Var == u14Var2 && z2);
            }
            ey eyVar = z3 ? o90.c : o90.b;
            int i4 = i3 & 14;
            boolean g = (i4 == 4 || ((i3 & 8) != 0 && ih1Var.h(uc3Var))) | ((i3 & 112) == 32) | ih1Var.g(z3);
            Object P = ih1Var.P();
            if (g || P == yb0.a) {
                P = new bg1() { // from class: mb
                    @Override // defpackage.bg1
                    public final Object k(Object obj) {
                        hb4 hb4Var = (hb4) obj;
                        long a = uc3.this.a();
                        hb4Var.b(oa4.a, new na4(z ? lu1.p : lu1.q, a, z3 ? ma4.o : ma4.q, (9223372034707292159L & a) != 9205357640488583168L));
                        return t45.a;
                    }
                };
                ih1Var.m0(P);
            }
            final g53 b = va4.b(g53Var, false, (bg1) P);
            final x75 x75Var = (x75) ih1Var.j(qc0.t);
            long j4 = j3;
            ey eyVar2 = eyVar;
            j2 = j4;
            a(uc3Var, eyVar2, d7.I(1365123137, new pg1() { // from class: nb
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ih1 ih1Var2 = (ih1) obj;
                    int intValue = ((Integer) obj2).intValue();
                    if (ih1Var2.U(intValue & 1, (intValue & 3) != 2)) {
                        b33.a(qc0.t.a(x75.this), d7.I(1260045569, new pb(j2, z3, b, uc3Var), ih1Var2), ih1Var2, 56);
                    } else {
                        ih1Var2.X();
                    }
                    return t45.a;
                }
            }, ih1Var), ih1Var, i4 | 384);
        } else {
            ih1Var.X();
            j2 = j;
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            final long j5 = j2;
            u.d = new pg1() { // from class: ob
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    jm6.b(uc3.this, z, u14Var, z2, j5, f, g53Var, (ih1) obj, e44.Z(i | 1));
                    return t45.a;
                }
            };
        }
    }

    public static final void c(final int i, final zf1 zf1Var, ih1 ih1Var, final g53 g53Var, final boolean z) {
        int i2;
        ih1Var.e0(2111672474);
        if ((i & 6) == 0) {
            i2 = (ih1Var.f(g53Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (ih1Var.h(zf1Var) ? 32 : 16) | (ih1Var.g(z) ? 256 : 128);
        byte b = 0;
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            gb4 gb4Var = oa4.a;
            ik4.a(ih1Var, w70.u(th4.l(g53Var, 25.0f, 25.0f), new sb(zf1Var, z, b)));
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: rb
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    jm6.c(e44.Z(i | 1), zf1Var, (ih1) obj, g53Var, z);
                    return t45.a;
                }
            };
        }
    }

    public static final Intent d(Context context) {
        context.getClass();
        return new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", context.getPackageName(), null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        if (r1 <= r6.getHeight()) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.z8 e(defpackage.m20 r31, float r32) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jm6.e(m20, float):z8");
    }
}
