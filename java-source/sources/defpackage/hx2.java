package defpackage;

import android.graphics.Bitmap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hx2 implements zf1 {
    public final /* synthetic */ byte o = 1;
    public final /* synthetic */ boolean p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ hx2(tl3 tl3Var, boolean z, pm3 pm3Var, w83 w83Var) {
        this.q = tl3Var;
        this.p = z;
        this.r = pm3Var;
        this.s = w83Var;
    }

    @Override // defpackage.zf1
    public final Object a() {
        pa5 h;
        s52 s52Var;
        Object obj;
        byte b = this.o;
        Object obj2 = this.s;
        Object obj3 = this.r;
        boolean z = this.p;
        Object obj4 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                bg1 bg1Var = (bg1) obj4;
                cz2 cz2Var = (cz2) obj3;
                sz2 sz2Var = (sz2) obj2;
                if (z) {
                    bg1Var.k(cz2.a(cz2Var, null, 0.0f, null, 0.0f, false, 0.0f, v70.E0(cz2Var.g, sz2Var), null, null, ld4.N(sz2Var, cz2Var.j), 1471));
                } else {
                    cz2Var.getClass();
                    List list = cz2Var.g;
                    if (!list.contains(sz2Var) && cz2Var.c() < 4) {
                        bg1Var.k(cz2.a(cz2Var, null, 0.0f, null, 0.0f, false, 0.0f, v70.G0(list, sz2Var), null, null, null, 1983));
                    }
                }
                return t45.a;
            case 1:
                la5 la5Var = (la5) obj4;
                d20 d20Var = (d20) obj3;
                kb5 kb5Var = (kb5) obj2;
                if (!la5Var.c.q()) {
                    return new ma5(z95.o);
                }
                Bitmap b2 = d20Var.b(ik4.d(((b92) la5Var.d.a()).a), la5Var.f);
                try {
                    if (kb5Var == kb5.r) {
                        h = la5Var.f(d20Var.a(), new za5(d20Var), b2, true);
                    } else {
                        if (z && kb5Var == kb5.p) {
                            la5Var.d(d20Var.a());
                        }
                        h = la5Var.h(d20Var.a(), new za5(d20Var), b2, kb5Var);
                    }
                    b2.recycle();
                    return h;
                } catch (Throwable th) {
                    b2.recycle();
                    throw th;
                }
            default:
                tl3 tl3Var = (tl3) obj4;
                pm3 pm3Var = (pm3) obj3;
                lm4 lm4Var = li5.a;
                mi5 mi5Var = (mi5) v70.x0(tl3Var.o(), (s52) ((w83) obj2).getValue());
                Long l = null;
                if (mi5Var != null && (s52Var = mi5Var.b) != null) {
                    Iterator<E> it = s52Var.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (w55.f(((dr3) obj).a)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    dr3 dr3Var = (dr3) obj;
                    if (dr3Var != null) {
                        l = Long.valueOf(dr3Var.a.getId());
                    }
                }
                return new dm3(l, Boolean.valueOf(z && !tl3Var.k.b() && pm3Var.h() == 0.0f));
        }
    }

    public /* synthetic */ hx2(la5 la5Var, d20 d20Var, kb5 kb5Var, boolean z) {
        this.q = la5Var;
        this.r = d20Var;
        this.s = kb5Var;
        this.p = z;
    }

    public /* synthetic */ hx2(boolean z, bg1 bg1Var, cz2 cz2Var, sz2 sz2Var) {
        this.p = z;
        this.q = bg1Var;
        this.r = cz2Var;
        this.s = sz2Var;
    }
}
