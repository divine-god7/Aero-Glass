package defpackage;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.NavigableSet;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class si0 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ si0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                qi0 qi0Var = ((wi0) obj).g;
                qi0Var.getClass();
                ki0.c();
                c23 c23Var = qi0Var.c;
                q71 q71Var = (q71) c23Var.q;
                String str = (String) c23Var.p;
                boolean z = true;
                if (new File((File) q71Var.c, str).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    new File((File) ((q71) c23Var.q).c, str).delete();
                } else {
                    NavigableSet d = ((fk0) qi0Var.m.b).d();
                    if ((d.isEmpty() ? null : (String) d.first()) == null || !qi0Var.j.c()) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            default:
                fi fiVar = (fi) ((q72) obj).q;
                p37 p37Var = (p37) fiVar.f;
                zd4 zd4Var = (zd4) fiVar.c;
                String str2 = p37Var.o;
                ki0.d();
                try {
                    HashMap d2 = p37.d(zd4Var);
                    ki0 ki0Var = new ki0(str2, d2);
                    ki0Var.q("User-Agent", "Crashlytics Android SDK/21.0.1");
                    ki0Var.q("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    p37.b(ki0Var, zd4Var);
                    String concat = "Requesting settings from ".concat(str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", concat, null);
                    }
                    String str3 = "Settings query params were: " + d2;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return p37Var.e(ki0Var.m());
                } catch (IOException e) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e);
                    return null;
                }
        }
    }
}
