package defpackage;

import android.graphics.Paint;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class j42 extends rq4 implements pg1 {
    public final /* synthetic */ k42 s;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;
    public final /* synthetic */ int v;
    public final /* synthetic */ n42 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j42(k42 k42Var, String str, String str2, int i, n42 n42Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = k42Var;
        this.t = str;
        this.u = str2;
        this.v = i;
        this.w = n42Var;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((j42) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new j42(this.s, this.t, this.u, this.v, this.w, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        k42 k42Var = this.s;
        t32 b = k42Var.b.b(this.t);
        if (b == null) {
            return null;
        }
        Drawable a = b.a(k42Var.c, this.u);
        if (a == null) {
            return null;
        }
        Paint paint = f42.a;
        return f42.b(a, this.v, this.w, true);
    }
}
