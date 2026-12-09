package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class kp2 {
    public static final kp2 o;
    public static final kp2 p;
    public static final /* synthetic */ kp2[] q;

    /* JADX INFO: Fake field, exist only in values array */
    kp2 EF0;

    static {
        kp2 kp2Var = new kp2("SYNCHRONIZED", 0);
        kp2 kp2Var2 = new kp2("PUBLICATION", 1);
        o = kp2Var2;
        kp2 kp2Var3 = new kp2("NONE", 2);
        p = kp2Var3;
        q = new kp2[]{kp2Var, kp2Var2, kp2Var3};
    }

    public static kp2 valueOf(String str) {
        return (kp2) Enum.valueOf(kp2.class, str);
    }

    public static kp2[] values() {
        return (kp2[]) q.clone();
    }
}
