package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class kg4 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ og4 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kg4(og4 og4Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = og4Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((kg4) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        og4 og4Var = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new kg4(og4Var, ne0Var, (byte) 0);
            default:
                return new kg4(og4Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        Object obj2 = t45.a;
        byte b2 = 0;
        Object obj3 = bi0.o;
        og4 og4Var = this.u;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return obj2;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                va1 va1Var = new va1(og4Var.e.b(), new zy2(og4Var, null), (byte) 0);
                m9 m9Var = new m9(og4Var, (byte) 8);
                this.t = true;
                return va1Var.b(m9Var, this) == obj3 ? obj3 : obj2;
            default:
                boolean z2 = this.t;
                try {
                    if (!z2) {
                        u42.R(obj);
                        eo0 eo0Var = og4Var.e;
                        mg4 mg4Var = new mg4(og4Var, ne0Var, b2);
                        this.t = true;
                        if (eo0Var.a(mg4Var, this) == obj3) {
                            obj2 = obj3;
                        }
                    } else {
                        if (!z2) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u42.R(obj);
                    }
                    return obj2;
                } catch (Exception e) {
                    Log.d("FirebaseSessions", "App backgrounded, failed to update data. Message: " + e.getMessage());
                    kc4 kc4Var = og4Var.h;
                    if (kc4Var == null) {
                        x92.g0("localSessionData");
                        throw null;
                    }
                    og4Var.d.getClass();
                    og4Var.h = kc4.a(kc4Var, null, ny4.a(), null, 5);
                    return obj2;
                }
        }
    }
}
