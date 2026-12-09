package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jp implements op, y30, ra0, q15, pa0, kd3, c21, ar0 {
    public final /* synthetic */ byte o;

    public static /* synthetic */ void c(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override // defpackage.q15
    public Object apply(Object obj) {
        switch (this.o) {
            case 10:
                fp0.b.getClass();
                return ck0.a.f((ak0) obj).getBytes(Charset.forName("UTF-8"));
            default:
                qc4 qc4Var = (qc4) obj;
                String f = rc4.b.f(qc4Var);
                f.getClass();
                qc4Var.getClass();
                Log.d("FirebaseSessions", "Session Event Type: SESSION_START");
                byte[] bytes = f.getBytes(c60.a);
                bytes.getClass();
                return bytes;
        }
    }

    @Override // defpackage.c21
    public float b(float f) {
        return o46.a(f);
    }

    @Override // defpackage.ar0
    public void d(zw3 zw3Var) {
        switch (this.o) {
            case 28:
                return;
            default:
                zw3Var.get().getClass();
                throw new ClassCastException();
        }
    }

    @Override // defpackage.ra0
    public List e(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // defpackage.op
    public int f(int i, pk2 pk2Var) {
        switch (this.o) {
            case u42.s /* 0 */:
                return Math.round((1.0f + 0.0f) * ((i + 0) / 2.0f));
            default:
                return Math.round((1.0f + (pk2Var != pk2.o ? 0.0f * (-1.0f) : 0.0f)) * ((i + 0) / 2.0f));
        }
    }

    @Override // defpackage.pa0
    public Object r(sh shVar) {
        v81 lambda$getComponents$0;
        z81 components$lambda$0;
        a91 components$lambda$1;
        switch (this.o) {
            case 11:
                Set c = shVar.c(jx3.a(xu.class));
                qs1 qs1Var = qs1.p;
                if (qs1Var == null) {
                    synchronized (qs1.class) {
                        try {
                            qs1Var = qs1.p;
                            if (qs1Var == null) {
                                qs1Var = new qs1((byte) 0);
                                qs1.p = qs1Var;
                            }
                        } finally {
                        }
                    }
                }
                return new xq0(c, qs1Var);
            case 13:
                return (ScheduledExecutorService) ExecutorsRegistrar.a.get();
            case 14:
                return (ScheduledExecutorService) ExecutorsRegistrar.c.get();
            case ho4.e /* 15 */:
                return (ScheduledExecutorService) ExecutorsRegistrar.b.get();
            case 16:
                zl2 zl2Var = ExecutorsRegistrar.a;
                return i45.o;
            case 23:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(shVar);
                return lambda$getComponents$0;
            case 25:
                components$lambda$0 = FirebaseSessionsRegistrar.getComponents$lambda$0(shVar);
                return components$lambda$0;
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(shVar);
                return components$lambda$1;
        }
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        Log.e("FirebaseCrashlytics", "Error fetching settings.", exc);
    }

    public /* synthetic */ jp(byte b) {
        this.o = b;
    }

    private final void a(zw3 zw3Var) {
    }

    @Override // defpackage.y30
    public void cancel() {
    }
}
