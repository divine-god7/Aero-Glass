package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fp2 implements w54, t54 {
    public final x54 o;
    public final u54 p;
    public final r83 q;

    public fp2(w54 w54Var, Map map, u54 u54Var) {
        e6 e6Var = new e6(w54Var, (byte) 16);
        t11 t11Var = y54.a;
        this.o = new x54(map, e6Var);
        this.p = u54Var;
        r83 r83Var = v64.a;
        this.q = new r83();
    }

    @Override // defpackage.w54
    public final v54 a(String str, zf1 zf1Var) {
        return this.o.a(str, zf1Var);
    }

    @Override // defpackage.t54
    public final void b(Object obj, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(-858296452);
        if ((i & 6) == 0) {
            i2 = (ih1Var.h(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= ih1Var.h(ab0Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= ih1Var.h(this) ? 256 : 128;
        }
        if (ih1Var.U(i2 & 1, (i2 & 147) != 146)) {
            this.p.b(obj, ab0Var, ih1Var, i2 & 126);
            boolean h = ih1Var.h(this) | ih1Var.h(obj);
            Object P = ih1Var.P();
            if (h || P == yb0.a) {
                P = new v4(this, obj, (byte) 5);
                ih1Var.m0(P);
            }
            kp0.i(obj, (bg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4((byte) 3, i, (Object) this, obj, (Object) ab0Var);
        }
    }

    @Override // defpackage.w54
    public final boolean d(Object obj) {
        return this.o.d(obj);
    }

    @Override // defpackage.w54
    public final Map e() {
        r83 r83Var = this.q;
        Object[] objArr = r83Var.b;
        long[] jArr = r83Var.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            u54 u54Var = this.p;
                            if (u54Var.p.k(obj) == null) {
                                u54Var.o.remove(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        return this.o.e();
    }

    @Override // defpackage.w54
    public final Object f(String str) {
        return this.o.f(str);
    }
}
