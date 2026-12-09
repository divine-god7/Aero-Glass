package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qc extends rq4 implements bg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public Object u;
    public final /* synthetic */ Object v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qc(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(1, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.v;
        ne0 ne0Var = (ne0) obj;
        switch (b) {
            case u42.s /* 0 */:
                return new qc((rc) this.u, (ht4) obj2, ne0Var, (byte) 0).t(t45Var);
            case 1:
                return new qc((nx) this.u, (mx) obj2, ne0Var, (byte) 1).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new qc((s10) obj2, ne0Var).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new qc((fv0) this.u, (Bitmap) obj2, ne0Var, (byte) 3).t(t45Var);
            default:
                return new qc((la5) this.u, (kb5) obj2, ne0Var, (byte) 4).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        Handler handler;
        mc mcVar;
        s10 s10Var;
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                rc rcVar = (rc) this.u;
                xj4 xj4Var = rcVar.e;
                View view = rcVar.a;
                boolean z = this.t;
                byte b2 = 0;
                try {
                    if (!z) {
                        u42.R(obj);
                        nc ncVar = new nc();
                        ht4 ht4Var = (ht4) obj2;
                        mc mcVar2 = new mc(ncVar, new kc(rcVar, ht4Var, (byte) 0), new kc(rcVar, ht4Var, (byte) 1), view);
                        bg1 bg1Var = rcVar.b;
                        if (bg1Var != null && (mcVar = (mc) bg1Var.k(mcVar2)) != null) {
                            mcVar2 = mcVar;
                        }
                        Looper myLooper = Looper.myLooper();
                        Handler handler2 = view.getHandler();
                        if (myLooper != (handler2 != null ? handler2.getLooper() : null)) {
                            oc ocVar = rcVar.i;
                            if (ocVar == null) {
                                ocVar = new oc(rcVar, mcVar2, ncVar, b2);
                                rcVar.i = ocVar;
                            }
                            view.post(ocVar);
                        } else {
                            ActionMode startActionMode = view.startActionMode(new ga1(mcVar2), 1);
                            if (startActionMode == null) {
                                return t45Var;
                            }
                            rcVar.h = startActionMode;
                        }
                        this.t = true;
                        Object m = ncVar.a.m(this);
                        if (m != bi0Var) {
                            m = t45Var;
                        }
                        if (m == bi0Var) {
                            return bi0Var;
                        }
                    } else {
                        if (!z) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u42.R(obj);
                    }
                    if (Looper.myLooper() != (handler != null ? handler.getLooper() : null)) {
                        Runnable runnable = rcVar.j;
                        if (runnable == null) {
                            runnable = new pc(rcVar, b2);
                            rcVar.j = runnable;
                        }
                        view.post(runnable);
                    } else {
                        ActionMode actionMode = rcVar.h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    oc ocVar2 = rcVar.i;
                    if (ocVar2 != null) {
                        view.removeCallbacks(ocVar2);
                    }
                    rcVar.h = null;
                    return t45Var;
                } finally {
                    xj4Var.a();
                    Looper myLooper2 = Looper.myLooper();
                    handler = view.getHandler();
                    if (myLooper2 != (handler != null ? handler.getLooper() : null)) {
                        Runnable runnable2 = rcVar.j;
                        if (runnable2 == null) {
                            runnable2 = new pc(rcVar, b2);
                            rcVar.j = runnable2;
                        }
                        view.post(runnable2);
                    } else {
                        ActionMode actionMode2 = rcVar.h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    oc ocVar3 = rcVar.i;
                    if (ocVar3 != null) {
                        view.removeCallbacks(ocVar3);
                    }
                    rcVar.h = null;
                }
            case 1:
                mx mxVar = (mx) obj2;
                tm3 tm3Var = ((nx) this.u).c;
                boolean z2 = this.t;
                try {
                    if (!z2) {
                        u42.R(obj);
                        tm3Var.setValue(mxVar);
                        this.t = true;
                        Object m2 = mxVar.b.m(this);
                        if (m2 != bi0Var) {
                            m2 = t45Var;
                        }
                        if (m2 == bi0Var) {
                            return bi0Var;
                        }
                    } else {
                        if (!z2) {
                            kp.w("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        u42.R(obj);
                    }
                    return t45Var;
                } finally {
                    tm3Var.setValue(null);
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    s10 s10Var2 = (s10) obj2;
                    ha1 ha1Var = s10Var2.c.b;
                    this.u = s10Var2;
                    this.t = true;
                    Object A = e44.A(ha1Var, this);
                    if (A == bi0Var) {
                        return bi0Var;
                    }
                    obj = A;
                    s10Var = s10Var2;
                } else {
                    if (!z3) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    s10Var = (s10) this.u;
                    u42.R(obj);
                }
                Set set = s10.h;
                return s10Var.a((xf2) obj);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    this.t = true;
                    Object f = ((fv0) this.u).b.f((Bitmap) obj2, this);
                    return f == bi0Var ? bi0Var : f;
                }
                if (z4) {
                    u42.R(obj);
                    return obj;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.t;
                if (z5) {
                    if (z5) {
                        u42.R(obj);
                        return obj;
                    }
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
                la5 la5Var = (la5) this.u;
                this.t = true;
                Object g = la5Var.g(new qq3((Object) la5Var, obj2, (byte) 19), this);
                return g == bi0Var ? bi0Var : g;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc(s10 s10Var, ne0 ne0Var) {
        super(1, ne0Var);
        this.s = (byte) 2;
        this.v = s10Var;
    }
}
