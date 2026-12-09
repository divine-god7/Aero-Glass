package defpackage;

import android.os.Bundle;
import java.util.HashSet;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y26 implements sm6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y26(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.sm6
    public final void a(String str, String str2, Bundle bundle, long j) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case u42.s /* 0 */:
                lx5 lx5Var = (lx5) obj;
                if (((HashSet) lx5Var.p).contains(str2)) {
                    Bundle bundle2 = new Bundle();
                    v52 v52Var = e06.a;
                    String d = gs6.d(str2, li6.d, li6.a);
                    if (d != null) {
                        str2 = d;
                    }
                    bundle2.putString("events", str2);
                    ((c23) lx5Var.q).w(2, bundle2);
                    break;
                }
                break;
            default:
                if (str != null && !e06.a.contains(str2)) {
                    Bundle bundle3 = new Bundle();
                    bundle3.putString("name", str2);
                    bundle3.putLong("timestampInMillis", j);
                    bundle3.putBundle("params", bundle);
                    ((c23) ((k44) obj).o).w(3, bundle3);
                    break;
                }
                break;
        }
    }
}
