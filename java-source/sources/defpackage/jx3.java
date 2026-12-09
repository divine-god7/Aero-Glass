package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jx3 {
    public final Class a;
    public final Class b;

    public jx3(Class cls, Class cls2) {
        this.a = cls;
        this.b = cls2;
    }

    public static jx3 a(Class cls) {
        return new jx3(ix3.class, cls);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || jx3.class != obj.getClass()) {
            return false;
        }
        jx3 jx3Var = (jx3) obj;
        if (this.b.equals(jx3Var.b)) {
            return this.a.equals(jx3Var.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        Class cls = this.b;
        Class cls2 = this.a;
        if (cls2 == ix3.class) {
            return cls.getName();
        }
        return "@" + cls2.getName() + " " + cls.getName();
    }
}
