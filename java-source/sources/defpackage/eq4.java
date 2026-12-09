package defpackage;

import java.io.Serializable;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class eq4 implements bq4, Serializable {
    public final Object o;

    public eq4(Object obj) {
        this.o = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eq4) {
            return this.o.equals(((eq4) obj).o);
        }
        return false;
    }

    @Override // defpackage.bq4
    public final Object get() {
        return this.o;
    }

    public final int hashCode() {
        return Objects.hash(this.o);
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.o + ")";
    }
}
