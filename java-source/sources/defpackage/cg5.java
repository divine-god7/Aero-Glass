package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class cg5 {
    public static final q83 a;

    static {
        long[] jArr = u64.a;
        a = new q83();
    }

    public static final fc0 a(View view) {
        Object tag = view.getTag(2131296324);
        if (tag instanceof fc0) {
            return (fc0) tag;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final ly3 b(View view) {
        rh0 rh0Var;
        md mdVar;
        if (!view.isAttachedToWindow()) {
            h72.b("Cannot locate windowRecomposer; View " + view + " is not attached to a window");
        }
        Object b = ho4.b(view);
        while (b instanceof View) {
            View view2 = (View) b;
            if (view2.getId() == 16908290) {
                break;
            }
            b = view2.getParent();
            view = view2;
        }
        fc0 a2 = a(view);
        ne0 ne0Var = null;
        if (a2 != null) {
            if (a2 instanceof ly3) {
                return (ly3) a2;
            }
            kp.w("root viewTreeParentCompositionContext is not a Recomposer");
            return null;
        }
        ((wf5) xf5.a.get()).getClass();
        p31 p31Var = p31.o;
        gr4 gr4Var = jd.A;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            rh0Var = (rh0) jd.A.getValue();
        } else {
            rh0Var = (rh0) jd.B.get();
            if (rh0Var == null) {
                kp.w("no AndroidUiDispatcher for this thread");
                return null;
            }
        }
        rh0 l = rh0Var.l(p31Var);
        md mdVar2 = (md) l.q(o63.v);
        if (mdVar2 != null) {
            md mdVar3 = new md(mdVar2);
            zd2 zd2Var = (zd2) mdVar3.q;
            synchronized (zd2Var.b) {
                zd2Var.a = false;
                mdVar = mdVar3;
            }
        } else {
            mdVar = 0;
        }
        ez3 ez3Var = new ez3();
        rh0 rh0Var2 = (v53) l.q(za6.r);
        if (rh0Var2 == null) {
            rh0Var2 = new w53(view.getContext().getApplicationContext());
            ez3Var.o = rh0Var2;
        }
        if (mdVar != 0) {
            p31Var = mdVar;
        }
        rh0 l2 = l.l(p31Var).l(rh0Var2);
        ly3 ly3Var = new ly3(l2);
        synchronized (ly3Var.c) {
            ly3Var.t = true;
        }
        me0 c = n63.c(l2);
        br2 b2 = lo4.b(view);
        er2 h = b2 != null ? b2.h() : null;
        if (h == null) {
            h72.c("ViewTreeLifecycleOwner not found from " + view);
            kp.o();
            return null;
        }
        view.addOnAttachStateChangeListener(new yf5(view, ly3Var));
        h.a(new ag5(c, mdVar, ly3Var, ez3Var));
        view.setTag(2131296324, ly3Var);
        us1 us1Var = us1.o;
        Handler handler = view.getHandler();
        int i = qu1.a;
        view.addOnAttachStateChangeListener(new u8(kp0.M(us1Var, new pu1(handler, "windowRecomposer cleanup", false).t, new h9(ly3Var, view, ne0Var, (byte) 18), 2), (byte) 2));
        return ly3Var;
    }
}
