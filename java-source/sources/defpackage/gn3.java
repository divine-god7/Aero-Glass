package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class gn3 {
    public static final gn3 o;
    public static final /* synthetic */ gn3[] p;

    static {
        gn3 gn3Var = new gn3("CounterClockwise", 0);
        o = gn3Var;
        p = new gn3[]{gn3Var, new gn3("Clockwise", 1)};
    }

    public static gn3 valueOf(String str) {
        return (gn3) Enum.valueOf(gn3.class, str);
    }

    public static gn3[] values() {
        return (gn3[]) p.clone();
    }
}
