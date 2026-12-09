package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class c6 implements Runnable {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        h83 h83Var = n6.Z0;
        synchronized (h83Var) {
            try {
                int i = Build.VERSION.SDK_INT;
                Object[] objArr = h83Var.a;
                int i2 = h83Var.b;
                Object[] objArr2 = 0;
                if (i < 30) {
                    for (int i3 = 0; i3 < i2; i3++) {
                        final n6 n6Var = (n6) objArr[i3];
                        boolean showLayoutBounds = n6Var.getShowLayoutBounds();
                        Class cls = n6.W0;
                        n6Var.setShowLayoutBounds(o35.K());
                        if (showLayoutBounds != n6Var.getShowLayoutBounds()) {
                            final Object[] objArr3 = objArr2 == true ? 1 : 0;
                            n6Var.post(new Runnable() { // from class: d6
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b = objArr3;
                                    n6 n6Var2 = n6Var;
                                    switch (b) {
                                        case u42.s /* 0 */:
                                            n6.m(n6Var2.getRoot());
                                            break;
                                        default:
                                            n6.m(n6Var2.getRoot());
                                            break;
                                    }
                                }
                            });
                        }
                    }
                } else {
                    for (int i4 = 0; i4 < i2; i4++) {
                        final n6 n6Var2 = (n6) objArr[i4];
                        final byte b = 1;
                        n6Var2.post(new Runnable() { // from class: d6
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                n6 n6Var22 = n6Var2;
                                switch (b2) {
                                    case u42.s /* 0 */:
                                        n6.m(n6Var22.getRoot());
                                        break;
                                    default:
                                        n6.m(n6Var22.getRoot());
                                        break;
                                }
                            }
                        });
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
