package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c90 extends rq4 implements pg1 {
    public boolean s;
    public final /* synthetic */ ha1[] t;
    public final /* synthetic */ int u;
    public final /* synthetic */ AtomicInteger v;
    public final /* synthetic */ i10 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c90(ha1[] ha1VarArr, int i, AtomicInteger atomicInteger, i10 i10Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.t = ha1VarArr;
        this.u = i;
        this.v = atomicInteger;
        this.w = i10Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((c90) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new c90(this.t, this.u, this.v, this.w, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z = this.s;
        AtomicInteger atomicInteger = this.v;
        i10 i10Var = this.w;
        try {
            if (!z) {
                u42.R(obj);
                ha1[] ha1VarArr = this.t;
                int i = this.u;
                ha1 ha1Var = ha1VarArr[i];
                b90 b90Var = new b90(i10Var, i);
                this.s = true;
                Object b = ha1Var.b(b90Var, this);
                bi0 bi0Var = bi0.o;
                if (b == bi0Var) {
                    return bi0Var;
                }
            } else {
                if (!z) {
                    kp.w("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                u42.R(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                pb4.v(i10Var);
            }
            return t45.a;
        } finally {
            if (atomicInteger.decrementAndGet() == 0) {
                pb4.v(i10Var);
            }
        }
    }
}
