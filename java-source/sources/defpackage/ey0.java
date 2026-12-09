package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ey0 implements Comparable {
    public final float o;

    public static int a(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return 0;
        }
        return Float.compare(f, f2);
    }

    public static final boolean b(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String c(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return a(this.o, ((ey0) obj).o);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ey0) {
            return Float.compare(this.o, ((ey0) obj).o) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.o);
    }

    public final String toString() {
        return c(this.o);
    }
}
