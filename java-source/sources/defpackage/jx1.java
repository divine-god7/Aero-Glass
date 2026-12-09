package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import com.siddastic.launcher.overlay.OverlayService;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class jx1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Context p;
    public final /* synthetic */ w83 q;

    public /* synthetic */ jx1(Context context, w83 w83Var, byte b) {
        this.o = b;
        this.p = context;
        this.q = w83Var;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        Object k24Var;
        Object obj2;
        byte b = this.o;
        w83 w83Var = this.q;
        Context context = this.p;
        switch (b) {
            case u42.s /* 0 */:
                ((fr2) obj).getClass();
                aj3 aj3Var = OverlayService.R;
                w83Var.setValue(Boolean.valueOf(aj3.a(context)));
                return new os1((byte) 1);
            default:
                ex0 ex0Var = (ex0) obj;
                ex0Var.getClass();
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                bc bcVar = new bc(w83Var, (byte) 1);
                if (connectivityManager != null) {
                    try {
                        connectivityManager.registerDefaultNetworkCallback(bcVar);
                        obj2 = t45.a;
                    } catch (Throwable th) {
                        k24Var = new k24(th);
                    }
                } else {
                    obj2 = null;
                }
                k24Var = obj2;
                return new jb2(!(k24Var instanceof k24), ex0Var, connectivityManager, bcVar);
        }
    }
}
