package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class dz2 {
    public static final dz2 o;
    public static final dz2 p;
    public static final dz2 q;
    public static final /* synthetic */ dz2[] r;

    static {
        dz2 dz2Var = new dz2("XIAOMI", 0);
        o = dz2Var;
        dz2 dz2Var2 = new dz2("VIVO", 1);
        p = dz2Var2;
        dz2 dz2Var3 = new dz2("OTHER", 2);
        q = dz2Var3;
        r = new dz2[]{dz2Var, dz2Var2, dz2Var3};
    }

    public static dz2 valueOf(String str) {
        return (dz2) Enum.valueOf(dz2.class, str);
    }

    public static dz2[] values() {
        return (dz2[]) r.clone();
    }
}
