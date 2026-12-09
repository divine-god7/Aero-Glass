package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class yw1 implements bg1 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ ai0 p;
    public final /* synthetic */ y4 q;
    public final /* synthetic */ gk2 r;
    public final /* synthetic */ w83 s;
    public final /* synthetic */ w83 t;
    public final /* synthetic */ w83 u;
    public final /* synthetic */ w83 v;
    public final /* synthetic */ w83 w;
    public final /* synthetic */ w83 x;
    public final /* synthetic */ w83 y;
    public final /* synthetic */ Object z;

    public /* synthetic */ yw1(ai0 ai0Var, y4 y4Var, gk2 gk2Var, w83 w83Var, sy1 sy1Var, fz1 fz1Var, w83 w83Var2, w83 w83Var3, w83 w83Var4, w83 w83Var5, w83 w83Var6, w83 w83Var7) {
        this.p = ai0Var;
        this.q = y4Var;
        this.r = gk2Var;
        this.s = w83Var;
        this.z = sy1Var;
        this.A = fz1Var;
        this.t = w83Var2;
        this.u = w83Var3;
        this.v = w83Var4;
        this.w = w83Var5;
        this.x = w83Var6;
        this.y = w83Var7;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        Object obj2 = this.A;
        Object obj3 = this.z;
        ai0 ai0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                Context context = (Context) obj3;
                e75 e75Var = (e75) obj2;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                y4 y4Var = this.q;
                w83 w83Var = this.u;
                if (booleanValue && !Settings.canDrawOverlays(context) && k47.b(context)) {
                    Boolean bool = Boolean.TRUE;
                    this.s.setValue(bool);
                    this.t.setValue(bool);
                    w83Var.setValue(jz2.p);
                    y4Var.a(t57.x(ro3.s, 6));
                    Uri parse = Uri.parse("package:" + context.getPackageName());
                    parse.getClass();
                    pl6.c(context, new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", parse));
                } else {
                    y4Var.a(t57.A("lock_screen", qy1.E(booleanValue)));
                    kp0.M(ai0Var, null, new wj1(this.r, booleanValue, null, (byte) 8), 3);
                    if (booleanValue) {
                        qy1.B(e75Var, w83Var, this.v, this.w, y4Var, context, this.x, this.y);
                    }
                }
                return t45.a;
            default:
                jr2 jr2Var = (jr2) obj;
                jr2Var.getClass();
                y4 y4Var2 = this.q;
                gk2 gk2Var = this.r;
                w83 w83Var2 = this.s;
                w83 w83Var3 = this.t;
                w83 w83Var4 = this.u;
                w83 w83Var5 = this.v;
                return new oy1(jr2Var, kp0.M(ai0Var, null, new ey1(y4Var2, gk2Var, w83Var2, (sy1) obj3, (fz1) obj2, w83Var3, w83Var4, w83Var5, this.w, this.x, this.y, null), 3), w83Var5, w83Var4);
        }
    }

    public /* synthetic */ yw1(Context context, y4 y4Var, ai0 ai0Var, w83 w83Var, w83 w83Var2, w83 w83Var3, gk2 gk2Var, e75 e75Var, w83 w83Var4, w83 w83Var5, w83 w83Var6, w83 w83Var7) {
        this.z = context;
        this.q = y4Var;
        this.p = ai0Var;
        this.s = w83Var;
        this.t = w83Var2;
        this.u = w83Var3;
        this.r = gk2Var;
        this.A = e75Var;
        this.v = w83Var4;
        this.w = w83Var5;
        this.x = w83Var6;
        this.y = w83Var7;
    }
}
