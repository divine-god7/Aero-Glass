package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class bw5 implements iw5, fv5 {
    public final HashMap o = new HashMap();

    @Override // defpackage.iw5
    public final String a() {
        return "[object Object]";
    }

    @Override // defpackage.iw5
    public final Boolean d() {
        return Boolean.TRUE;
    }

    @Override // defpackage.iw5
    public final Iterator e() {
        return new ku5(this.o.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof bw5) {
            return this.o.equals(((bw5) obj).o);
        }
        return false;
    }

    @Override // defpackage.iw5
    public iw5 f(String str, m40 m40Var, ArrayList arrayList) {
        return "toString".equals(str) ? new ww5(toString()) : fv5.b(this, new ww5(str), m40Var, arrayList);
    }

    @Override // defpackage.fv5
    public final void h(String str, iw5 iw5Var) {
        HashMap hashMap = this.o;
        if (iw5Var == null) {
            hashMap.remove(str);
        } else {
            hashMap.put(str, iw5Var);
        }
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    @Override // defpackage.iw5
    public final Double i() {
        return Double.valueOf(Double.NaN);
    }

    @Override // defpackage.fv5
    public final iw5 j(String str) {
        HashMap hashMap = this.o;
        return hashMap.containsKey(str) ? (iw5) hashMap.get(str) : iw5.f;
    }

    @Override // defpackage.fv5
    public final boolean l(String str) {
        return this.o.containsKey(str);
    }

    @Override // defpackage.iw5
    public final iw5 o() {
        bw5 bw5Var = new bw5();
        for (Map.Entry entry : this.o.entrySet()) {
            boolean z = entry.getValue() instanceof fv5;
            HashMap hashMap = bw5Var.o;
            if (z) {
                hashMap.put((String) entry.getKey(), (iw5) entry.getValue());
            } else {
                hashMap.put((String) entry.getKey(), ((iw5) entry.getValue()).o());
            }
        }
        return bw5Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        HashMap hashMap = this.o;
        if (!hashMap.isEmpty()) {
            for (String str : hashMap.keySet()) {
                sb.append(String.format("%s: %s,", str, hashMap.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append('}');
        return sb.toString();
    }
}
