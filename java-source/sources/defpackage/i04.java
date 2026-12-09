package defpackage;

import android.content.res.Resources;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i04 extends rq4 implements pg1 {
    public final /* synthetic */ byte s = 1;
    public boolean t;
    public int u;
    public Object v;
    public /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i04(bg1 bg1Var, c04 c04Var, w83 w83Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = bg1Var;
        this.w = c04Var;
        this.x = w83Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((i04) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((i04) r((ne0) obj2, (yv3) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.x;
        switch (b) {
            case u42.s /* 0 */:
                return new i04((bg1) this.v, (c04) this.w, (w83) obj2, ne0Var);
            default:
                i04 i04Var = new i04((Resources) obj2, this.u, ne0Var);
                i04Var.w = obj;
                return i04Var;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        int intValue;
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.x;
        bi0 bi0Var = bi0.o;
        ne0 ne0Var = null;
        switch (b) {
            case u42.s /* 0 */:
                w83 w83Var = (w83) obj2;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    String str = j04.a;
                    Integer num = (Integer) w83Var.getValue();
                    if (num != null) {
                        intValue = num.intValue();
                        this.u = intValue;
                        this.t = true;
                        if (w70.y(600L, this) == bi0Var) {
                            break;
                        }
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    intValue = this.u;
                    u42.R(obj);
                }
                bg1 bg1Var = (bg1) this.v;
                if (bg1Var != null) {
                    bg1Var.k(v70.A0(((c04) this.w).a(intValue).a, "\n", null, null, new zd3((byte) 21), 30));
                }
                String str2 = j04.a;
                w83Var.setValue(null);
                break;
            default:
                yv3 yv3Var = (yv3) this.w;
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    lq0 lq0Var = vw0.a;
                    bq0 bq0Var = bq0.q;
                    eh2 eh2Var = new eh2((Resources) obj2, this.u, ne0Var, (byte) 4);
                    this.w = null;
                    this.v = yv3Var;
                    this.t = true;
                    obj = kp0.Z(bq0Var, eh2Var, this);
                    if (obj == bi0Var) {
                        break;
                    }
                } else if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    yv3Var = (yv3) this.v;
                    u42.R(obj);
                }
                yv3Var.setValue(obj);
                break;
        }
        return t45Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i04(Resources resources, int i, ne0 ne0Var) {
        super(2, ne0Var);
        this.x = resources;
        this.u = i;
    }
}
