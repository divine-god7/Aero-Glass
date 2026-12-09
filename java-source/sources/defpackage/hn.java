package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hn {
    public final String a;
    public final boolean b;
    public final String c;

    public hn(String str, String str2, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    public static hn a(hn hnVar, String str, boolean z, String str2, int i) {
        if ((i & 1) != 0) {
            str = hnVar.a;
        }
        if ((i & 2) != 0) {
            z = hnVar.b;
        }
        if ((i & 4) != 0) {
            str2 = hnVar.c;
        }
        return new hn(str, str2, z);
    }

    public final boolean b() {
        return this.b;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn)) {
            return false;
        }
        hn hnVar = (hn) obj;
        return x92.j(this.a, hnVar.a) && this.b == hnVar.b && x92.j(this.c, hnVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int c = yk2.c((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.c;
        return c + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppOverride(label=");
        sb.append(this.a);
        sb.append(", hidden=");
        sb.append(this.b);
        sb.append(", icon=");
        return ru3.q(sb, this.c, ")");
    }

    public /* synthetic */ hn() {
        this(null, null, false);
    }
}
