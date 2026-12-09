package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class i45 implements Executor {
    public static final i45 o;
    public static final Handler p;
    public static final /* synthetic */ i45[] q;

    static {
        i45 i45Var = new i45("INSTANCE", 0);
        o = i45Var;
        q = new i45[]{i45Var};
        p = new Handler(Looper.getMainLooper());
    }

    public static i45 valueOf(String str) {
        return (i45) Enum.valueOf(i45.class, str);
    }

    public static i45[] values() {
        return (i45[]) q.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        p.post(runnable);
    }
}
