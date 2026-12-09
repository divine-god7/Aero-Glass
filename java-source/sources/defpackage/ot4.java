package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ot4 extends ft4 {
    public final String b;
    public final int c;
    public final bg1 d;

    public ot4(Object obj, String str, int i, bg1 bg1Var) {
        super(obj);
        this.b = str;
        this.c = i;
        this.d = bg1Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextContextMenuItem(key=");
        sb.append(this.a);
        sb.append(", label=\"");
        sb.append(this.b);
        sb.append("\", leadingIcon=");
        return nt4.b(this.c, ")", sb);
    }
}
