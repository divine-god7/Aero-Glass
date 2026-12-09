package defpackage;

import android.content.Context;
import android.content.IntentFilter;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ms1 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ Context u;
    public final /* synthetic */ i10 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ms1(Context context, i10 i10Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = context;
        this.v = i10Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        bi0 bi0Var = bi0.o;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((ms1) r(ne0Var, ai0Var)).t(t45Var);
                break;
            default:
                ((ms1) r(ne0Var, ai0Var)).t(t45Var);
                break;
        }
        return bi0Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        i10 i10Var = this.v;
        Context context = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new ms1(context, i10Var, ne0Var, (byte) 0);
            default:
                return new ms1(context, i10Var, ne0Var, (byte) 1);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        final i10 i10Var = this.v;
        Context context = this.u;
        bi0 bi0Var = bi0.o;
        final byte b2 = 1;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    IntentFilter intentFilter = new IntentFilter("android.app.action.NEXT_ALARM_CLOCK_CHANGED");
                    final byte b3 = 0;
                    bg1 bg1Var = new bg1() { // from class: ls1
                        @Override // defpackage.bg1
                        public final Object k(Object obj2) {
                            byte b4 = b3;
                            t45 t45Var = t45.a;
                            i10 i10Var2 = i10Var;
                            switch (b4) {
                                case u42.s /* 0 */:
                                    i10Var2.c(t45Var);
                                    break;
                                default:
                                    i10Var2.c(t45Var);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    this.t = true;
                    pz5.a(context, intentFilter, 4, bg1Var, this);
                    break;
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        u42.R(obj);
                        kp.o();
                    }
                    break;
                }
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    IntentFilter intentFilter2 = new IntentFilter("android.intent.action.ACTION_POWER_CONNECTED");
                    bg1 bg1Var2 = new bg1() { // from class: ls1
                        @Override // defpackage.bg1
                        public final Object k(Object obj2) {
                            byte b4 = b2;
                            t45 t45Var = t45.a;
                            i10 i10Var2 = i10Var;
                            switch (b4) {
                                case u42.s /* 0 */:
                                    i10Var2.c(t45Var);
                                    break;
                                default:
                                    i10Var2.c(t45Var);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    this.t = true;
                    pz5.a(context, intentFilter2, 4, bg1Var2, this);
                    break;
                } else {
                    if (!z2) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        u42.R(obj);
                        kp.o();
                    }
                    break;
                }
        }
        return bi0Var;
    }
}
