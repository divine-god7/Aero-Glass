package defpackage;

import android.view.ActionMode;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class va implements dx0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ va(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.dx0
    public final void a() {
        boolean isTerminated;
        byte b = this.a;
        boolean z = false;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                xt3 xt3Var = (xt3) obj;
                xt3Var.d();
                xt3Var.setTag(2131296469, null);
                xt3Var.D.removeViewImmediate(xt3Var);
                break;
            case 1:
                rc rcVar = (rc) obj;
                xj4 xj4Var = rcVar.e;
                q3 q3Var = xj4Var.h;
                if (q3Var != null) {
                    q3Var.a();
                }
                xj4Var.a();
                ActionMode actionMode = rcVar.h;
                if (actionMode != null) {
                    actionMode.finish();
                }
                rcVar.h = null;
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                mx mxVar = (mx) ((nx) obj).c.getValue();
                if (mxVar != null) {
                    mxVar.close();
                    break;
                }
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                AutoCloseable autoCloseable = (gc) obj;
                if (!(autoCloseable instanceof AutoCloseable)) {
                    if (!(autoCloseable instanceof ExecutorService)) {
                        kp.k();
                        break;
                    } else {
                        ExecutorService executorService = (ExecutorService) autoCloseable;
                        if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                            executorService.shutdown();
                            while (!isTerminated) {
                                try {
                                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                } catch (InterruptedException unused) {
                                    if (!z) {
                                        executorService.shutdownNow();
                                        z = true;
                                    }
                                }
                            }
                            if (z) {
                                Thread.currentThread().interrupt();
                                break;
                            }
                        }
                    }
                } else {
                    autoCloseable.close();
                    break;
                }
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((tu4) obj).m();
                break;
            case 5:
                ((g11) obj).Y();
                break;
            case 6:
                i52 i52Var = (i52) obj;
                if (!i52Var.e) {
                    i52Var.a(false);
                    break;
                }
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((bv2) obj).e.i(Float.NaN);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                y84 y84Var = (y84) obj;
                if (y84Var != null) {
                    y84Var.a.i(0.0f);
                    break;
                }
                break;
            case 9:
                ((hm4) obj).Z();
                break;
            default:
                ((a25) obj).i();
                break;
        }
    }
}
