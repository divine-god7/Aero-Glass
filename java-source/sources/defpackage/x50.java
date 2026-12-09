package defpackage;

import android.content.Context;
import android.content.IntentFilter;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x50 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ Context v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x50(Context context, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = context;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        w83 w83Var = (w83) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((x50) r(ne0Var, w83Var)).t(t45Var);
                return bi0Var;
            case 1:
                return ((x50) r(ne0Var, w83Var)).t(t45Var);
            default:
                ((x50) r(ne0Var, w83Var)).t(t45Var);
                return bi0Var;
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                x50 x50Var = new x50(this.v, ne0Var, (byte) 0);
                x50Var.u = obj;
                return x50Var;
            case 1:
                x50 x50Var2 = new x50(this.v, ne0Var, (byte) 1);
                x50Var2.u = obj;
                return x50Var2;
            default:
                x50 x50Var3 = new x50(this.v, ne0Var, (byte) 2);
                x50Var3.u = obj;
                return x50Var3;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        byte b2 = 6;
        Context context = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                w83 w83Var = (w83) this.u;
                boolean z = this.t;
                try {
                    if (z) {
                        if (!z) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u42.R(obj);
                        throw new qd2();
                    }
                    u42.R(obj);
                    m mVar = new m(w83Var, new ez3(), (byte) 15);
                    this.u = w83Var;
                    this.t = true;
                    ps1.W(context, mVar, this);
                    return bi0Var;
                } catch (Throwable th) {
                    w83Var.setValue(null);
                    throw th;
                }
            case 1:
                w83 w83Var2 = (w83) this.u;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    wm wmVar = new wm(w83Var2, context, e44.g(-1, 6, null), (ne0) null);
                    this.u = null;
                    this.t = true;
                    if (n63.o(wmVar, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                return t45.a;
            default:
                w83 w83Var3 = (w83) this.u;
                boolean z3 = this.t;
                if (z3) {
                    if (!z3) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        u42.R(obj);
                        kp.o();
                    }
                    return null;
                }
                u42.R(obj);
                IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
                uw1 uw1Var = new uw1(w83Var3, b2);
                this.u = null;
                this.t = true;
                pz5.a(context, intentFilter, 4, uw1Var, this);
                return bi0Var;
        }
    }
}
