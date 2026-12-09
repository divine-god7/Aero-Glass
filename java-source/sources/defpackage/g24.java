package defpackage;

import android.util.Log;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.File;
import java.io.FileNotFoundException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class g24 implements oe0, c21, j25, pa0 {
    public final /* synthetic */ byte o;

    public static /* synthetic */ void c() {
        throw new u90(false);
    }

    public static /* synthetic */ void d(int i, int i2, Object obj, String str) {
        throw new IllegalArgumentException((str + i + obj + i2).toString());
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static /* synthetic */ void f(String str) {
        throw new rs5(str);
    }

    public static /* synthetic */ void h(String str, Object obj, Object obj2) {
        throw new u90(str + obj + obj2, (byte) 1);
    }

    public static /* synthetic */ void i() {
        throw new qs5();
    }

    @Override // defpackage.c21
    public float b(float f) {
        return 1.0f - ((float) Math.pow(1.0f - b33.x(f, 0.0f, 1.0f), 2.5d));
    }

    @Override // defpackage.oe0
    public Object g(t67 t67Var) {
        boolean z;
        if (t67Var.j()) {
            xs xsVar = (xs) t67Var.h();
            av6 av6Var = av6.w;
            av6Var.i("Crashlytics report successfully enqueued to DataTransport: " + xsVar.b);
            File file = xsVar.c;
            if (file.delete()) {
                av6Var.i("Deleted report file: " + file.getPath());
            } else {
                av6Var.q("Crashlytics could not delete report file: " + file.getPath(), null);
            }
            z = true;
        } else {
            Log.w("FirebaseCrashlytics", "Crashlytics report could not be enqueued to DataTransport", t67Var.g());
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        f25 lambda$getComponents$0;
        f25 lambda$getComponents$1;
        f25 lambda$getComponents$2;
        switch (this.o) {
            case 13:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(shVar);
                return lambda$getComponents$0;
            case 14:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(shVar);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(shVar);
                return lambda$getComponents$2;
        }
    }

    public /* synthetic */ g24(byte b) {
        this.o = b;
    }

    @Override // defpackage.j25
    public void a(Exception exc) {
    }
}
