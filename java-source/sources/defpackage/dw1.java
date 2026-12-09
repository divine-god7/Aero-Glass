package defpackage;

import android.os.SystemClock;
import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dw1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ HomeActivity u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dw1(HomeActivity homeActivity, ne0 ne0Var, byte b) {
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
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((dw1) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return ((dw1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        HomeActivity homeActivity = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new dw1(homeActivity, ne0Var, (byte) 0);
            case 1:
                return new dw1(homeActivity, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new dw1(homeActivity, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new dw1(homeActivity, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new dw1(homeActivity, ne0Var, (byte) 4);
            case 5:
                return new dw1(homeActivity, ne0Var, (byte) 5);
            default:
                return new dw1(homeActivity, ne0Var, (byte) 6);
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
                    gk2 y = homeActivity.y();
                    this.t = true;
                    if (y.n(this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                homeActivity.recreate();
                return t45Var;
            case 1:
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
                fv0 fv0Var = homeActivity.V;
                if (fv0Var == null) {
                    x92.g0("depthCutouts");
                    throw null;
                }
                this.t = true;
                Object c = ((u7) fv0Var.b.p).c(this);
                if (c != bi0Var) {
                    c = t45Var;
                }
                if (c != bi0Var) {
                    c = t45Var;
                }
                return c == bi0Var ? bi0Var : t45Var;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = this.t;
                if (z3) {
                    if (z3) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                fv0 fv0Var2 = homeActivity.V;
                if (fv0Var2 == null) {
                    x92.g0("depthCutouts");
                    throw null;
                }
                this.t = true;
                lq0 lq0Var = vw0.a;
                Object Z = kp0.Z(bq0.q, new j8(fv0Var2, ne0Var, (byte) 2), this);
                if (Z != bi0Var) {
                    Z = t45Var;
                }
                return Z == bi0Var ? bi0Var : t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    gk2 y2 = homeActivity.y();
                    this.t = true;
                    return y2.m0(this) == bi0Var ? bi0Var : t45Var;
                }
                if (z4) {
                    u42.R(obj);
                    return t45Var;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                boolean z5 = this.t;
                if (!z5) {
                    u42.R(obj);
                    jf2 jf2Var = homeActivity.d0;
                    if (jf2Var == null) {
                        x92.g0("launcherEntry");
                        throw null;
                    }
                    yx3 yx3Var = jf2Var.c;
                    m9 m9Var = new m9(homeActivity, (byte) 3);
                    this.t = true;
                    if (yx3Var.o.b(m9Var, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z5) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                kp.o();
                return null;
            case 5:
                boolean z6 = this.t;
                if (z6) {
                    if (z6) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                gk2 y3 = homeActivity.y();
                this.t = true;
                Object k = y3.k(this);
                return k == bi0Var ? bi0Var : k;
            default:
                boolean z7 = this.t;
                if (z7) {
                    if (z7) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                int i = HomeActivity.J0;
                ks3 z8 = homeActivity.z();
                long elapsedRealtime = SystemClock.elapsedRealtime();
                this.t = true;
                return z8.b(elapsedRealtime, this) == bi0Var ? bi0Var : t45Var;
        }
    }
}
