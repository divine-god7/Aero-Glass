package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d41 {
    public static final d41 o;
    public static final d41 p;
    public static final d41 q;
    public static final /* synthetic */ d41[] r;

    static {
        d41 d41Var = new d41("PreEnter", 0);
        o = d41Var;
        d41 d41Var2 = new d41("Visible", 1);
        p = d41Var2;
        d41 d41Var3 = new d41("PostExit", 2);
        q = d41Var3;
        r = new d41[]{d41Var, d41Var2, d41Var3};
    }

    public static d41 valueOf(String str) {
        return (d41) Enum.valueOf(d41.class, str);
    }

    public static d41[] values() {
        return (d41[]) r.clone();
    }
}
