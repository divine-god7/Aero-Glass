package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u54 implements t54 {
    public static final f44 s = new f44(new eb0(17), new tf2((byte) 21), 15);
    public final Map o;
    public final q83 p;
    public w54 q;
    public final e6 r;

    public u54(Map map) {
        this.o = map;
        long[] jArr = u64.a;
        this.p = new q83();
        this.r = new e6(this, (byte) 22);
    }

    @Override // defpackage.t54
    public final void b(Object obj, ab0 ab0Var, ih1 ih1Var, int i) {
        int i2;
        ih1Var.e0(533563200);
        byte b = 4;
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
            ih1Var.f0(obj);
            Object P = ih1Var.P();
            g70 g70Var = yb0.a;
            if (P == g70Var) {
                e6 e6Var = this.r;
                if (!((Boolean) e6Var.k(obj)).booleanValue()) {
                    kp.h("Type of the key ", obj, " is not supported. On Android you can only use types which can be stored inside the Bundle.");
                    return;
                }
                Map map = (Map) this.o.get(obj);
                t11 t11Var = y54.a;
                z54 z54Var = new z54(new x54(map, e6Var));
                ih1Var.m0(z54Var);
                P = z54Var;
            }
            z54 z54Var2 = (z54) P;
            b33.b(new yw3[]{y54.a.a(z54Var2), au2.a.a(z54Var2)}, ab0Var, ih1Var, (i2 & 112) | 8);
            boolean h = ih1Var.h(this) | ih1Var.h(obj) | ih1Var.h(z54Var2);
            Object P2 = ih1Var.P();
            if (h || P2 == g70Var) {
                P2 = new o4(this, obj, z54Var2, b);
                ih1Var.m0(P2);
            }
            kp0.i(t45.a, (bg1) P2, ih1Var);
            if (ih1Var.y && ih1Var.G.i == ih1Var.z) {
                ih1Var.z = -1;
                ih1Var.y = false;
            }
            ih1Var.q(false);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4((byte) 6, i, (Object) this, obj, (Object) ab0Var);
        }
    }
}
