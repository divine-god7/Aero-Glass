package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class zw5 implements iw5 {
    @Override // defpackage.iw5
    public final String a() {
        return "undefined";
    }

    @Override // defpackage.iw5
    public final Boolean d() {
        return Boolean.FALSE;
    }

    @Override // defpackage.iw5
    public final Iterator e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj instanceof zw5;
    }

    @Override // defpackage.iw5
    public final iw5 f(String str, m40 m40Var, ArrayList arrayList) {
        throw new IllegalStateException("Undefined has no function ".concat(str));
    }

    @Override // defpackage.iw5
    public final Double i() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.iw5
    public final iw5 o() {
        return iw5.f;
    }
}
