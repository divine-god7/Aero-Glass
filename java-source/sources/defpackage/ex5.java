package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ex5 {
    public final ArrayList a = new ArrayList();
    public final /* synthetic */ byte b;

    public ex5(byte b) {
        this.b = b;
    }

    public static gw5 c(m40 m40Var, ArrayList arrayList) {
        wy5 wy5Var = wy5.p;
        je6.b("FN", 2, arrayList);
        iw5 d = ((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(0));
        iw5 d2 = ((lx5) m40Var.q).d(m40Var, (iw5) arrayList.get(1));
        if (!(d2 instanceof yq5)) {
            kp.q(nt4.c("FN requires an ArrayValue of parameter names found ", d2.getClass().getCanonicalName()));
            return null;
        }
        List p = ((yq5) d2).p();
        List arrayList2 = new ArrayList();
        if (arrayList.size() > 2) {
            arrayList2 = arrayList.subList(2, arrayList.size());
        }
        return new gw5(d.a(), (ArrayList) p, arrayList2, m40Var);
    }

    public static boolean d(iw5 iw5Var, iw5 iw5Var2) {
        if (iw5Var instanceof fv5) {
            iw5Var = new ww5(iw5Var.a());
        }
        if (iw5Var2 instanceof fv5) {
            iw5Var2 = new ww5(iw5Var2.a());
        }
        if ((iw5Var instanceof ww5) && (iw5Var2 instanceof ww5)) {
            return ((ww5) iw5Var).o.compareTo(((ww5) iw5Var2).o) < 0;
        }
        double doubleValue = iw5Var.i().doubleValue();
        double doubleValue2 = iw5Var2.i().doubleValue();
        return (Double.isNaN(doubleValue) || Double.isNaN(doubleValue2) || (doubleValue == 0.0d && doubleValue2 == 0.0d) || ((doubleValue == 0.0d && doubleValue2 == 0.0d) || Double.compare(doubleValue, doubleValue2) >= 0)) ? false : true;
    }

    public static iw5 e(ly5 ly5Var, iw5 iw5Var, iw5 iw5Var2) {
        if (iw5Var instanceof Iterable) {
            return g(ly5Var, ((Iterable) iw5Var).iterator(), iw5Var2);
        }
        kp.q("Non-iterable type in for...of loop.");
        return null;
    }

    public static boolean f(iw5 iw5Var, iw5 iw5Var2) {
        if (iw5Var.getClass().equals(iw5Var2.getClass())) {
            if ((iw5Var instanceof zw5) || (iw5Var instanceof ew5)) {
                return true;
            }
            return iw5Var instanceof ys5 ? (Double.isNaN(iw5Var.i().doubleValue()) || Double.isNaN(iw5Var2.i().doubleValue()) || iw5Var.i().doubleValue() != iw5Var2.i().doubleValue()) ? false : true : iw5Var instanceof ww5 ? iw5Var.a().equals(iw5Var2.a()) : iw5Var instanceof or5 ? iw5Var.d().equals(iw5Var2.d()) : iw5Var == iw5Var2;
        }
        if (((iw5Var instanceof zw5) || (iw5Var instanceof ew5)) && ((iw5Var2 instanceof zw5) || (iw5Var2 instanceof ew5))) {
            return true;
        }
        boolean z = iw5Var instanceof ys5;
        if (z && (iw5Var2 instanceof ww5)) {
            return f(iw5Var, new ys5(iw5Var2.i()));
        }
        boolean z2 = iw5Var instanceof ww5;
        if (z2 && (iw5Var2 instanceof ys5)) {
            return f(new ys5(iw5Var.i()), iw5Var2);
        }
        if (iw5Var instanceof or5) {
            return f(new ys5(iw5Var.i()), iw5Var2);
        }
        if (iw5Var2 instanceof or5) {
            return f(iw5Var, new ys5(iw5Var2.i()));
        }
        if ((z2 || z) && (iw5Var2 instanceof fv5)) {
            return f(iw5Var, new ww5(iw5Var2.a()));
        }
        if ((iw5Var instanceof fv5) && ((iw5Var2 instanceof ww5) || (iw5Var2 instanceof ys5))) {
            return f(new ww5(iw5Var.a()), iw5Var2);
        }
        return false;
    }

    public static iw5 g(ly5 ly5Var, Iterator it, iw5 iw5Var) {
        if (it != null) {
            while (it.hasNext()) {
                iw5 l = ly5Var.b((iw5) it.next()).l((yq5) iw5Var);
                if (l instanceof hs5) {
                    hs5 hs5Var = (hs5) l;
                    String str = hs5Var.p;
                    if ("break".equals(str)) {
                        return iw5.f;
                    }
                    if ("return".equals(str)) {
                        return hs5Var;
                    }
                }
            }
        }
        return iw5.f;
    }

    public static boolean h(iw5 iw5Var, iw5 iw5Var2) {
        if (iw5Var instanceof fv5) {
            iw5Var = new ww5(iw5Var.a());
        }
        if (iw5Var2 instanceof fv5) {
            iw5Var2 = new ww5(iw5Var2.a());
        }
        return (((iw5Var instanceof ww5) && (iw5Var2 instanceof ww5)) || !(Double.isNaN(iw5Var.i().doubleValue()) || Double.isNaN(iw5Var2.i().doubleValue()))) && !d(iw5Var2, iw5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0bc8  */
    /* JADX WARN: Removed duplicated region for block: B:507:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v100, types: [iw5] */
    /* JADX WARN: Type inference failed for: r10v103, types: [iw5] */
    /* JADX WARN: Type inference failed for: r10v315 */
    /* JADX WARN: Type inference failed for: r10v320 */
    /* JADX WARN: Type inference failed for: r10v340, types: [yq5] */
    /* JADX WARN: Type inference failed for: r10v347, types: [bw5] */
    /* JADX WARN: Type inference failed for: r10v383 */
    /* JADX WARN: Type inference failed for: r10v384 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, m40] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.iw5 a(java.lang.String r11, defpackage.m40 r12, java.util.ArrayList r13) {
        /*
            Method dump skipped, instructions count: 3834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex5.a(java.lang.String, m40, java.util.ArrayList):iw5");
    }

    public final void b(String str) {
        if (!this.a.contains(je6.e(str))) {
            throw new IllegalArgumentException("Command not supported");
        }
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
    }
}
