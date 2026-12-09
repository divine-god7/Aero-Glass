package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class yq5 implements Iterable, iw5, fv5 {
    public final TreeMap o;
    public final TreeMap p;

    public yq5(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                t(i, (iw5) list.get(i));
            }
        }
    }

    @Override // defpackage.iw5
    public final String a() {
        return w(",");
    }

    @Override // defpackage.iw5
    public final Boolean d() {
        return Boolean.TRUE;
    }

    @Override // defpackage.iw5
    public final Iterator e() {
        return new hp5(this, this.o.keySet().iterator(), this.p.keySet().iterator());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof yq5)) {
            return false;
        }
        yq5 yq5Var = (yq5) obj;
        if (r() != yq5Var.r()) {
            return false;
        }
        TreeMap treeMap = this.o;
        if (treeMap.isEmpty()) {
            return yq5Var.o.isEmpty();
        }
        for (int intValue = ((Integer) treeMap.firstKey()).intValue(); intValue <= ((Integer) treeMap.lastKey()).intValue(); intValue++) {
            if (!s(intValue).equals(yq5Var.s(intValue))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02dc, code lost:
    
        if (defpackage.vq6.c(r7, r2, (defpackage.gw5) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).r() == r7.r()) goto L168;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x052a  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x081c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01f2  */
    @Override // defpackage.iw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.iw5 f(java.lang.String r37, defpackage.m40 r38, java.util.ArrayList r39) {
        /*
            Method dump skipped, instructions count: 2166
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq5.f(java.lang.String, m40, java.util.ArrayList):iw5");
    }

    @Override // defpackage.fv5
    public final void h(String str, iw5 iw5Var) {
        TreeMap treeMap = this.p;
        if (iw5Var == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, iw5Var);
        }
    }

    public final int hashCode() {
        return this.o.hashCode() * 31;
    }

    @Override // defpackage.iw5
    public final Double i() {
        TreeMap treeMap = this.o;
        return treeMap.size() == 1 ? s(0).i() : treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new cq5(this);
    }

    @Override // defpackage.fv5
    public final iw5 j(String str) {
        iw5 iw5Var;
        return "length".equals(str) ? new ys5(Double.valueOf(r())) : (!l(str) || (iw5Var = (iw5) this.p.get(str)) == null) ? iw5.f : iw5Var;
    }

    @Override // defpackage.fv5
    public final boolean l(String str) {
        return "length".equals(str) || this.p.containsKey(str);
    }

    @Override // defpackage.iw5
    public final iw5 o() {
        yq5 yq5Var = new yq5();
        for (Map.Entry entry : this.o.entrySet()) {
            boolean z = entry.getValue() instanceof fv5;
            TreeMap treeMap = yq5Var.o;
            if (z) {
                treeMap.put((Integer) entry.getKey(), (iw5) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((iw5) entry.getValue()).o());
            }
        }
        return yq5Var;
    }

    public final List p() {
        ArrayList arrayList = new ArrayList(r());
        for (int i = 0; i < r(); i++) {
            arrayList.add(s(i));
        }
        return arrayList;
    }

    public final Iterator q() {
        return this.o.keySet().iterator();
    }

    public final int r() {
        TreeMap treeMap = this.o;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final iw5 s(int i) {
        iw5 iw5Var;
        if (i < r()) {
            return (!u(i) || (iw5Var = (iw5) this.o.get(Integer.valueOf(i))) == null) ? iw5.f : iw5Var;
        }
        kp.m("Attempting to get element outside of current array");
        return null;
    }

    public final void t(int i, iw5 iw5Var) {
        if (i > 32468) {
            kp.w("Array too large");
            return;
        }
        if (i < 0) {
            kp.m(ge.h(i, "Out of bounds index: ", new StringBuilder(String.valueOf(i).length() + 21)));
            return;
        }
        TreeMap treeMap = this.o;
        if (iw5Var == null) {
            treeMap.remove(Integer.valueOf(i));
        } else {
            treeMap.put(Integer.valueOf(i), iw5Var);
        }
    }

    public final String toString() {
        return w(",");
    }

    public final boolean u(int i) {
        if (i >= 0) {
            TreeMap treeMap = this.o;
            if (i <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i));
            }
        }
        kp.m(ge.h(i, "Out of bounds index: ", new StringBuilder(String.valueOf(i).length() + 21)));
        return false;
    }

    public final void v(int i) {
        TreeMap treeMap = this.o;
        int intValue = ((Integer) treeMap.lastKey()).intValue();
        if (i > intValue || i < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i));
        if (i == intValue) {
            int i2 = i - 1;
            Integer valueOf = Integer.valueOf(i2);
            if (treeMap.containsKey(valueOf) || i2 < 0) {
                return;
            }
            treeMap.put(valueOf, iw5.f);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            Integer valueOf2 = Integer.valueOf(i);
            iw5 iw5Var = (iw5) treeMap.get(valueOf2);
            if (iw5Var != null) {
                treeMap.put(Integer.valueOf(i - 1), iw5Var);
                treeMap.remove(valueOf2);
            }
        }
    }

    public final String w(String str) {
        String str2;
        StringBuilder sb = new StringBuilder();
        if (!this.o.isEmpty()) {
            int i = 0;
            while (true) {
                str2 = str == null ? "" : str;
                if (i >= r()) {
                    break;
                }
                iw5 s = s(i);
                sb.append(str2);
                if (!(s instanceof zw5) && !(s instanceof ew5)) {
                    sb.append(s.a());
                }
                i++;
            }
            sb.delete(0, str2.length());
        }
        return sb.toString();
    }

    public yq5() {
        this.o = new TreeMap();
        this.p = new TreeMap();
    }
}
