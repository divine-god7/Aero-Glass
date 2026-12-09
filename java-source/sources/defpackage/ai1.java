package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ai1 {
    public static final lm4 f = or4.c0(1.0f, 260.0f, null, 4);
    public final ym4 a;
    public final zk b;
    public final hl c;
    public final by1 d;
    public final ve4 e;

    public ai1(ym4 ym4Var, zk zkVar, hl hlVar, by1 by1Var, ve4 ve4Var) {
        ym4Var.getClass();
        ve4Var.getClass();
        this.a = ym4Var;
        this.b = zkVar;
        this.c = hlVar;
        this.d = by1Var;
        this.e = ve4Var;
    }

    public final void a(float f2, ai0 ai0Var) {
        ai0Var.getClass();
        ym4 ym4Var = this.a;
        float h = ym4Var.j.h();
        Float valueOf = Float.valueOf(h);
        if (h < 0.0f) {
            valueOf = null;
        }
        float floatValue = valueOf != null ? valueOf.floatValue() : ((Number) ym4Var.i.d()).floatValue();
        boolean z = false;
        if (f2 != 0.0f ? floatValue > 0.7f : floatValue > 0.3f) {
            z = true;
        }
        b(floatValue, ai0Var, z);
    }

    public final void b(float f2, ai0 ai0Var, boolean z) {
        ai0Var.getClass();
        kp0.M(ai0Var, null, new zh1(this, f2, z, null, (byte) 0), 3);
        by1 by1Var = this.d;
        ve4 ve4Var = this.e;
        hl hlVar = this.c;
        zk zkVar = this.b;
        if (z && ((Number) zkVar.a()).intValue() == 0) {
            hlVar.k(1);
            ve4Var.a();
            ((bg1) by1Var.a()).k(ue4.p);
        } else {
            if (z || ((Number) zkVar.a()).intValue() != 1) {
                return;
            }
            hlVar.k(2);
            ve4Var.a();
            ((bg1) by1Var.a()).k(ue4.q);
        }
    }
}
