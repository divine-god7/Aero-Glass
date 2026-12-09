package defpackage;

import com.siddastic.launcher.lock.LockScreenActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rs2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rs2(Object obj, boolean z, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.u = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((rs2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        boolean z = this.u;
        Object obj2 = this.v;
        switch (b) {
            case u42.s /* 0 */:
                return new rs2((ts2) obj2, z, ne0Var, (byte) 0);
            case 1:
                return new rs2((LockScreenActivity) obj2, z, ne0Var, (byte) 1);
            default:
                return new rs2((tu4) obj2, z, ne0Var, (byte) 2);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        b70 b70Var;
        byte b = this.s;
        boolean z = this.u;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        Object obj2 = this.v;
        rg rgVar = null;
        switch (b) {
            case u42.s /* 0 */:
                ts2 ts2Var = (ts2) obj2;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    re reVar = ts2Var.b;
                    Float f = new Float(ts2Var.a() ? 1.0f : 0.0f);
                    lm4 c0 = z ? or4.c0(1.0f, 1500.0f, null, 4) : ts2Var.a() ? ss2.a : ss2.b;
                    this.t = true;
                    if (re.a(reVar, f, c0, null, null, this, 12) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                return t45Var;
            case 1:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    gk2 gk2Var = ((LockScreenActivity) obj2).O;
                    if (gk2Var == null) {
                        x92.g0("settings");
                        throw null;
                    }
                    this.t = true;
                    if (gk2Var.f0(z, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z3) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                return t45Var;
            default:
                tu4 tu4Var = (tu4) obj2;
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    if (!aw4.c(tu4Var.l().b)) {
                        rgVar = ii6.a(tu4Var.l());
                        if (z) {
                            int e = aw4.e(tu4Var.l().b);
                            tu4Var.c.k(tu4.b(tu4Var.l().a, im4.a(e, e)));
                            tu4Var.r(nu1.o);
                        }
                    }
                    if (rgVar != null && (b70Var = tu4Var.g) != null) {
                        a70 a = dr6.a(rgVar);
                        this.t = true;
                        ((r5) b70Var).a.r().setPrimaryClip(a.a());
                        if (t45Var == bi0Var) {
                            return bi0Var;
                        }
                    }
                } else {
                    if (!z4) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                return t45Var;
        }
    }
}
