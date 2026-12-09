package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class k24 implements Serializable {
    public final Throwable o;

    public k24(Throwable th) {
        th.getClass();
        this.o = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k24) {
            return x92.j(this.o, ((k24) obj).o);
        }
        return false;
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.o + ')';
    }
}
