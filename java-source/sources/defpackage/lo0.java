package defpackage;

import android.os.Build;
import android.os.Trace;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lo0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lo0(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((lo0) r((ne0) obj2, (gn4) obj)).t(t45Var);
            case 1:
                ((lo0) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return t45Var;
            default:
                return ((lo0) r((ne0) obj2, (iy3) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                lo0 lo0Var = new lo0(2, ne0Var, (byte) 0);
                lo0Var.t = obj;
                return lo0Var;
            case 1:
                lo0 lo0Var2 = new lo0(2, ne0Var, (byte) 1);
                lo0Var2.t = obj;
                return lo0Var2;
            default:
                lo0 lo0Var3 = new lo0(2, ne0Var, (byte) 2);
                lo0Var3.t = obj;
                return lo0Var3;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                u42.R(obj);
                return Boolean.valueOf(!(((gn4) this.t) instanceof h81));
            case 1:
                u42.R(obj);
                try {
                    tn1 tn1Var = tn1.a;
                    if (Build.VERSION.SDK_INT >= 33) {
                        Trace.beginSection("GlassShaders.warmUp");
                        try {
                            tn1Var.c();
                            tn1Var.b();
                            tn1.a();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    }
                } catch (Throwable unused) {
                }
                return t45.a;
            default:
                u42.R(obj);
                return Boolean.valueOf(((iy3) this.t) == iy3.o);
        }
    }
}
