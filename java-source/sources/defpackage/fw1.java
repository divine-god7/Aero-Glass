package defpackage;

import com.siddastic.launcher.HomeActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fw1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ HomeActivity u;
    public final /* synthetic */ long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fw1(HomeActivity homeActivity, long j, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = homeActivity;
        this.v = j;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((fw1) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                return new fw1(this.u, this.v, ne0Var, (byte) 0);
            default:
                return new fw1(this.u, this.v, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        long j = this.v;
        HomeActivity homeActivity = this.u;
        bi0 bi0Var = bi0.o;
        boolean z = true;
        switch (b) {
            case u42.s /* 0 */:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    gk2 y = homeActivity.y();
                    this.t = true;
                    if (y.a(j, this) == bi0Var) {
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
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    ha1 ha1Var = homeActivity.y().f;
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
                long j2 = ((x24) obj).c;
                if (j2 != 0 && j - j2 < 7776000000L) {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
