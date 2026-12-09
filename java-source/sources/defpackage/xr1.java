package defpackage;

import android.graphics.Bitmap;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class xr1 implements qg1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ long p;
    public final /* synthetic */ Object q;

    public /* synthetic */ xr1(long j, w83 w83Var) {
        this.p = j;
        this.q = w83Var;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        boolean z;
        float f;
        byte b = this.o;
        t45 t45Var = t45.a;
        g70 g70Var = yb0.a;
        boolean z2 = true;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                zb3 zb3Var = (zb3) obj4;
                e00 e00Var = (e00) obj;
                ih1 ih1Var = (ih1) obj2;
                int intValue = ((Integer) obj3).intValue();
                e00Var.getClass();
                int i = 2;
                if ((intValue & 6) == 0) {
                    intValue |= ih1Var.f(e00Var) ? 4 : 2;
                }
                if (!ih1Var.U(intValue & 1, (intValue & 19) != 18)) {
                    ih1Var.X();
                    break;
                } else {
                    float f2 = ((ey0) or4.J(new ey0(e00Var.b()), new ey0(e00Var.c() * 0.6f))).o;
                    float f3 = f2 * 0.78f;
                    float c = (e00Var.c() - f3) / 2.0f;
                    ih1Var.d0(1847201767);
                    Iterator it = w70.R(new dm3(zb3Var.m, Float.valueOf(-1.0f)), new dm3(zb3Var.n, Float.valueOf(1.0f))).iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        long j = this.p;
                        if (!hasNext) {
                            ih1Var.q(false);
                            ps1.c(zb3Var.e, f2, j, ps1.X, ih1Var, 3072);
                            break;
                        } else {
                            dm3 dm3Var = (dm3) it.next();
                            Bitmap bitmap = (Bitmap) dm3Var.o;
                            float floatValue = ((Number) dm3Var.p).floatValue();
                            if (bitmap != null) {
                                ih1Var.d0(113416033);
                                g53 A = ux5.A(d53.a, c * floatValue, 0.0f, i);
                                boolean c2 = ih1Var.c(floatValue);
                                Object P = ih1Var.P();
                                if (c2 || P == g70Var) {
                                    P = new gl(floatValue, (byte) 8);
                                    ih1Var.m0(P);
                                }
                                g53 C = n63.C(A, (bg1) P);
                                i33 c3 = wz.c(g70.p, false);
                                f = f2;
                                int hashCode = Long.hashCode(ih1Var.T);
                                to3 l = ih1Var.l();
                                g53 U = w70.U(ih1Var, C);
                                sb0.d.getClass();
                                ih1Var.g0();
                                if (ih1Var.S) {
                                    ih1Var.k(gl2.g0);
                                } else {
                                    ih1Var.p0();
                                }
                                lo4.d(c53.t, ih1Var, c3);
                                lo4.d(c53.s, ih1Var, l);
                                lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
                                lo4.c(ih1Var);
                                lo4.d(c53.r, ih1Var, U);
                                ps1.c(bitmap, f3, j, ps1.X, ih1Var, 3072);
                                z = true;
                                ih1Var.q(true);
                                ih1Var.q(false);
                            } else {
                                z = z2;
                                f = f2;
                                ih1Var.d0(113819653);
                                ih1Var.q(false);
                            }
                            f2 = f;
                            z2 = z;
                            i = 2;
                        }
                    }
                }
            default:
                w83 w83Var = (w83) obj4;
                ih1 ih1Var2 = (ih1) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                ((z80) obj).getClass();
                if (!ih1Var2.U(intValue2 & 1, (intValue2 & 17) != 16)) {
                    ih1Var2.X();
                    break;
                } else {
                    cz2 cz2Var = (cz2) w83Var.getValue();
                    Object P2 = ih1Var2.P();
                    if (P2 == g70Var) {
                        P2 = new uw1(w83Var, (byte) 10);
                        ih1Var2.m0(P2);
                    }
                    sx2.e(cz2Var, this.p, (bg1) P2, ih1Var2, 384);
                    break;
                }
        }
        return t45Var;
    }

    public /* synthetic */ xr1(zb3 zb3Var, long j) {
        this.q = zb3Var;
        this.p = j;
    }
}
