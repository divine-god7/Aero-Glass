package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final /* synthetic */ class hc5 implements bg1 {
    public final /* synthetic */ byte o;

    public /* synthetic */ hc5(byte b) {
        this.o = b;
    }

    @Override // defpackage.bg1
    public final Object k(Object obj) {
        byte b = this.o;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                Throwable th = (Throwable) obj;
                th.getClass();
                return th.getCause();
            case 1:
                Context context = (Context) obj;
                context.getClass();
                ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
                if (contextWrapper != null) {
                    return contextWrapper.getBaseContext();
                }
                return null;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                Context context2 = (Context) obj;
                context2.getClass();
                return new FrameLayout(context2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                fc5 fc5Var = (fc5) obj;
                fc5Var.getClass();
                return fc5Var.a;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ic5 ic5Var = (ic5) obj;
                ic5Var.getClass();
                return ic5Var.b;
            case 5:
                vg4 vg4Var = (vg4) obj;
                vg4Var.getClass();
                if (!(vg4Var instanceof tg4)) {
                    if (!(vg4Var instanceof ug4)) {
                        g24.c();
                        return null;
                    }
                    String lowerCase = ((ug4) vg4Var).a.name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    return "t|".concat(lowerCase);
                }
                tg4 tg4Var = (tg4) vg4Var;
                String str = tg4Var.a;
                String str2 = tg4Var.b;
                String valueOf = String.valueOf(tg4Var.c);
                String str3 = tg4Var.d;
                if (str3 == null) {
                    str3 = "";
                }
                return v70.A0(w70.R("a", str, str2, valueOf, str3, so4.o(tg4Var.e, '\n', ' ')), "|", null, null, null, 62);
            case 6:
                sf5 sf5Var = (sf5) obj;
                sf5Var.getClass();
                return sf5Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                ((hb4) obj).getClass();
                return t45Var;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return t45Var;
            case 9:
                ((hb4) obj).getClass();
                return t45Var;
            case 10:
                k61 k61Var = (k61) obj;
                k61Var.getClass();
                return k61Var.b;
            case 11:
                ((k61) obj).getClass();
                return Boolean.valueOf(!r9.d);
            case w17.c /* 12 */:
                mi5 mi5Var = (mi5) obj;
                mi5Var.getClass();
                s52 s52Var = mi5Var.b;
                ArrayList arrayList = new ArrayList(w70.s(s52Var, 10));
                Iterator<E> it = s52Var.iterator();
                while (it.hasNext()) {
                    arrayList.add(((dr3) it.next()).a);
                }
                return arrayList;
            default:
                jz1 jz1Var = (jz1) obj;
                jz1Var.getClass();
                return jz1Var.u(jz1Var.a.size(), jz1Var.j());
        }
    }
}
