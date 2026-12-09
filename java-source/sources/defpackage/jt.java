package defpackage;

import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jt extends zj0 {
    public final String a;
    public final String b;
    public final String c;
    public final long d;
    public final Long e;
    public final boolean f;
    public final hj0 g;
    public final yj0 h;
    public final xj0 i;
    public final ij0 j;
    public final List k;
    public final int l;

    public jt(String str, String str2, String str3, long j, Long l, boolean z, hj0 hj0Var, yj0 yj0Var, xj0 xj0Var, ij0 ij0Var, List list, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = l;
        this.f = z;
        this.g = hj0Var;
        this.h = yj0Var;
        this.i = xj0Var;
        this.j = ij0Var;
        this.k = list;
        this.l = i;
    }

    @Override // defpackage.zj0
    public final ht a() {
        ht htVar = new ht();
        htVar.a = this.a;
        htVar.b = this.b;
        htVar.c = this.c;
        htVar.d = this.d;
        htVar.e = this.e;
        htVar.f = this.f;
        htVar.g = this.g;
        htVar.h = this.h;
        htVar.i = this.i;
        htVar.j = this.j;
        htVar.k = this.k;
        htVar.l = this.l;
        htVar.m = (byte) 7;
        return htVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zj0) {
            jt jtVar = (jt) ((zj0) obj);
            if (this.a.equals(jtVar.a) && this.b.equals(jtVar.b)) {
                String str = jtVar.c;
                String str2 = this.c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.d == jtVar.d) {
                        Long l = jtVar.e;
                        Long l2 = this.e;
                        if (l2 != null ? l2.equals(l) : l == null) {
                            if (this.f == jtVar.f && this.g.equals(jtVar.g)) {
                                yj0 yj0Var = jtVar.h;
                                yj0 yj0Var2 = this.h;
                                if (yj0Var2 != null ? yj0Var2.equals(yj0Var) : yj0Var == null) {
                                    xj0 xj0Var = jtVar.i;
                                    xj0 xj0Var2 = this.i;
                                    if (xj0Var2 != null ? xj0Var2.equals(xj0Var) : xj0Var == null) {
                                        ij0 ij0Var = jtVar.j;
                                        ij0 ij0Var2 = this.j;
                                        if (ij0Var2 != null ? ij0Var2.equals(ij0Var) : ij0Var == null) {
                                            List list = jtVar.k;
                                            List list2 = this.k;
                                            if (list2 != null ? list2.equals(list) : list == null) {
                                                if (this.l == jtVar.l) {
                                                    return true;
                                                }
                                            }
                                        }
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
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int hashCode2 = str == null ? 0 : str.hashCode();
        long j = this.d;
        int i = (((hashCode ^ hashCode2) * 1000003) ^ ((int) ((j >>> 32) ^ j))) * 1000003;
        Long l = this.e;
        int hashCode3 = (((((i ^ (l == null ? 0 : l.hashCode())) * 1000003) ^ (this.f ? 1231 : 1237)) * 1000003) ^ this.g.hashCode()) * 1000003;
        yj0 yj0Var = this.h;
        int hashCode4 = (hashCode3 ^ (yj0Var == null ? 0 : yj0Var.hashCode())) * 1000003;
        xj0 xj0Var = this.i;
        int hashCode5 = (hashCode4 ^ (xj0Var == null ? 0 : xj0Var.hashCode())) * 1000003;
        ij0 ij0Var = this.j;
        int hashCode6 = (hashCode5 ^ (ij0Var == null ? 0 : ij0Var.hashCode())) * 1000003;
        List list = this.k;
        return this.l ^ ((hashCode6 ^ (list != null ? list.hashCode() : 0)) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Session{generator=");
        sb.append(this.a);
        sb.append(", identifier=");
        sb.append(this.b);
        sb.append(", appQualitySessionId=");
        sb.append(this.c);
        sb.append(", startedAt=");
        sb.append(this.d);
        sb.append(", endedAt=");
        sb.append(this.e);
        sb.append(", crashed=");
        sb.append(this.f);
        sb.append(", app=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", os=");
        sb.append(this.i);
        sb.append(", device=");
        sb.append(this.j);
        sb.append(", events=");
        sb.append(this.k);
        sb.append(", generatorType=");
        return nt4.b(this.l, "}", sb);
    }
}
