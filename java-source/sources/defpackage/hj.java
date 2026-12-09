package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.CancellationSignal;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hj implements ia1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ hj(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }

    @Override // defpackage.ia1
    public final Object m(Object obj, ne0 ne0Var) {
        Activity activity;
        Window window;
        byte b = this.o;
        boolean z = false;
        t45 t45Var = t45.a;
        Object obj2 = this.s;
        Object obj3 = this.p;
        Object obj4 = this.q;
        Object obj5 = this.r;
        switch (b) {
            case u42.s /* 0 */:
                dm3 dm3Var = (dm3) obj;
                w83 w83Var = (w83) obj2;
                i52 i52Var = (i52) obj4;
                az3 az3Var = (az3) obj3;
                float floatValue = ((Number) dm3Var.o).floatValue();
                if (!((Boolean) dm3Var.p).booleanValue() && (floatValue <= 0.0f || floatValue >= 1.0f)) {
                    if (az3Var.o) {
                        i52Var.a(floatValue >= 1.0f);
                    }
                    az3Var.o = false;
                    r0 = floatValue >= 1.0f;
                    float f = mj.a;
                    w83Var.setValue(Boolean.valueOf(r0));
                    break;
                } else {
                    if (!az3Var.o) {
                        qc1.b((qc1) obj5);
                        View view = i52Var.a;
                        if (i52Var.b == null && i52Var.c == null) {
                            Context context = view.getContext();
                            context.getClass();
                            while (true) {
                                if (context instanceof Activity) {
                                    activity = (Activity) context;
                                } else if (context instanceof ContextWrapper) {
                                    context = ((ContextWrapper) context).getBaseContext();
                                    context.getClass();
                                } else {
                                    activity = null;
                                }
                            }
                            if (activity != null && (window = activity.getWindow()) != null) {
                                CancellationSignal cancellationSignal = new CancellationSignal();
                                i52Var.c = cancellationSignal;
                                m04 m04Var = new m04(view);
                                int i = Build.VERSION.SDK_INT;
                                (i >= 35 ? new kf5(window, m04Var) : i >= 30 ? new jf5(window, m04Var) : new gf5(window, m04Var)).a(cancellationSignal, new k44(i52Var));
                            }
                        }
                        az3Var.o = true;
                    }
                    i52Var.b(floatValue);
                    float f2 = mj.a;
                    w83Var.setValue(Boolean.FALSE);
                    break;
                }
                break;
            case 1:
                tu4 tu4Var = (tu4) obj5;
                vp2 vp2Var = (vp2) obj3;
                if (!((Boolean) obj).booleanValue() || !vp2Var.b()) {
                    vs6.e(vp2Var);
                    break;
                } else {
                    vs6.g((fv4) obj4, vp2Var, tu4Var.l(), (j52) obj2, tu4Var.b);
                    break;
                }
            default:
                f92 f92Var = (f92) obj;
                cz3 cz3Var = (cz3) obj5;
                cz3 cz3Var2 = (cz3) obj4;
                cz3 cz3Var3 = (cz3) obj3;
                if (f92Var instanceof dv3) {
                    cz3Var3.o++;
                } else if (f92Var instanceof ev3) {
                    cz3Var3.o--;
                } else if (f92Var instanceof cv3) {
                    cz3Var3.o--;
                } else if (f92Var instanceof s22) {
                    cz3Var2.o++;
                } else if (f92Var instanceof t22) {
                    cz3Var2.o--;
                } else if (f92Var instanceof fc1) {
                    cz3Var.o++;
                } else if (f92Var instanceof gc1) {
                    cz3Var.o--;
                }
                boolean z2 = cz3Var3.o > 0;
                boolean z3 = cz3Var2.o > 0;
                boolean z4 = cz3Var.o > 0;
                np0 np0Var = (np0) obj2;
                if (np0Var.D != z2) {
                    np0Var.D = z2;
                    z = true;
                }
                if (np0Var.E != z3) {
                    np0Var.E = z3;
                    z = true;
                }
                if (np0Var.F != z4) {
                    np0Var.F = z4;
                } else {
                    r0 = z;
                }
                if (r0) {
                    o35.P(np0Var);
                    break;
                }
                break;
        }
        return t45Var;
    }
}
