package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dd3 extends e44 {
    public final s21 e;

    public dd3(ew ewVar) {
        ewVar.getClass();
        this.e = ewVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dd3) && x92.j(this.e, ((dd3) obj).e);
    }

    public final int hashCode() {
        return this.e.hashCode() * 31;
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.e + ", owner=null)";
    }
}
