package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class eo4 implements ng {
    public final String a;

    public /* synthetic */ eo4(String str) {
        this.a = str;
    }

    public static final /* synthetic */ eo4 a(String str) {
        return new eo4(str);
    }

    public final /* synthetic */ String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof eo4) {
            return this.a.equals(((eo4) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ru3.o("StringAnnotation(value=", this.a, ")");
    }
}
