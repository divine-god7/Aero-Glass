package defpackage;

import com.siddastic.launcher.LauncherApplication;
import com.siddastic.launcher.lock.LockKeeperService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ue2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ LauncherApplication u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ue2(LauncherApplication launcherApplication, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = launcherApplication;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((ue2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        LauncherApplication launcherApplication = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new ue2(launcherApplication, ne0Var, (byte) 0);
            default:
                return new ue2(launcherApplication, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        LauncherApplication launcherApplication = this.u;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                l91 l91Var = launcherApplication.A;
                if (l91Var == null) {
                    x92.g0("usage");
                    throw null;
                }
                ha1 z2 = w70.z(new fd(launcherApplication.a().b, (byte) 7));
                l91 l91Var2 = launcherApplication.A;
                if (l91Var2 == null) {
                    x92.g0("usage");
                    throw null;
                }
                re2 re2Var = new re2(l91Var2, (byte) 0);
                this.t = true;
                return z2.b(re2Var, this) == bi0Var ? bi0Var : t45Var;
            default:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    ha1 ha1Var = launcherApplication.a().b;
                    this.t = true;
                    obj = e44.A(ha1Var, this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z3) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                if (!((xf2) obj).i0) {
                    return t45Var;
                }
                int i = LockKeeperService.o;
                h47.a(launcherApplication);
                return t45Var;
        }
    }
}
