package defpackage;

import android.graphics.Bitmap;
import java.io.IOException;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class ha5 implements zf1 {
    public final /* synthetic */ la5 o;
    public final /* synthetic */ z52 p;
    public final /* synthetic */ o95 q;
    public final /* synthetic */ kb5 r;
    public final /* synthetic */ boolean s;

    public /* synthetic */ ha5(la5 la5Var, z52 z52Var, o95 o95Var, kb5 kb5Var, boolean z) {
        this.o = la5Var;
        this.p = z52Var;
        this.q = o95Var;
        this.r = kb5Var;
        this.s = z;
    }

    @Override // defpackage.zf1
    public final Object a() {
        pa5 h;
        z95 z95Var = z95.p;
        z52 z52Var = this.p;
        o95 o95Var = this.q;
        la5 la5Var = this.o;
        if (!la5Var.c.q()) {
            return new ma5(z95.o);
        }
        try {
            Bitmap l = av6.l(z52Var.a(), ik4.d(((b92) la5Var.d.a()).a), false, o95Var, 4);
            Bitmap a = o95Var.d.a(l);
            if (a != l) {
                l.recycle();
            }
            try {
                try {
                    String I = la5Var.a.I(a);
                    kb5 kb5Var = kb5.r;
                    kb5 kb5Var2 = this.r;
                    ab5 ab5Var = ab5.a;
                    if (kb5Var2 == kb5Var) {
                        h = la5Var.f(I, ab5Var, a, true);
                    } else {
                        if (this.s && kb5Var2 == kb5.p) {
                            la5Var.d(I);
                        }
                        h = la5Var.h(I, ab5Var, a, kb5Var2);
                    }
                    a.recycle();
                    return h;
                } catch (IOException unused) {
                    ma5 ma5Var = new ma5(z95.q);
                    a.recycle();
                    return ma5Var;
                }
            } catch (Throwable th) {
                a.recycle();
                throw th;
            }
        } catch (IOException unused2) {
            return new ma5(z95Var);
        } catch (SecurityException unused3) {
            return new ma5(z95Var);
        }
    }
}
