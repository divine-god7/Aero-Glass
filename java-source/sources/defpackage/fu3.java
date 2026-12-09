package defpackage;

import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fu3 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public boolean t;
    public /* synthetic */ Object u;
    public final /* synthetic */ pg1 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fu3(pg1 pg1Var, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = pg1Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        m83 m83Var = (m83) obj;
        ne0 ne0Var = (ne0) obj2;
        switch (b) {
        }
        return ((fu3) r(ne0Var, m83Var)).t(t45Var);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        pg1 pg1Var = this.v;
        switch (b) {
            case u42.s /* 0 */:
                fu3 fu3Var = new fu3(pg1Var, ne0Var, (byte) 0);
                fu3Var.u = obj;
                return fu3Var;
            default:
                fu3 fu3Var2 = new fu3(pg1Var, ne0Var, (byte) 1);
                fu3Var2.u = obj;
                return fu3Var2;
        }
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        byte b = this.s;
        pg1 pg1Var = this.v;
        bi0 bi0Var = bi0.o;
        switch (b) {
            case u42.s /* 0 */:
                boolean z = this.t;
                if (!z) {
                    u42.R(obj);
                    m83 m83Var = (m83) this.u;
                    this.t = true;
                    obj = pg1Var.f(m83Var, this);
                    if (obj == bi0Var) {
                        return bi0Var;
                    }
                } else {
                    if (!z) {
                        kp.w("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u42.R(obj);
                }
                m83 m83Var2 = (m83) obj;
                m83Var2.getClass();
                ((AtomicBoolean) m83Var2.b.p).set(true);
                return m83Var2;
            default:
                boolean z2 = this.t;
                if (!z2) {
                    u42.R(obj);
                    m83 m83Var3 = new m83(new LinkedHashMap(((m83) this.u).a()), false);
                    this.u = m83Var3;
                    this.t = true;
                    return pg1Var.f(m83Var3, this) == bi0Var ? bi0Var : m83Var3;
                }
                if (!z2) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                m83 m83Var4 = (m83) this.u;
                u42.R(obj);
                return m83Var4;
        }
    }
}
