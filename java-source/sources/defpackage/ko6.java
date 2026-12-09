package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import java.util.Collection;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ko6 {
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(Collection collection, no noVar) {
        if (collection.isEmpty()) {
            return s31.o;
        }
        br0[] br0VarArr = (br0[]) collection.toArray(new br0[0]);
        yv yvVar = new yv(br0VarArr);
        x30 x30Var = new x30(1, n63.E(noVar));
        x30Var.u();
        int length = br0VarArr.length;
        wv[] wvVarArr = new wv[length];
        for (int i = 0; i < length; i++) {
            n45 n45Var = br0VarArr[i];
            n45Var.start();
            wv wvVar = new wv(yvVar, x30Var);
            wvVar.t = or4.F(n45Var, wvVar);
            wvVarArr[i] = wvVar;
        }
        xv xvVar = new xv(wvVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            wv wvVar2 = wvVarArr[i2];
            wvVar2.getClass();
            cq.a.putObjectVolatile(wvVar2, wv.v, xvVar);
        }
        if (cq.a.getObjectVolatile(x30Var, x30.w) instanceof pb3) {
            x30Var.x(xvVar);
        } else {
            xvVar.a();
        }
        return x30Var.t();
    }

    public static final zd5 b(ih1 ih1Var) {
        Activity activity;
        View view = (View) ih1Var.j(e7.f);
        boolean f = ih1Var.f(view);
        Object P = ih1Var.P();
        Object obj = yb0.a;
        if (f || P == obj) {
            Context context = view.getContext();
            context.getClass();
            while (true) {
                if (!(context instanceof Activity)) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                    context.getClass();
                } else {
                    activity = (Activity) context;
                    break;
                }
            }
            P = new zd5(activity != null ? activity.getWindow() : null);
            ih1Var.m0(P);
        }
        zd5 zd5Var = (zd5) P;
        boolean h = ih1Var.h(view) | ih1Var.f(zd5Var);
        Object P2 = ih1Var.P();
        if (h || P2 == obj) {
            P2 = new le4(view, zd5Var, (byte) 13);
            ih1Var.m0(P2);
        }
        kp0.i(zd5Var, (bg1) P2, ih1Var);
        return zd5Var;
    }
}
