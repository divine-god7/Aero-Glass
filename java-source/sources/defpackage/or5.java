package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class or5 implements iw5 {
    public final boolean o;

    public or5(Boolean bool) {
        this.o = bool == null ? false : bool.booleanValue();
    }

    @Override // defpackage.iw5
    public final String a() {
        return Boolean.toString(this.o);
    }

    @Override // defpackage.iw5
    public final Boolean d() {
        return Boolean.valueOf(this.o);
    }

    @Override // defpackage.iw5
    public final Iterator e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof or5) && this.o == ((or5) obj).o;
    }

    @Override // defpackage.iw5
    public final iw5 f(String str, m40 m40Var, ArrayList arrayList) {
        boolean equals = "toString".equals(str);
        boolean z = this.o;
        if (equals) {
            return new ww5(Boolean.toString(z));
        }
        throw new IllegalArgumentException(Boolean.toString(z) + "." + str + " is not a function.");
    }

    public final int hashCode() {
        return Boolean.valueOf(this.o).hashCode();
    }

    @Override // defpackage.iw5
    public final Double i() {
        return Double.valueOf(true != this.o ? 0.0d : 1.0d);
    }

    @Override // defpackage.iw5
    public final iw5 o() {
        return new or5(Boolean.valueOf(this.o));
    }

    public final String toString() {
        return String.valueOf(this.o);
    }
}
