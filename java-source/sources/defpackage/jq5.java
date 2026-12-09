package defpackage;

import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jq5 {
    public static final fk5 b = new fk5(1);
    public static final jq5 c;
    public final iq5 a;

    static {
        List list = Collections.EMPTY_LIST;
        c = new jq5(new iq5());
    }

    public jq5(iq5 iq5Var) {
        this.a = iq5Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof jq5) && ((jq5) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return ~this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
