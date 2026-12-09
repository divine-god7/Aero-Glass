package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class yr3 {
    public final mr3 a;

    public yr3(mr3 mr3Var) {
        this.a = mr3Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yr3) {
            return x92.j(this.a, ((yr3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        mr3 mr3Var = this.a;
        if (mr3Var != null) {
            return mr3Var.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.a + ")";
    }
}
