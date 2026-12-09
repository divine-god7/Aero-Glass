package defpackage;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class er2 {
    public final boolean b;
    public final n13 d;
    public int e;
    public boolean f;
    public boolean g;
    public final ArrayList h;
    public rq2 i;
    public final kn4 j;
    public m04 a = new m04((byte) 5);
    public sk c = new sk((byte) 7);

    public er2(br2 br2Var, boolean z) {
        this.b = z;
        br2Var.getClass();
        n13 n13Var = new n13();
        n13Var.o = new WeakReference(br2Var);
        this.d = n13Var;
        this.h = new ArrayList();
        rq2 rq2Var = rq2.p;
        this.i = rq2Var;
        this.j = o35.f(rq2Var);
    }

    public final void a(ar2 ar2Var) {
        zq2 up2Var;
        dr2 dr2Var;
        br2 br2Var;
        ar2Var.getClass();
        c("addObserver");
        rq2 rq2Var = this.i;
        rq2 rq2Var2 = rq2.o;
        if (rq2Var != rq2Var2) {
            rq2Var2 = rq2.p;
        }
        dr2 dr2Var2 = new dr2();
        dr2Var2.a = rq2Var2;
        HashMap hashMap = lr2.a;
        boolean z = ar2Var instanceof zq2;
        boolean z2 = ar2Var instanceof eq0;
        if (z && z2) {
            up2Var = new gq0((eq0) ar2Var, (zq2) ar2Var);
        } else if (z2) {
            up2Var = new gq0((eq0) ar2Var, null);
        } else if (z) {
            up2Var = (zq2) ar2Var;
        } else {
            Class<?> cls = ar2Var.getClass();
            if (lr2.b(cls) == 2) {
                Object obj = lr2.b.get(cls);
                obj.getClass();
                List list = (List) obj;
                if (list.size() == 1) {
                    lr2.a((Constructor) list.get(0), ar2Var);
                    throw null;
                }
                int size = list.size();
                oh1[] oh1VarArr = new oh1[size];
                if (size > 0) {
                    lr2.a((Constructor) list.get(0), ar2Var);
                    throw null;
                }
                up2Var = new dc0(oh1VarArr);
            } else {
                up2Var = new up2(ar2Var);
            }
        }
        dr2Var2.b = up2Var;
        sk skVar = this.c;
        skVar.getClass();
        q83 q83Var = (q83) skVar.o;
        h61 h61Var = (h61) q83Var.g(ar2Var);
        if (h61Var != null) {
            dr2Var = h61Var.p;
        } else {
            h61 h61Var2 = new h61(ar2Var, dr2Var2);
            q83Var.m(ar2Var, h61Var2);
            h61 h61Var3 = (h61) skVar.q;
            if (h61Var3 == null) {
                skVar.p = h61Var2;
                skVar.q = h61Var2;
            } else {
                h61Var3.q = h61Var2;
                h61Var2.r = h61Var3;
                skVar.q = h61Var2;
            }
            dr2Var = null;
        }
        if (dr2Var == null && (br2Var = (br2) ((WeakReference) this.d.o).get()) != null) {
            boolean z3 = this.e != 0 || this.f;
            rq2 b = b(ar2Var);
            this.e++;
            while (dr2Var2.a.compareTo(b) < 0) {
                sk skVar2 = this.c;
                skVar2.getClass();
                if (!((q83) skVar2.o).c(ar2Var)) {
                    break;
                }
                rq2 rq2Var3 = dr2Var2.a;
                ArrayList arrayList = this.h;
                arrayList.add(rq2Var3);
                oq2 oq2Var = qq2.Companion;
                rq2 rq2Var4 = dr2Var2.a;
                oq2Var.getClass();
                rq2Var4.getClass();
                int ordinal = rq2Var4.ordinal();
                qq2 qq2Var = ordinal != 1 ? ordinal != 2 ? ordinal != 3 ? null : qq2.ON_RESUME : qq2.ON_START : qq2.ON_CREATE;
                if (qq2Var == null) {
                    kp.s(dr2Var2.a, "no event up from ");
                    return;
                } else {
                    dr2Var2.a(br2Var, qq2Var);
                    a80.n0(arrayList);
                    b = b(ar2Var);
                }
            }
            if (!z3) {
                g();
            }
            this.e--;
        }
    }

    public final rq2 b(ar2 ar2Var) {
        sk skVar = this.c;
        skVar.getClass();
        ar2Var.getClass();
        h61 h61Var = (h61) ((q83) skVar.o).g(ar2Var);
        h61 h61Var2 = h61Var != null ? h61Var.r : null;
        rq2 rq2Var = h61Var2 != null ? h61Var2.p.a : null;
        ArrayList arrayList = this.h;
        rq2 rq2Var2 = arrayList.isEmpty() ? null : (rq2) arrayList.get(arrayList.size() - 1);
        rq2 rq2Var3 = this.i;
        if (rq2Var == null || rq2Var.compareTo(rq2Var3) >= 0) {
            rq2Var = rq2Var3;
        }
        return (rq2Var2 == null || rq2Var2.compareTo(rq2Var) >= 0) ? rq2Var : rq2Var2;
    }

    public final void c(String str) {
        if (this.b) {
            ip.e().getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(ru3.o("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void d(qq2 qq2Var) {
        qq2Var.getClass();
        c("handleLifecycleEvent");
        e(qq2Var.a());
    }

    public final void e(rq2 rq2Var) {
        if (this.i == rq2Var) {
            return;
        }
        br2 br2Var = (br2) ((WeakReference) this.d.o).get();
        rq2 rq2Var2 = this.i;
        rq2 rq2Var3 = rq2.p;
        rq2 rq2Var4 = rq2.o;
        if (rq2Var2 == rq2Var3 && rq2Var == rq2Var4) {
            throw new IllegalStateException(("State must be at least '" + rq2.q + "' to be moved to '" + rq2Var + "' in component " + br2Var).toString());
        }
        if (rq2Var2 == rq2Var4 && rq2Var2 != rq2Var) {
            throw new IllegalStateException(("State is '" + rq2Var4 + "' and cannot be moved to `" + rq2Var + "` in component " + br2Var).toString());
        }
        this.i = rq2Var;
        if (this.f || this.e != 0) {
            this.g = true;
            return;
        }
        this.f = true;
        g();
        this.f = false;
        if (this.i == rq2Var4) {
            this.c = new sk((byte) 7);
        }
    }

    public final void f(ar2 ar2Var) {
        ar2Var.getClass();
        c("removeObserver");
        sk skVar = this.c;
        skVar.getClass();
        h61 h61Var = (h61) ((q83) skVar.o).k(ar2Var);
        if (h61Var == null) {
            return;
        }
        h61 h61Var2 = h61Var.r;
        h61 h61Var3 = h61Var.q;
        if (h61Var2 == null) {
            skVar.p = h61Var3;
        } else {
            h61Var2.q = h61Var3;
        }
        h61 h61Var4 = h61Var.q;
        if (h61Var4 == null) {
            skVar.q = h61Var2;
        } else {
            h61Var4.r = h61Var2;
        }
        h61Var.s = true;
    }

    public final void g() {
        Object obj = ((WeakReference) this.d.o).get();
        if (obj == null) {
            kp.w("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        br2 br2Var = (br2) obj;
        while (true) {
            sk skVar = this.c;
            if (((q83) skVar.o).e == 0) {
                break;
            }
            h61 h61Var = (h61) skVar.p;
            if (h61Var == null) {
                kp.g("Collection is empty.");
                return;
            }
            rq2 rq2Var = h61Var.p.a;
            h61 h61Var2 = (h61) skVar.q;
            if (h61Var2 == null) {
                kp.g("Collection is empty.");
                return;
            }
            rq2 rq2Var2 = h61Var2.p.a;
            if (rq2Var == rq2Var2 && this.i == rq2Var2) {
                break;
            }
            this.g = false;
            rq2 rq2Var3 = this.i;
            if (h61Var == null) {
                kp.g("Collection is empty.");
                return;
            }
            if (rq2Var3.compareTo(rq2Var) < 0) {
                sk skVar2 = this.c;
                ow1 ow1Var = new ow1(this, br2Var, (byte) 15);
                skVar2.getClass();
                for (h61 h61Var3 = (h61) skVar2.q; h61Var3 != null; h61Var3 = h61Var3.r) {
                    if (!h61Var3.s) {
                        ow1Var.k(h61Var3);
                    }
                }
            }
            h61 h61Var4 = (h61) this.c.q;
            if (!this.g && h61Var4 != null && this.i.compareTo(h61Var4.p.a) > 0) {
                sk skVar3 = this.c;
                v4 v4Var = new v4(this, br2Var, (byte) 7);
                skVar3.getClass();
                for (h61 h61Var5 = (h61) skVar3.p; h61Var5 != null; h61Var5 = h61Var5.q) {
                    if (!h61Var5.s) {
                        v4Var.k(h61Var5);
                    }
                }
            }
        }
        this.g = false;
        this.j.j(this.i);
    }
}
