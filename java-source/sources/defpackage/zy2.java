package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zy2 extends rq4 implements qg1 {
    public final /* synthetic */ byte s = 0;
    public boolean t;
    public /* synthetic */ Object u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy2(ai0 ai0Var, re reVar, ne0 ne0Var) {
        super(3, ne0Var);
        this.v = ai0Var;
        this.w = reVar;
    }

    @Override // defpackage.qg1
    public final Object e(Object obj, Object obj2, Object obj3) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj4 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                long j = ((qc3) obj2).a;
                zy2 zy2Var = new zy2((ai0) this.v, (re) obj4, (ne0) obj3);
                zy2Var.u = (bv3) obj;
                return zy2Var.t(t45Var);
            default:
                zy2 zy2Var2 = new zy2((og4) obj4, (ne0) obj3);
                zy2Var2.u = (ia1) obj;
                zy2Var2.v = (Throwable) obj2;
                return zy2Var2.t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.w;
        bi0 bi0Var = bi0.o;
        byte b2 = 1;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                ai0 ai0Var = (ai0) this.v;
                re reVar = (re) obj2;
                bv3 bv3Var = (bv3) this.u;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    kp0.M(ai0Var, null, new ty2(reVar, ne0Var, b2), 3);
                    this.u = null;
                    this.t = true;
                    if (bv3Var.g(this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                kp0.M(ai0Var, null, new ty2(reVar, ne0Var, (byte) 2), 3);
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
                ia1 ia1Var = (ia1) this.u;
                Throwable th = (Throwable) this.v;
                pc4 a = ((og4) obj2).b.a(null);
                kc4 kc4Var = new kc4(a, null, null);
                Log.d("FirebaseSessions", "Init session datastore failed with exception message: " + th.getMessage() + ". Emit fallback session " + a.a);
                this.u = null;
                this.t = true;
                return ia1Var.m(kc4Var, this) == bi0Var ? bi0Var : t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy2(og4 og4Var, ne0 ne0Var) {
        super(3, ne0Var);
        this.w = og4Var;
    }
}
