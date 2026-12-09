package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vl2 {
    public static final vl2 o;
    public static final /* synthetic */ vl2[] p;

    static {
        vl2 vl2Var = new vl2("Horizontal", 0);
        o = vl2Var;
        p = new vl2[]{vl2Var, new vl2("Vertical", 1)};
    }

    public static vl2 valueOf(String str) {
        return (vl2) Enum.valueOf(vl2.class, str);
    }

    public static vl2[] values() {
        return (vl2[]) p.clone();
    }
}
