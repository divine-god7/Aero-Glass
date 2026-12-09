package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class t85 {
    public static final gr4 a = new gr4(new sr3((byte) 22));
    public static final gr4 b = new gr4(new sr3((byte) 23));

    public static final void a(s85 s85Var, u85 u85Var, ih1 ih1Var, int i) {
        s85 s85Var2;
        s85Var.getClass();
        u85Var.getClass();
        ih1Var.e0(1218948885);
        int i2 = (ih1Var.f(s85Var) ? 4 : 2) | i | (ih1Var.d(u85Var.ordinal()) ? 32 : 16);
        if (ih1Var.U(i2 & 1, (i2 & 19) != 18)) {
            Context context = (Context) ih1Var.j(e7.b);
            boolean z = u85Var != u85.o || s85Var.e();
            Boolean valueOf = Boolean.valueOf(z);
            boolean g = ih1Var.g(z) | ih1Var.h(context) | ((i2 & 14) == 4);
            Object P = ih1Var.P();
            if (g || P == yb0.a) {
                s85Var2 = s85Var;
                mg0 mg0Var = new mg0(z, (Object) context, (Object) s85Var2, (ne0) null, (byte) 8);
                ih1Var.m0(mg0Var);
                P = mg0Var;
            } else {
                s85Var2 = s85Var;
            }
            kp0.o(s85Var2, valueOf, (pg1) P, ih1Var);
        } else {
            s85Var2 = s85Var;
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new dm2(s85Var2, u85Var, i, (byte) 19);
        }
    }

    public static final Executor b() {
        Object value = a.getValue();
        value.getClass();
        return (Executor) value;
    }

    public static final c5 c(a95 a95Var) {
        String str;
        String str2;
        if (a95Var.equals(z85.a)) {
            s13 s13Var = new s13();
            s13Var.put("action", "open");
            return new c5("volume_panel", s13Var.b());
        }
        if (a95Var instanceof y85) {
            int ordinal = ((y85) a95Var).a.ordinal();
            if (ordinal == 0) {
                str2 = "button";
            } else if (ordinal == 1) {
                str2 = "outside";
            } else if (ordinal == 2) {
                str2 = "back";
            } else {
                if (ordinal != 3) {
                    g24.c();
                    return null;
                }
                str2 = "away";
            }
            s13 s13Var2 = new s13();
            s13Var2.put("action", "close");
            s13Var2.put("reason", str2);
            return new c5("volume_panel", s13Var2.b());
        }
        if (!(a95Var instanceof x85)) {
            g24.c();
            return null;
        }
        int ordinal2 = ((x85) a95Var).a.ordinal();
        if (ordinal2 == 0) {
            str = "media";
        } else if (ordinal2 == 1) {
            str = "ring";
        } else if (ordinal2 == 2) {
            str = "notification";
        } else {
            if (ordinal2 != 3) {
                g24.c();
                return null;
            }
            str = "alarm";
        }
        Map singletonMap = Collections.singletonMap("kind", str);
        singletonMap.getClass();
        return new c5("volume_change", singletonMap);
    }
}
