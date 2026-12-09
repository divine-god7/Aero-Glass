package defpackage;

import java.io.Serializable;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class j40 extends rq4 implements bg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Serializable v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j40(Object obj, Serializable serializable, Object obj2, ne0 ne0Var, byte b) {
        super(1, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = serializable;
        this.w = obj2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.s;
        t45 t45Var = t45.a;
        Object obj2 = this.w;
        Serializable serializable = this.v;
        Object obj3 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new j40((k40) obj3, (ArrayList) serializable, (ArrayList) obj2, (ne0) obj, (byte) 0).t(t45Var);
            default:
                return new j40((dn3) obj3, (k15) serializable, (pg1) obj2, (ne0) obj, (byte) 1).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        Serializable serializable = this.v;
        Object obj3 = this.u;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    this.t = true;
                    if (k40.a((k40) obj3, (ArrayList) serializable, (ArrayList) obj2, this) == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                return t45.a;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    this.t = true;
                    Object e = ((dn3) obj3).e((k15) serializable, (pg1) obj2, this);
                    return e == bi0Var ? bi0Var : e;
                }
                if (z2) {
                    u42.R(obj);
                    return obj;
                }
                kp.w("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
