package defpackage;

import android.util.SparseArray;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w90 {
    public static final w90 o;
    public static final /* synthetic */ w90[] p;

    /* JADX INFO: Fake field, exist only in values array */
    w90 EF0;

    static {
        w90 w90Var = new w90("NOT_SET", 0);
        w90 w90Var2 = new w90("EVENT_OVERRIDE", 1);
        o = w90Var2;
        p = new w90[]{w90Var, w90Var2};
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, w90Var);
        sparseArray.put(5, w90Var2);
    }

    public static w90 valueOf(String str) {
        return (w90) Enum.valueOf(w90.class, str);
    }

    public static w90[] values() {
        return (w90[]) p.clone();
    }
}
