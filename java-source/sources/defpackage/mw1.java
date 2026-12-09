package defpackage;

import android.os.SystemClock;
import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class mw1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ HomeActivity u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mw1(HomeActivity homeActivity, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = homeActivity;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((mw1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        HomeActivity homeActivity = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new mw1(homeActivity, ne0Var, (byte) 0);
            default:
                return new mw1(homeActivity, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        HomeActivity homeActivity = this.u;
        bi0 bi0Var = bi0.o;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    lq0 lq0Var = vw0.a;
                    j8 j8Var = new j8(homeActivity, ne0Var, (byte) 3);
                    this.t = true;
                    obj = kp0.Z(lq0Var, j8Var, this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                dm3 dm3Var = (dm3) obj;
                Boolean bool = (Boolean) dm3Var.o;
                bool.booleanValue();
                Boolean bool2 = (Boolean) dm3Var.p;
                bool2.booleanValue();
                int i = HomeActivity.J0;
                homeActivity.v0.setValue(bool);
                homeActivity.w0.setValue(bool2);
                return t45Var;
            default:
                boolean z2 = this.t;
                if (z2) {
                    if (z2) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                int i2 = HomeActivity.J0;
                ks3 z3 = homeActivity.z();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.t = true;
                return z3.b(elapsedRealtime, this) == bi0Var ? bi0Var : t45Var;
        }
    }
}
