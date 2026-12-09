package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class gb4 {
    public final String a;
    public final pg1 b;
    public final boolean c;

    public /* synthetic */ gb4(String str) {
        this(str, new cb4((byte) 5));
    }

    public final String toString() {
        return nt4.c("AccessibilityKey: ", this.a);
    }

    public gb4(String str, pg1 pg1Var) {
        this.a = str;
        this.b = pg1Var;
    }

    public gb4(int i, String str) {
        this(str);
        this.c = true;
    }

    public gb4(String str, boolean z, pg1 pg1Var) {
        this(str, pg1Var);
        this.c = z;
    }
}
