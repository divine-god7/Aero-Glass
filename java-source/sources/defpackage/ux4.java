package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ux4 implements qh0 {
    public final ThreadLocal o;

    public ux4(ThreadLocal threadLocal) {
        this.o = threadLocal;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ux4) && x92.j(this.o, ((ux4) obj).o);
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    public final String toString() {
        return "ThreadLocalKey(threadLocal=" + this.o + ')';
    }
}
