package defpackage;

import android.content.Context;
import com.google.android.datatransport.cct.CctBackendFactory;
import java.util.HashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k43 {
    public final c23 a;
    public final ki0 b;
    public final HashMap c;

    public k43(Context context, ki0 ki0Var) {
        c23 c23Var = new c23((Object) context, (byte) 14);
        this.c = new HashMap();
        this.a = c23Var;
        this.b = ki0Var;
    }

    public final synchronized e25 a(String str) {
        if (this.c.containsKey(str)) {
            return (e25) this.c.get(str);
        }
        CctBackendFactory k = this.a.k(str);
        if (k == null) {
            return null;
        }
        ki0 ki0Var = this.b;
        e25 create = k.create(new lu((Context) ki0Var.p, (d70) ki0Var.q, (d70) ki0Var.r, str));
        this.c.put(str, create);
        return create;
    }
}
