package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class rd2 implements Comparable {
    public static final rd2 p = new rd2();
    public final int o = 132116;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        rd2 rd2Var = (rd2) obj;
        rd2Var.getClass();
        return this.o - rd2Var.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        rd2 rd2Var = obj instanceof rd2 ? (rd2) obj : null;
        return rd2Var != null && this.o == rd2Var.o;
    }

    public final int hashCode() {
        return this.o;
    }

    public final String toString() {
        return "2.4.20";
    }
}
