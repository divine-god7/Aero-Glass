package defpackage;

import java.time.ZonedDateTime;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fp extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fp(int i, ne0 ne0Var, byte b) {
        super(i, ne0Var);
        this.s = b;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((fp) r((ne0) obj2, (ia1) obj)).t(t45Var);
            case 1:
                ((fp) r((ne0) obj2, (w83) obj)).t(t45Var);
                return bi0.o;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((fp) r((ne0) obj2, (ia1) obj)).t(t45Var);
            default:
                return ((fp) r((ne0) obj2, (ia1) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        switch (this.s) {
            case u42.s /* 0 */:
                fp fpVar = new fp(2, ne0Var, (byte) 0);
                fpVar.u = obj;
                return fpVar;
            case 1:
                fp fpVar2 = new fp(2, ne0Var, (byte) 1);
                fpVar2.u = obj;
                return fpVar2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                fp fpVar3 = new fp(2, ne0Var, (byte) 2);
                fpVar3.u = obj;
                return fpVar3;
            default:
                fp fpVar4 = new fp(2, ne0Var, (byte) 3);
                fpVar4.u = obj;
                return fpVar4;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        long second;
        byte b = this.s;
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                ia1 ia1Var = (ia1) this.u;
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    if (ia1Var.m(t45Var, this) == bi0Var) {
                        break;
                    }
                } else if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            case 1:
                w83 w83Var = (w83) this.u;
                boolean z2 = this.t;
                if (z2 && !z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    do {
                        w83Var.setValue(ZonedDateTime.now());
                        second = 60000 - ((r8.getSecond() * 1000) + (r8.getNano() / 1000000));
                        this.u = w83Var;
                        this.t = true;
                    } while (w70.y(second, this) != bi0Var);
                }
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ia1 ia1Var2 = (ia1) this.u;
                boolean z3 = this.t;
                if (!z3) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    if (ia1Var2.m(t45Var, this) == bi0Var) {
                        break;
                    }
                } else if (!z3) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
            default:
                ia1 ia1Var3 = (ia1) this.u;
                boolean z4 = this.t;
                if (!z4) {
                    u42.R(obj);
                    this.u = null;
                    this.t = true;
                    if (ia1Var3.m(null, this) == bi0Var) {
                        break;
                    }
                } else if (!z4) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    u42.R(obj);
                    break;
                }
                break;
        }
        return bi0Var;
    }
}
