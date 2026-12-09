package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class sh1 implements Cloneable {
    public final uh1 o;
    public uh1 p;

    public sh1(uh1 uh1Var) {
        this.o = uh1Var;
        if (uh1Var.g()) {
            kp.q("Default instance must be immutable.");
            throw null;
        }
        this.p = uh1Var.i();
    }

    public static void a(Iterable iterable, List list) {
        Charset charset = k92.a;
        if (!(iterable instanceof jp2)) {
            if (iterable instanceof hv3) {
                list.addAll((Collection) iterable);
                return;
            }
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(((Collection) iterable).size() + list.size());
            }
            int size = list.size();
            for (Object obj : iterable) {
                if (obj == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    kp.t(str);
                    return;
                }
                list.add(obj);
            }
            return;
        }
        List n = ((jp2) iterable).n();
        jp2 jp2Var = (jp2) list;
        int size3 = list.size();
        for (Object obj2 : n) {
            if (obj2 == null) {
                String str2 = "Element at index " + (jp2Var.size() - size3) + " is null.";
                for (int size4 = jp2Var.size() - 1; size4 >= size3; size4--) {
                    jp2Var.remove(size4);
                }
                kp.t(str2);
                return;
            }
            if (obj2 instanceof i20) {
                jp2Var.k();
            } else if (obj2 instanceof byte[]) {
                byte[] bArr = (byte[]) obj2;
                i20.e(bArr, 0, bArr.length);
                jp2Var.k();
            } else {
                jp2Var.add((String) obj2);
            }
        }
    }

    public final uh1 b() {
        uh1 c = c();
        c.getClass();
        if (uh1.f(c, true)) {
            return c;
        }
        throw new p45();
    }

    public final uh1 c() {
        boolean g = this.p.g();
        uh1 uh1Var = this.p;
        if (!g) {
            return uh1Var;
        }
        uh1Var.getClass();
        rw3 rw3Var = rw3.c;
        rw3Var.getClass();
        rw3Var.a(uh1Var.getClass()).d(uh1Var);
        uh1Var.h();
        return this.p;
    }

    public final Object clone() {
        sh1 sh1Var = (sh1) this.o.c(5);
        sh1Var.p = c();
        return sh1Var;
    }

    public final void d() {
        if (this.p.g()) {
            return;
        }
        uh1 i = this.o.i();
        uh1 uh1Var = this.p;
        rw3 rw3Var = rw3.c;
        rw3Var.getClass();
        rw3Var.a(i.getClass()).c(i, uh1Var);
        this.p = i;
    }
}
