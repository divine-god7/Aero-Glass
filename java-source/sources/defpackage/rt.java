package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rt extends qj0 {
    public final oj0 a;
    public final List b;
    public final List c;
    public final Boolean d;
    public final pj0 e;
    public final List f;
    public final int g;

    public rt(oj0 oj0Var, List list, List list2, Boolean bool, pj0 pj0Var, List list3, int i) {
        this.a = oj0Var;
        this.b = list;
        this.c = list2;
        this.d = bool;
        this.e = pj0Var;
        this.f = list3;
        this.g = i;
    }

    @Override // defpackage.qj0
    public final qt a() {
        qt qtVar = new qt();
        qtVar.a = this.a;
        qtVar.b = this.b;
        qtVar.c = this.c;
        qtVar.d = this.d;
        qtVar.e = this.e;
        qtVar.f = this.f;
        qtVar.g = this.g;
        qtVar.h = (byte) 1;
        return qtVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof qj0) {
            rt rtVar = (rt) ((qj0) obj);
            if (this.a.equals(rtVar.a)) {
                List list = rtVar.b;
                List list2 = this.b;
                if (list2 != null ? list2.equals(list) : list == null) {
                    List list3 = rtVar.c;
                    List list4 = this.c;
                    if (list4 != null ? list4.equals(list3) : list3 == null) {
                        Boolean bool = rtVar.d;
                        Boolean bool2 = this.d;
                        if (bool2 != null ? bool2.equals(bool) : bool == null) {
                            pj0 pj0Var = rtVar.e;
                            pj0 pj0Var2 = this.e;
                            if (pj0Var2 != null ? pj0Var2.equals(pj0Var) : pj0Var == null) {
                                List list5 = rtVar.f;
                                List list6 = this.f;
                                if (list6 != null ? list6.equals(list5) : list5 == null) {
                                    if (this.g == rtVar.g) {
                                        return true;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        List list = this.b;
        int hashCode2 = (hashCode ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.c;
        int hashCode3 = (hashCode2 ^ (list2 == null ? 0 : list2.hashCode())) * 1000003;
        Boolean bool = this.d;
        int hashCode4 = (hashCode3 ^ (bool == null ? 0 : bool.hashCode())) * 1000003;
        pj0 pj0Var = this.e;
        int hashCode5 = (hashCode4 ^ (pj0Var == null ? 0 : pj0Var.hashCode())) * 1000003;
        List list3 = this.f;
        return this.g ^ ((hashCode5 ^ (list3 != null ? list3.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Application{execution=");
        sb.append(this.a);
        sb.append(", customAttributes=");
        sb.append(this.b);
        sb.append(", internalKeys=");
        sb.append(this.c);
        sb.append(", background=");
        sb.append(this.d);
        sb.append(", currentProcessDetails=");
        sb.append(this.e);
        sb.append(", appProcessDetails=");
        sb.append(this.f);
        sb.append(", uiOrientation=");
        return nt4.b(this.g, "}", sb);
    }
}
