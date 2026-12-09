package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class rt5 implements iw5, fv5 {
    public final String o;
    public final HashMap p = new HashMap();

    public rt5(String str) {
        this.o = str;
    }

    @Override // defpackage.iw5
    public final String a() {
        return this.o;
    }

    public abstract iw5 c(m40 m40Var, List list);

    @Override // defpackage.iw5
    public final Boolean d() {
        return Boolean.TRUE;
    }

    @Override // defpackage.iw5
    public final Iterator e() {
        return new ku5(this.p.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rt5)) {
            return false;
        }
        rt5 rt5Var = (rt5) obj;
        String str = this.o;
        if (str != null) {
            return str.equals(rt5Var.o);
        }
        return false;
    }

    @Override // defpackage.iw5
    public final iw5 f(String str, m40 m40Var, ArrayList arrayList) {
        return "toString".equals(str) ? new ww5(this.o) : fv5.b(this, new ww5(str), m40Var, arrayList);
    }

    @Override // defpackage.fv5
    public final void h(String str, iw5 iw5Var) {
        HashMap hashMap = this.p;
        if (iw5Var == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, iw5Var);
        }
    }

    public final int hashCode() {
        String str = this.o;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // defpackage.iw5
    public final Double i() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.fv5
    public final iw5 j(String str) {
        HashMap hashMap = this.p;
        return hashMap.containsKey(str) ? (iw5) hashMap.get(str) : iw5.f;
    }

    @Override // defpackage.fv5
    public final boolean l(String str) {
        return this.p.containsKey(str);
    }

    @Override // defpackage.iw5
    public iw5 o() {
        return this;
    }
}
