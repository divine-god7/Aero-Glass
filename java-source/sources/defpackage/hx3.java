package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hx3 {
    public static final hx3 o;
    public static final /* synthetic */ hx3[] p;

    static {
        hx3 hx3Var = new hx3("DEFAULT", 0);
        o = hx3Var;
        hx3 hx3Var2 = new hx3("UNMETERED_ONLY", 1);
        hx3 hx3Var3 = new hx3("UNMETERED_OR_DAILY", 2);
        hx3 hx3Var4 = new hx3("FAST_IF_RADIO_AWAKE", 3);
        hx3 hx3Var5 = new hx3("NEVER", 4);
        hx3 hx3Var6 = new hx3("UNRECOGNIZED", 5);
        p = new hx3[]{hx3Var, hx3Var2, hx3Var3, hx3Var4, hx3Var5, hx3Var6};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, hx3Var);
        sparseArray.put(1, hx3Var2);
        sparseArray.put(2, hx3Var3);
        sparseArray.put(3, hx3Var4);
        sparseArray.put(4, hx3Var5);
        sparseArray.put(-1, hx3Var6);
    }

    public static hx3 valueOf(String str) {
        return (hx3) Enum.valueOf(hx3.class, str);
    }

    public static hx3[] values() {
        return (hx3[]) p.clone();
    }
}
