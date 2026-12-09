package defpackage;

import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bh6 {
    public static final pa a = new pa(1022);

    public static void a(Status status, Object obj, ms4 ms4Var) {
        if (status.o <= 0) {
            ms4Var.a.m(obj);
        } else {
            ms4Var.a(status.q != null ? new s14(status) : new ih(status));
        }
    }
}
