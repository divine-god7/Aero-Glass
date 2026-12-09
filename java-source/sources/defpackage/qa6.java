package defpackage;

import android.app.BroadcastOptions;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class qa6 extends tw5 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa6(Object obj, cm6 cm6Var, byte b) {
        super(cm6Var);
        this.e = b;
        this.f = obj;
    }

    @Override // defpackage.tw5
    public final void a() {
        BroadcastOptions makeBasic;
        BroadcastOptions shareIdentityEnabled;
        Bundle bundle;
        byte b = this.e;
        Object obj = this.f;
        switch (b) {
            case u42.s /* 0 */:
                ((fo4) obj).t();
                break;
            case 1:
                kc6 kc6Var = (kc6) obj;
                kc6Var.G();
                ui6 ui6Var = (ui6) kc6Var.o;
                ui6Var.y.getClass();
                kc6Var.S(false, false, SystemClock.elapsedRealtime());
                e36 e36Var = ui6Var.B;
                ui6.j(e36Var);
                ui6Var.y.getClass();
                e36Var.U(SystemClock.elapsedRealtime());
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                qe6 qe6Var = (qe6) obj;
                qe6Var.d().B.a("[sgtm] Starting client upload from DelayedRunnable");
                mr6 mr6Var = ((ui6) qe6Var.o).A;
                ui6.l(mr6Var);
                mr6Var.Y(new dw0((Object) this, (byte) 10));
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                df6 df6Var = (df6) obj;
                df6Var.W();
                df6Var.d().B.a("Starting upload from DelayedRunnable");
                df6Var.p.r();
                break;
            default:
                xx6 xx6Var = (xx6) obj;
                xx6Var.e().G();
                da6 da6Var = xx6Var.q;
                xx6.V(da6Var);
                List b0 = da6Var.b0(null, nw6.b(xe6.s), 1);
                if (!b0.isEmpty()) {
                    String str = ((ey6) b0.get(0)).b;
                    xx6Var.d().B.b(str, "[sgtm] Processing next sGTM batch for app");
                    xx6Var.b().getClass();
                    xx6Var.X = SystemClock.elapsedRealtime();
                    Intent intent = new Intent();
                    intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    intent.setPackage(str);
                    Context context = xx6Var.A.o;
                    if (Build.VERSION.SDK_INT < 34) {
                        context.sendBroadcast(intent);
                    } else {
                        makeBasic = BroadcastOptions.makeBasic();
                        shareIdentityEnabled = makeBasic.setShareIdentityEnabled(true);
                        bundle = shareIdentityEnabled.toBundle();
                        context.sendBroadcast(intent, null, bundle);
                    }
                }
                xx6Var.G();
                break;
        }
    }
}
