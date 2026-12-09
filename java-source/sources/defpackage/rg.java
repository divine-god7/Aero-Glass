package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class rg implements CharSequence {
    public final List o;
    public final String p;
    public final ArrayList q;
    public final ArrayList r;

    static {
        f44 f44Var = r64.a;
    }

    public rg(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.o = list;
        this.p = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i = 0; i < size; i++) {
                qg qgVar = (qg) list.get(i);
                if (qgVar.f() instanceof kk4) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(qgVar);
                } else if (qgVar.f() instanceof lm3) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(qgVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.q = arrayList;
        this.r = arrayList2;
        List J0 = arrayList2 != null ? v70.J0(arrayList2, new cd1((byte) 8)) : null;
        List list2 = J0;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        int e = ((qg) v70.v0(J0)).e();
        r73 r73Var = p82.a;
        r73 r73Var2 = new r73(1);
        r73Var2.a(e);
        int size2 = J0.size();
        for (int i2 = 1; i2 < size2; i2++) {
            qg qgVar2 = (qg) J0.get(i2);
            while (true) {
                if (r73Var2.b == 0) {
                    break;
                }
                int c = r73Var2.c();
                if (qgVar2.g() >= c) {
                    r73Var2.e(r73Var2.b - 1);
                } else if (qgVar2.e() > c) {
                    i72.a("Paragraph overlap not allowed, end " + qgVar2.e() + " should be less than or equal to " + c);
                }
            }
            r73Var2.a(qgVar2.e());
        }
    }

    public final List a(int i) {
        List list = this.o;
        if (list == null) {
            return s31.o;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            qg qgVar = (qg) obj;
            if ((qgVar.f() instanceof hs2) && sg.c(0, i, qgVar.g(), qgVar.e())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // java.lang.CharSequence
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final rg subSequence(int i, int i2) {
        if (i > i2) {
            i72.a("start (" + i + ") should be less or equal to end (" + i2 + ")");
        }
        String str = this.p;
        if (i == 0 && i2 == str.length()) {
            return this;
        }
        return new rg(sg.a(this.o, i, i2), str.substring(i, i2));
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.p.charAt(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rg)) {
            return false;
        }
        rg rgVar = (rg) obj;
        return x92.j(this.p, rgVar.p) && x92.j(this.o, rgVar.o);
    }

    public final int hashCode() {
        int hashCode = this.p.hashCode() * 31;
        List list = this.o;
        return hashCode + (list != null ? list.hashCode() : 0);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.p.length();
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.p;
    }

    public /* synthetic */ rg(String str) {
        this(str, s31.o);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public rg(java.lang.String r2, java.util.List r3) {
        /*
            r1 = this;
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L9
            r3 = 0
        L9:
            java.util.List r3 = (java.util.List) r3
            r1.<init>(r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rg.<init>(java.lang.String, java.util.List):void");
    }
}
