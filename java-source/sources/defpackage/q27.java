package defpackage;

import android.os.StrictMode;
import android.util.Log;
import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class q27 implements xg1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ q27(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.xg1
    public final /* synthetic */ Object apply(Object obj) {
        byte b = this.a;
        Object obj2 = this.b;
        switch (b) {
            case u42.s /* 0 */:
                Log.w("FlagStore", "Failed to commit to updated flags for ".concat(String.valueOf(((e37) obj2).c)), (Throwable) obj);
                return null;
            default:
                u57 u57Var = (u57) obj2;
                r07 r07Var = (r07) obj;
                StrictMode.ThreadPolicy allowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
                try {
                    try {
                        synchronized (u57.i) {
                            u57.c((String) u57Var.f.get(), r07Var.t(), "ce-tmp");
                            u57Var.g = r07Var.t();
                        }
                        synchronized (u57.j) {
                            u57.c((String) u57Var.h.get(), r07Var.u(), "de-tmp");
                            r07Var.u();
                        }
                        return null;
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                } finally {
                    StrictMode.setThreadPolicy(allowThreadDiskWrites);
                }
        }
    }
}
