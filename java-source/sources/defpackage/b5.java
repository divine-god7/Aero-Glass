package defpackage;

import android.os.Bundle;
import android.util.Log;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class b5 implements f00, d5, ar0 {
    public final /* synthetic */ w73 o;

    public /* synthetic */ b5(w73 w73Var) {
        this.o = w73Var;
    }

    @Override // defpackage.f00
    public void a(ti0 ti0Var) {
        w73 w73Var = this.o;
        synchronized (w73Var) {
            try {
                if (((f00) w73Var.b) instanceof ow0) {
                    ((ArrayList) w73Var.c).add(ti0Var);
                }
                ((f00) w73Var.b).a(ti0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ar0
    public void d(zw3 zw3Var) {
        w73 w73Var = this.o;
        av6 av6Var = av6.w;
        av6Var.i("AnalyticsConnector now available.");
        z4 z4Var = (z4) zw3Var.get();
        tz5 tz5Var = new tz5(z4Var, (byte) 5);
        int i = 0;
        c23 c23Var = new c23((byte) 6, (boolean) (0 == true ? 1 : 0));
        a5 a5Var = (a5) z4Var;
        av6 a = a5Var.a("clx", c23Var);
        if (a == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not register AnalyticsConnectorListener with Crashlytics origin.", null);
            }
            a = a5Var.a("crash", c23Var);
            if (a != null) {
                Log.w("FirebaseCrashlytics", "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version.", null);
            }
        }
        if (a == null) {
            av6Var.q("Could not register Firebase Analytics listener; a listener is already registered.", null);
            return;
        }
        av6Var.i("Registered Firebase Analytics listener.");
        k44 k44Var = new k44();
        ki0 ki0Var = new ki0(tz5Var);
        synchronized (w73Var) {
            try {
                ArrayList arrayList = (ArrayList) w73Var.c;
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    k44Var.a((ti0) obj);
                }
                c23Var.q = k44Var;
                c23Var.p = ki0Var;
                w73Var.b = k44Var;
                w73Var.a = ki0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.d5
    public void s(Bundle bundle) {
        ((d5) this.o.a).s(bundle);
    }
}
