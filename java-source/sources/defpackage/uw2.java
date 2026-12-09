package defpackage;

import com.siddastic.launcher.lock.LockScreenActivity;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class uw2 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ LockScreenActivity u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uw2(LockScreenActivity lockScreenActivity, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = lockScreenActivity;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((uw2) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        LockScreenActivity lockScreenActivity = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new uw2(lockScreenActivity, ne0Var, (byte) 0);
            default:
                return new uw2(lockScreenActivity, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        LockScreenActivity lockScreenActivity = this.u;
        bi0 bi0Var = bi0.o;
        ne0 ne0Var = null;
        byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.t = true;
                    lq0 lq0Var = vw0.a;
                    obj = kp0.Z(bq0.q, new hg0(lockScreenActivity, ne0Var, b2), this);
                    if (obj == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                String str = (String) obj;
                if (str != null) {
                    lockScreenActivity.u0 = str;
                    Boolean bool = (Boolean) lockScreenActivity.t0.get(str);
                    lockScreenActivity.s0.setValue(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
                    break;
                }
                break;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    ku2 ku2Var = new ku2((byte) 11);
                    this.t = true;
                    rh0 rh0Var = this.p;
                    rh0Var.getClass();
                    if (n63.x(rh0Var).a(this, ku2Var) == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                }
                lockScreenActivity.v("first frame".concat(lockScreenActivity.q().d()));
                break;
        }
        return t45Var;
    }
}
