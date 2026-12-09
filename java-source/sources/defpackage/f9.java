package defpackage;

import android.content.Context;
import android.content.pm.LauncherApps;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class f9 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ f9(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    @Override // defpackage.zf1
    public final Object a() {
        vy3 vy3Var;
        vy3 v;
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj = this.r;
        Object obj2 = this.q;
        Object obj3 = this.p;
        switch (b) {
            case u42.s /* 0 */:
                y8 y8Var = (y8) obj3;
                ((LauncherApps) y8Var.b).unregisterCallback((zj3) obj2);
                ((Context) y8Var.a).unregisterReceiver((g9) obj);
                break;
            case 1:
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                cb3 cb3Var = (cb3) obj2;
                az3 az3Var = (az3) obj;
                t24 t24Var = cb3.k0;
                ((bg1) obj3).k(t24Var);
                boolean j = x92.j(cb3Var.X, t24Var.C);
                boolean z = cb3Var.a0 != t24Var.D;
                n63 a = t24Var.C.a(t24Var.F, t24Var.I, t24Var.H);
                t24Var.L = a;
                boolean j2 = x92.j(cb3Var.Z, a != null ? a.v() : null);
                az3Var.o = !j2;
                if (!j || z || !j2) {
                    cb3Var.X = t24Var.C;
                    cb3Var.a0 = t24Var.D;
                    n63 n63Var = t24Var.L;
                    vy3 vy3Var2 = vy3.e;
                    if (n63Var == null || (vy3Var = n63Var.v()) == null) {
                        vy3Var = vy3Var2;
                    }
                    cb3Var.Z = vy3Var;
                    n63 n63Var2 = t24Var.L;
                    if (n63Var2 != null && (v = n63Var2.v()) != null) {
                        x82 c0 = w70.c0(v);
                        vy3Var2 = new vy3(c0.a, c0.b, c0.c, c0.d);
                    }
                    cb3Var.Y = vy3Var2;
                    if (cb3Var.b0 && (z || (cb3Var.a0 && !j))) {
                        cb3Var.I.G();
                    }
                }
                cb3Var.b0 = true;
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                a0 a0Var = (a0) obj3;
                a0Var.removeOnAttachStateChangeListener((u8) obj2);
                or4.x(a0Var).a.remove((k64) obj);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((pg1) ((w83) obj).getValue()).f((p12) obj3, (fy4) obj2);
                break;
            case 5:
                ((pg1) obj3).f((p12) obj2, (vy3) ((w83) obj).getValue());
                break;
            default:
                ((dy4) obj3).b.f((p12) obj2, (vy3) ((w83) obj).getValue());
                break;
        }
        return t45Var;
    }
}
