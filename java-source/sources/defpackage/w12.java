package defpackage;

import android.os.Trace;
import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class w12 extends rq4 implements pg1 {
    public final /* synthetic */ la5 s;
    public final /* synthetic */ vj3 t;
    public final /* synthetic */ long u;
    public final /* synthetic */ float v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w12(la5 la5Var, vj3 vj3Var, long j, float f, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = la5Var;
        this.t = vj3Var;
        this.u = j;
        this.v = f;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((w12) r((ne0) obj2, (ai0) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        return new w12(this.s, this.t, this.u, this.v, ne0Var);
    }

    @Override // defpackage.ax
    public final Object t(Object obj) {
        u42.R(obj);
        try {
            zd2 zd2Var = this.s.g;
            vj3 vj3Var = this.t;
            long j = this.u;
            float f = this.v;
            zd2Var.getClass();
            Trace.beginSection("WallpaperLoader.load");
            try {
                return zd2Var.b(vj3Var, j, f);
            } finally {
                Trace.endSection();
            }
        } catch (IOException | IllegalStateException unused) {
            return null;
        }
    }
}
