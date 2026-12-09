package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class we1 implements Comparable {
    public final int o;
    public final int p;
    public final String q;
    public final String r;

    public we1(int i, int i2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.o = i;
        this.p = i2;
        this.q = str;
        this.r = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        we1 we1Var = (we1) obj;
        we1Var.getClass();
        int i = this.o - we1Var.o;
        return i == 0 ? this.p - we1Var.p : i;
    }
}
