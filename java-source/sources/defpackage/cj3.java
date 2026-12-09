package defpackage;

import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cj3 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 2;
    public boolean t;
    public final /* synthetic */ OverlayService u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj3(OverlayService overlayService, boolean z, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = overlayService;
        this.t = z;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        ai0 ai0Var = (ai0) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
            case u42.s /* 0 */:
                ((cj3) r(ne0Var, ai0Var)).t(t45Var);
                return t45Var;
            case 1:
                ((cj3) r(ne0Var, ai0Var)).t(t45Var);
                return t45Var;
            default:
                return ((cj3) r(ne0Var, ai0Var)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        OverlayService overlayService = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new cj3(overlayService, this.t, ne0Var);
            case 1:
                return new cj3(this.t, overlayService, ne0Var);
            default:
                return new cj3(overlayService, ne0Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        OverlayService overlayService = this.u;
        switch (b) {
            case u42.s /* 0 */:
                u42.R(obj);
                hj3 hj3Var = overlayService.N;
                if (hj3Var != null) {
                    hj3Var.g(this.t);
                }
                return t45Var;
            case 1:
                u42.R(obj);
                if (!this.t) {
                    aj3 aj3Var = OverlayService.R;
                    overlayService.g().c(w85.r);
                }
                return t45Var;
            default:
                boolean z = this.t;
                if (z) {
                    if (z) {
                        u42.R(obj);
                        return t45Var;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                gk2 gk2Var = overlayService.r;
                if (gk2Var == null) {
                    x92.g0("settings");
                    throw null;
                }
                ha1 ha1Var = gk2Var.b;
                m9 m9Var = new m9(overlayService, (byte) 7);
                this.t = true;
                Object b2 = ha1Var.b(m9Var, this);
                bi0 bi0Var = bi0.o;
                return b2 == bi0Var ? bi0Var : t45Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj3(OverlayService overlayService, ne0 ne0Var) {
        super(2, ne0Var);
        this.u = overlayService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cj3(boolean z, OverlayService overlayService, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = z;
        this.u = overlayService;
    }
}
