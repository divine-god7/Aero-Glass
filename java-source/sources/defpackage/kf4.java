package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class kf4 extends w00 {
    public m04 a;
    public long b = 9205357640488583168L;

    @Override // defpackage.w00
    public final void a(float f, long j, aa aaVar) {
        Paint paint = aaVar.a;
        m04 m04Var = this.a;
        if (m04Var == null || !rh4.a(this.b, j)) {
            if (rh4.c(j)) {
                this.a = null;
                this.b = 9205357640488583168L;
                m04Var = null;
            } else {
                m04Var = this.a;
                if (m04Var == null) {
                    m04Var = new m04((byte) 24);
                    this.a = m04Var;
                }
                m04Var.p = b(j);
                this.a = m04Var;
                this.b = j;
            }
        }
        long a = kl5.a.a(paint);
        long j2 = b80.b;
        if (!g45.a(a, j2)) {
            aaVar.e(j2);
        }
        if (!x92.j(aaVar.c, m04Var != null ? (Shader) m04Var.p : null)) {
            aaVar.i(m04Var != null ? (Shader) m04Var.p : null);
        }
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        aaVar.c(f);
    }

    public abstract Shader b(long j);
}
