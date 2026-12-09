package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class q62 {
    public static final q62 o;
    public static final q62 p;
    public static final q62 q;
    public static final /* synthetic */ q62[] r;

    static {
        q62 q62Var = new q62("Yes", 0);
        o = q62Var;
        q62 q62Var2 = new q62("No", 1);
        p = q62Var2;
        q62 q62Var3 = new q62("NotInitialized", 2);
        q = q62Var3;
        r = new q62[]{q62Var, q62Var2, q62Var3};
    }

    public static q62 valueOf(String str) {
        return (q62) Enum.valueOf(q62.class, str);
    }

    public static q62[] values() {
        return (q62[]) r.clone();
    }
}
