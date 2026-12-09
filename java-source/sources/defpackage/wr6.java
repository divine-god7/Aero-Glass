package defpackage;

import android.app.Service;
import android.content.Intent;
import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class wr6 implements Runnable {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Cloneable s;

    public /* synthetic */ wr6(qs1 qs1Var, int i, gf6 gf6Var, Intent intent) {
        this.q = qs1Var;
        this.p = i;
        this.r = gf6Var;
        this.s = intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.o;
        Object obj = this.s;
        Object obj2 = this.r;
        int i = this.p;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                ((tr6) ((vf6) obj3).t).f(i, (Exception) obj2, (byte[]) obj);
                break;
            default:
                gf6 gf6Var = (gf6) obj2;
                Intent intent = (Intent) obj;
                Service service = (Service) ((qs1) obj3).o;
                wv6 wv6Var = (wv6) service;
                if (wv6Var.a(i)) {
                    gf6Var.B.b(Integer.valueOf(i), "Local AppMeasurementService processed last upload request. StartId");
                    gf6 gf6Var2 = ui6.c(service, null, null, null).t;
                    ui6.m(gf6Var2);
                    gf6Var2.B.a("Completed wakeful intent.");
                    wv6Var.b(intent);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wr6(vf6 vf6Var, int i, Exception exc, byte[] bArr, Map map) {
        this.q = vf6Var;
        this.p = i;
        this.r = exc;
        this.s = bArr;
    }
}
