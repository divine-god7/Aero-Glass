package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class n92 {
    public final int a;
    public final int b;
    public final jn2 c;

    public n92(int i, int i2, jn2 jn2Var) {
        this.a = i;
        this.b = i2;
        this.c = jn2Var;
        if (i < 0) {
            k72.a("startIndex should be >= 0");
        }
        if (i2 > 0) {
            return;
        }
        k72.a("size should be > 0");
    }
}
