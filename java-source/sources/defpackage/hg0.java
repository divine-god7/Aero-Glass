package defpackage;

import android.content.Context;
import android.os.BatteryManager;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hg0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public final /* synthetic */ Context t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hg0(Context context, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = context;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((hg0) r(ne0Var, ai0Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Context context = this.t;
        switch (b) {
            case u42.s /* 0 */:
                return new hg0(context, ne0Var, (byte) 0);
            case 1:
                return new hg0(context, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new hg0(context, ne0Var, (byte) 2);
            default:
                return new hg0(context, ne0Var, (byte) 3);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Integer num;
        int intValue;
        byte b = this.s;
        Context context = this.t;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                return jg0.a.k(context);
            case 1:
                u42.R(obj);
                return av6.t.o(context);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                return ps1.e.k(context);
            default:
                u42.R(obj);
                BatteryManager batteryManager = (BatteryManager) context.getSystemService(BatteryManager.class);
                if (batteryManager == null || (intValue = (num = new Integer(batteryManager.getIntProperty(4))).intValue()) < 0 || intValue >= 101) {
                    return null;
                }
                return num;
        }
    }
}
