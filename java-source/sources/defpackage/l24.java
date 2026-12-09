package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class l24 implements Serializable {
    public final Object o;

    public static final Throwable a(Object obj) {
        if (obj instanceof k24) {
            return ((k24) obj).o;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l24) {
            return this.o.equals(((l24) obj).o);
        }
        return false;
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    public final String toString() {
        Object obj = this.o;
        if (obj instanceof k24) {
            return ((k24) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
