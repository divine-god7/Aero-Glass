package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class b04 {
    public final String a;
    public final boolean b;

    public b04(String str) {
        this.a = str;
        this.b = false;
    }

    public static b04 a(b04 b04Var, String str, boolean z, int i) {
        if ((i & 1) != 0) {
            str = b04Var.a;
        }
        if ((i & 2) != 0) {
            z = b04Var.b;
        }
        b04Var.getClass();
        str.getClass();
        return new b04(str, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b04)) {
            return false;
        }
        b04 b04Var = (b04) obj;
        return x92.j(this.a, b04Var.a) && this.b == b04Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Reminder(text=" + this.a + ", done=" + this.b + ")";
    }

    public b04(String str, boolean z) {
        this.a = str;
        this.b = z;
    }
}
