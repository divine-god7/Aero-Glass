package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class zb2 extends CancellationException {
    public final transient fc2 o;

    public zb2(String str, Throwable th, fc2 fc2Var) {
        super(str);
        this.o = fc2Var;
        if (th != null) {
            initCause(th);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zb2)) {
            return false;
        }
        zb2 zb2Var = (zb2) obj;
        if (!x92.j(zb2Var.getMessage(), getMessage())) {
            return false;
        }
        Object obj2 = zb2Var.o;
        if (obj2 == null) {
            obj2 = ib3.p;
        }
        Object obj3 = this.o;
        if (obj3 == null) {
            obj3 = ib3.p;
        }
        return x92.j(obj2, obj3) && x92.j(zb2Var.getCause(), getCause());
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    public final int hashCode() {
        String message = getMessage();
        message.getClass();
        int hashCode = message.hashCode() * 31;
        Object obj = this.o;
        if (obj == null) {
            obj = ib3.p;
        }
        int hashCode2 = (obj.hashCode() + hashCode) * 31;
        Throwable cause = getCause();
        return hashCode2 + (cause != null ? cause.hashCode() : 0);
    }

    @Override // java.lang.Throwable
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("; job=");
        Object obj = this.o;
        if (obj == null) {
            obj = ib3.p;
        }
        sb.append(obj);
        return sb.toString();
    }
}
