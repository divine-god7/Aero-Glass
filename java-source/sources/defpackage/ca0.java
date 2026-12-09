package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class ca0 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ la0 p;

    public /* synthetic */ ca0(la0 la0Var, byte b) {
        this.o = b;
        this.p = la0Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        byte b2 = 0;
        la0 la0Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                la0Var.reportFullyDrawn();
                return t45.a;
            case 1:
                return new xf1(la0Var.t, new ca0(la0Var, b2));
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                lw0 lw0Var = new lw0();
                la0Var.a().b(lw0Var);
                return lw0Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new j64(la0Var.getApplication(), la0Var, la0Var.getIntent() != null ? la0Var.getIntent().getExtras() : null);
            default:
                fd3 fd3Var = new fd3(new aa0(la0Var, (byte) 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (x92.j(Looper.myLooper(), Looper.getMainLooper())) {
                        la0Var.o.a(new r4(fd3Var, la0Var, (byte) 1));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new ba0(la0Var, fd3Var, (byte) 0));
                    }
                }
                return fd3Var;
        }
    }
}
