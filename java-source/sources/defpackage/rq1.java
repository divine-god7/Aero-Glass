package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class rq1 implements bg1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ rq1(Object obj, int i, Object obj2, byte b) {
        this.o = b;
        this.q = obj;
        this.p = i;
        this.r = obj2;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        Object obj2 = this.r;
        int i = this.p;
        Object obj3 = this.q;
        switch (b) {
            case u42.s /* 0 */:
                bg1 bg1Var = (bg1) obj3;
                String str = (String) obj;
                str.getClass();
                ArrayList arrayList = ((c04) obj2).a;
                ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size) {
                    Object obj4 = arrayList.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        w70.g0();
                        throw null;
                    }
                    b04 b04Var = (b04) obj4;
                    if (i2 == i) {
                        String replace = str.replace('\n', ' ');
                        replace.getClass();
                        b04Var = b04.a(b04Var, replace, false, 2);
                    }
                    arrayList2.add(b04Var);
                    i2 = i4;
                }
                bg1Var.k(new c04(arrayList2));
                return t45Var;
            case 1:
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                return ((y02) obj3).i(jz1Var, new tq1(jz1Var.j(), (uq1) obj2, (jk4) null, (String) null, 28), i);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                re reVar = (re) obj3;
                il2 il2Var = (il2) obj;
                il2Var.getClass();
                il2Var.a();
                float floatValue = ((Character) ((w83) obj2).getValue()) == null ? 1.0f : ((Number) reVar.d()).floatValue();
                if (floatValue < 1.0f) {
                    float b2 = rz2.d.b(b33.x((floatValue - 0.1f) / 0.9f, 0.0f, 1.0f));
                    float intBitsToFloat = Float.intBitsToFloat((int) (il2Var.o.d() & 4294967295L)) - (i * 2);
                    float f = ((1.0f - (b2 * 1.35f)) * intBitsToFloat) + i;
                    h01.G(il2Var, o63.v(new dm3[]{new dm3(Float.valueOf(0.0f), new b80(b80.k)), new dm3(Float.valueOf(1.0f), new b80(b80.b))}, f, (intBitsToFloat * 0.35f) + f, 8), 0L, 0L, 0.0f, null, 6, 62);
                }
                return t45Var;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                y74 y74Var = (y74) obj3;
                ar3 ar3Var = (ar3) obj2;
                zq3 zq3Var = (zq3) obj;
                int h = y74Var.C.a.h();
                if (h < 0) {
                    h = 0;
                }
                if (h <= i) {
                    i = h;
                }
                int i5 = -i;
                boolean z = y74Var.D;
                int i6 = z ? 0 : i5;
                if (!z) {
                    i5 = 0;
                }
                zq3Var.o = true;
                zq3.l(zq3Var, ar3Var, i6, i5);
                zq3Var.o = false;
                return t45Var;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                l75 l75Var = (l75) obj3;
                ar3 ar3Var2 = (ar3) obj2;
                zq3 zq3Var2 = (zq3) obj;
                int i7 = l75Var.b;
                lu4 lu4Var = l75Var.a;
                p15 p15Var = l75Var.c;
                rv4 rv4Var = (rv4) l75Var.d.a();
                lu4Var.a(li3.o, ei6.a(zq3Var2, i7, p15Var, rv4Var != null ? rv4Var.a : null, false, ar3Var2.o), i, ar3Var2.p);
                zq3.k(zq3Var2, ar3Var2, 0, Math.round(-lu4Var.a.h()));
                return t45Var;
            default:
                w83 w83Var = (w83) obj2;
                Context context = (Context) obj;
                context.getClass();
                View n = ((gc5) obj3).n(context, i);
                if (n == null) {
                    n = new View(context);
                }
                w83Var.setValue(n);
                return n;
        }
    }

    public /* synthetic */ rq1(Object obj, Object obj2, int i, byte b) {
        this.o = b;
        this.q = obj;
        this.r = obj2;
        this.p = i;
    }
}
