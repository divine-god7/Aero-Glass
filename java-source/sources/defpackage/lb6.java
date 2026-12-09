package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lb6 implements ib6, of6 {
    public final xx6 o;

    public /* synthetic */ lb6(xx6 xx6Var) {
        this.o = xx6Var;
    }

    @Override // defpackage.of6
    public /* synthetic */ void a(String str, int i, Throwable th, byte[] bArr, Map map) {
        this.o.A(str, i, th, bArr, map);
    }

    public void b(String str, String str2, String str3, int i) {
        String str4 = str == null ? "" : str;
        da6 da6Var = this.o.q;
        xx6.V(da6Var);
        da6Var.C0(str4, str2, str3 == null ? "" : str3, i, 0L);
    }

    @Override // defpackage.ib6
    public void c(String str, String str2) {
        b(str, "param_dropped_count", str2, 1);
    }
}
