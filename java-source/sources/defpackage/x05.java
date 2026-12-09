package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class x05 {
    public static final x05 o;
    public static final x05 p;
    public static final x05 q;
    public static final /* synthetic */ x05[] r;

    static {
        x05 x05Var = new x05("Uninitialized", 0);
        o = x05Var;
        x05 x05Var2 = new x05("Detached", 1);
        p = x05Var2;
        x05 x05Var3 = new x05("Attached", 2);
        q = x05Var3;
        r = new x05[]{x05Var, x05Var2, x05Var3};
    }

    public static x05 valueOf(String str) {
        return (x05) Enum.valueOf(x05.class, str);
    }

    public static x05[] values() {
        return (x05[]) r.clone();
    }
}
