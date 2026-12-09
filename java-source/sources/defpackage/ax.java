package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ax implements ne0, ci0, Serializable {
    public final ne0 o;

    public ax(ne0 ne0Var) {
        this.o = ne0Var;
    }

    @Override // defpackage.ci0
    public ci0 d() {
        ne0 ne0Var = this.o;
        if (ne0Var instanceof ci0) {
            return (ci0) ne0Var;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ne0
    public final void h(Object obj) {
        while (true) {
            ax axVar = this;
            ne0 ne0Var = axVar.o;
            ne0Var.getClass();
            try {
                obj = axVar.t(obj);
                if (obj == bi0.o) {
                    return;
                }
            } catch (Throwable th) {
                obj = new k24(th);
            }
            axVar.u();
            if (!(ne0Var instanceof ax)) {
                ne0Var.h(obj);
                return;
            }
            this = ne0Var;
        }
    }

    public ne0 r(ne0 ne0Var, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement s() {
        return st6.a(this);
    }

    public Object t(Object obj) {
        u42.R(obj);
        return obj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object s = s();
        if (s == null) {
            s = getClass().getName();
        }
        sb.append(s);
        return sb.toString();
    }

    public void u() {
    }
}
