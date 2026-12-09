package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class hz1 {
    public final long a;
    public final String b;
    public final long c;
    public final int d;
    public final String e;
    public final String f;
    public final String g;
    public final Long h;
    public final String i;
    public final String j;
    public final int k;
    public final int l;
    public final Integer m;
    public final String n;
    public final String o;
    public final Integer p;
    public final Integer q;

    public hz1(long j, String str, long j2, int i, String str2, String str3, String str4, Long l, String str5, String str6, int i2, int i3, Integer num, String str7, String str8, Integer num2, Integer num3) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = j2;
        this.d = i;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = l;
        this.i = str5;
        this.j = str6;
        this.k = i2;
        this.l = i3;
        this.m = num;
        this.n = str7;
        this.o = str8;
        this.p = num2;
        this.q = num3;
    }

    public static hz1 a(hz1 hz1Var, String str, String str2, String str3, Long l, String str4, String str5, Integer num, String str6, String str7, int i) {
        long j = hz1Var.a;
        String str8 = hz1Var.b;
        long j2 = hz1Var.c;
        int i2 = hz1Var.d;
        String str9 = (i & 16) != 0 ? hz1Var.e : str;
        String str10 = (i & 32) != 0 ? hz1Var.f : str2;
        String str11 = (i & 64) != 0 ? hz1Var.g : str3;
        Long l2 = (i & 128) != 0 ? hz1Var.h : l;
        String str12 = (i & 256) != 0 ? hz1Var.i : str4;
        String str13 = (i & 512) != 0 ? hz1Var.j : str5;
        int i3 = hz1Var.k;
        String str14 = str10;
        String str15 = str11;
        Long l3 = l2;
        String str16 = str12;
        String str17 = str13;
        int i4 = hz1Var.l;
        Integer num2 = (i & 4096) != 0 ? hz1Var.m : num;
        String str18 = str9;
        String str19 = (i & 8192) != 0 ? hz1Var.n : str6;
        String str20 = (i & 16384) != 0 ? hz1Var.o : str7;
        Integer num3 = hz1Var.p;
        Integer num4 = hz1Var.q;
        str8.getClass();
        str18.getClass();
        return new hz1(j, str8, j2, i2, str18, str14, str15, l3, str16, str17, i3, i4, num2, str19, str20, num3, num4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz1)) {
            return false;
        }
        hz1 hz1Var = (hz1) obj;
        return this.a == hz1Var.a && x92.j(this.b, hz1Var.b) && this.c == hz1Var.c && this.d == hz1Var.d && x92.j(this.e, hz1Var.e) && x92.j(this.f, hz1Var.f) && x92.j(this.g, hz1Var.g) && x92.j(this.h, hz1Var.h) && x92.j(this.i, hz1Var.i) && x92.j(this.j, hz1Var.j) && this.k == hz1Var.k && this.l == hz1Var.l && x92.j(this.m, hz1Var.m) && x92.j(this.n, hz1Var.n) && x92.j(this.o, hz1Var.o) && x92.j(this.p, hz1Var.p) && x92.j(this.q, hz1Var.q);
    }

    public final int hashCode() {
        int a = nt4.a(ru3.c(this.d, yk2.b(nt4.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
        String str = this.f;
        int hashCode = (a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.g;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.h;
        int hashCode3 = (hashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.i;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int c = ru3.c(this.l, ru3.c(this.k, (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31);
        Integer num = this.m;
        int hashCode5 = (c + (num == null ? 0 : num.hashCode())) * 31;
        String str5 = this.n;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int hashCode7 = (hashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num2 = this.p;
        int hashCode8 = (hashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.q;
        return hashCode8 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HomeItemEntity(id=");
        sb.append(this.a);
        sb.append(", container=");
        sb.append(this.b);
        sb.append(", containerId=");
        sb.append(this.c);
        sb.append(", position=");
        sb.append(this.d);
        sb.append(", type=");
        sb.append(this.e);
        sb.append(", packageName=");
        ru3.y(sb, this.f, ", activityName=", this.g, ", profileId=");
        sb.append(this.h);
        sb.append(", shortcutId=");
        sb.append(this.i);
        sb.append(", title=");
        sb.append(this.j);
        sb.append(", spanColumns=");
        sb.append(this.k);
        sb.append(", spanRows=");
        sb.append(this.l);
        sb.append(", appWidgetId=");
        sb.append(this.m);
        sb.append(", widgetConfig=");
        ru3.y(sb, this.n, ", depth=", this.o, ", cellColumn=");
        sb.append(this.p);
        sb.append(", cellRow=");
        sb.append(this.q);
        sb.append(")");
        return sb.toString();
    }
}
