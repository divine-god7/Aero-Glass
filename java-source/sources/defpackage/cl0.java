package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class cl0 {
    public static final cl0 o;
    public static final cl0 p;
    public static final cl0 q;
    public static final /* synthetic */ cl0[] r;

    static {
        cl0 cl0Var = new cl0("None", 0);
        o = cl0Var;
        cl0 cl0Var2 = new cl0("Cancelled", 1);
        p = cl0Var2;
        cl0 cl0Var3 = new cl0("Redirected", 2);
        q = cl0Var3;
        r = new cl0[]{cl0Var, cl0Var2, cl0Var3, new cl0("RedirectCancelled", 3)};
    }

    public static cl0 valueOf(String str) {
        return (cl0) Enum.valueOf(cl0.class, str);
    }

    public static cl0[] values() {
        return (cl0[]) r.clone();
    }
}
