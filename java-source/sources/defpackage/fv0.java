package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class fv0 {
    public static final iz3 m = new iz3("[^A-Za-z0-9._-]");
    public final Context a;
    public final m04 b;
    public volatile bv0 c;
    public final m93 d = new m93();
    public final gr4 e = new gr4(new cv0(this, 0));
    public final cv0 f = new cv0(this, 1);
    public final kn4 g;
    public final ay3 h;
    public final kn4 i;
    public final ay3 j;
    public final kn4 k;
    public final ay3 l;

    public fv0(Context context, m04 m04Var) {
        this.a = context;
        this.b = m04Var;
        kn4 f = o35.f(Boolean.FALSE);
        this.g = f;
        this.h = or4.e(f);
        kn4 f2 = o35.f(null);
        this.i = f2;
        this.j = or4.e(f2);
        kn4 f3 = o35.f(null);
        this.k = f3;
        this.l = or4.e(f3);
        context.registerComponentCallbacks(new dv0(this, (byte) 0));
    }

    public static Bitmap a(z8 z8Var) {
        Bitmap copy = u42.h(z8Var).copy(Bitmap.Config.ARGB_8888, false);
        if (copy == null) {
            return null;
        }
        float min = Math.min(1.0f, 2048.0f / Math.max(copy.getWidth(), copy.getHeight()));
        if (min == 1.0f) {
            return copy;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(copy, b33.W(copy.getWidth() * min), b33.W(copy.getHeight() * min), true);
        createScaledBitmap.getClass();
        return createScaledBitmap;
    }
}
