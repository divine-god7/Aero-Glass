package defpackage;

import android.util.JsonReader;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.StringReader;
import java.util.Optional;
import java.util.function.Function;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class dk0 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        File file = (File) obj;
        try {
            ck0 ck0Var = fk0.g;
            String f = fk0.f(file);
            ck0Var.getClass();
            try {
                JsonReader jsonReader = new JsonReader(new StringReader(f));
                try {
                    et h = ck0.h(jsonReader);
                    jsonReader.close();
                    return Optional.of(h);
                } catch (Throwable th) {
                    try {
                        jsonReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IllegalStateException e) {
                throw new IOException(e);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to read the Profiling Manager file ", e2);
            return Optional.empty();
        }
    }
}
