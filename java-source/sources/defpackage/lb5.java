package defpackage;

import android.graphics.BitmapShader;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class lb5 {
    public final List a;
    public final long b;
    public final d13 c;
    public final z8 d;
    public final float e;
    public final float f;
    public final BitmapShader[] g;
    public BitmapShader h;

    public lb5(List list, long j, d13 d13Var, z8 z8Var) {
        list.getClass();
        d13Var.getClass();
        this.a = list;
        this.b = j;
        this.c = d13Var;
        this.d = z8Var;
        if (list.size() != ui1.a.size()) {
            kp.q("one texture per blur level is required");
            throw null;
        }
        List<z8> list2 = list;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            for (z8 z8Var2 : list2) {
                if (z8Var2.a.getWidth() != ((z8) this.a.get(0)).a.getWidth() || z8Var2.a.getHeight() != ((z8) this.a.get(0)).a.getHeight()) {
                    kp.q("every blur level must have the same size");
                    throw null;
                }
            }
        }
        this.e = ((z8) this.a.get(0)).a.getWidth() / ((int) (this.b >> 32));
        this.f = this.d != null ? r2.a.getWidth() / ((int) (this.b >> 32)) : 1.0f;
        this.g = new BitmapShader[this.a.size()];
    }
}
