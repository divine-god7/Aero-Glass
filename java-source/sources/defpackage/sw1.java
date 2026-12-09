package defpackage;

import android.content.ActivityNotFoundException;
import android.util.AndroidRuntimeException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class sw1 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ k13 p;

    public /* synthetic */ sw1(k13 k13Var, byte b) {
        this.o = b;
        this.p = k13Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        byte b = this.o;
        t45 t45Var = t45.a;
        k13 k13Var = this.p;
        switch (b) {
            case u42.s /* 0 */:
                try {
                    k13Var.X(qy1.e);
                    break;
                } catch (ActivityNotFoundException | AndroidRuntimeException | SecurityException unused) {
                    break;
                }
            case 1:
                try {
                    k13Var.X(tx5.a());
                    break;
                } catch (ActivityNotFoundException | AndroidRuntimeException | SecurityException unused2) {
                    break;
                }
            default:
                try {
                    k13Var.X(tx5.a());
                    break;
                } catch (ActivityNotFoundException | AndroidRuntimeException | SecurityException unused3) {
                    break;
                }
        }
        return t45Var;
        return t45Var;
        return t45Var;
    }
}
