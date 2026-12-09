package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class gk1 implements pg1 {
    public final /* synthetic */ byte o = 0;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Serializable r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ gk1(al1 al1Var, mo1 mo1Var, boolean z, bg1 bg1Var, wl1 wl1Var, bg1 bg1Var2, si1 si1Var, g53 g53Var, int i) {
        this.q = al1Var;
        this.r = mo1Var;
        this.p = z;
        this.s = bg1Var;
        this.u = wl1Var;
        this.t = bg1Var2;
        this.v = si1Var;
        this.w = g53Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        Object obj6 = this.t;
        Object obj7 = this.s;
        Serializable serializable = this.r;
        Object obj8 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((Integer) obj2).getClass();
                zk1.b((al1) obj8, (mo1) serializable, this.p, (bg1) obj7, (wl1) obj5, (bg1) obj6, (si1) obj4, (g53) obj3, (ih1) obj, e44.Z(1));
                break;
            default:
                ct3 ct3Var = (ct3) obj8;
                bz3 bz3Var = (bz3) serializable;
                re reVar = (re) obj7;
                az3 az3Var = (az3) obj6;
                vu1 vu1Var = (vu1) obj5;
                ai0 ai0Var = (ai0) obj4;
                float floatValue = ((Float) obj2).floatValue();
                ((xs3) obj).getClass();
                if (!i47.d((w83) obj3)) {
                    float f = (int) (((xq4) ct3Var).M >> 32);
                    float f2 = bz3Var.o;
                    float x = b33.x(((Number) reVar.d()).floatValue() + floatValue, (f2 > 0.0f || !this.p) ? 0.0f : -f, f2 >= 0.0f ? f : 0.0f);
                    boolean z = Math.abs(x) > f * 0.5f;
                    if (z != az3Var.o) {
                        az3Var.o = z;
                        if (z) {
                            vu1Var.a(23);
                        }
                    }
                    kp0.M(ai0Var, null, new nb0(reVar, x, null, (byte) 2), 1);
                    break;
                }
                break;
        }
        return t45Var;
    }

    public /* synthetic */ gk1(ct3 ct3Var, bz3 bz3Var, boolean z, re reVar, az3 az3Var, vu1 vu1Var, ai0 ai0Var, w83 w83Var) {
        this.q = ct3Var;
        this.r = bz3Var;
        this.p = z;
        this.s = reVar;
        this.t = az3Var;
        this.u = vu1Var;
        this.v = ai0Var;
        this.w = w83Var;
    }
}
