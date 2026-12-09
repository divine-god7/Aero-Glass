package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class jy0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof jy0) && ey0.b(10.0f, 10.0f) && ey0.b(40.0f, 40.0f) && ey0.b(10.0f, 10.0f) && ey0.b(40.0f, 40.0f);
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ge.c(40.0f, ge.c(10.0f, ge.c(40.0f, Float.hashCode(10.0f) * 31, 31), 31), 31);
    }

    public final String toString() {
        String c = ey0.c(10.0f);
        String c2 = ey0.c(40.0f);
        return ge.j(ru3.t("DpTouchBoundsExpansion(start=", c, ", top=", c2, ", end="), ey0.c(10.0f), ", bottom=", ey0.c(40.0f), ", isLayoutDirectionAware=true)");
    }
}
