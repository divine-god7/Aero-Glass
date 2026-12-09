package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qg {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public qg(int i, int i2, Object obj, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i <= i2) {
            return;
        }
        i72.a("Reversed range is not supported");
    }

    public static qg d(qg qgVar, ng ngVar, int i, int i2) {
        Object obj = ngVar;
        if ((i2 & 1) != 0) {
            obj = qgVar.a;
        }
        int i3 = qgVar.b;
        if ((i2 & 4) != 0) {
            i = qgVar.c;
        }
        return new qg(i3, i, obj, qgVar.d);
    }

    public final Object a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final int c() {
        return this.c;
    }

    public final int e() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qg)) {
            return false;
        }
        qg qgVar = (qg) obj;
        return x92.j(this.a, qgVar.a) && this.b == qgVar.b && this.c == qgVar.c && x92.j(this.d, qgVar.d);
    }

    public final Object f() {
        return this.a;
    }

    public final int g() {
        return this.b;
    }

    public final String h() {
        return this.d;
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + ru3.c(this.c, ru3.c(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ")";
    }

    public qg(int i, int i2, Object obj) {
        this(i, i2, obj, "");
    }
}
