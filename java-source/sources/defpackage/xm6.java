package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.inputmethodservice.InputMethodService;
import android.os.Build;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class xm6 {
    public static final void a(final w95 w95Var, final i35 i35Var, final g53 g53Var, final gv0 gv0Var, ih1 ih1Var, final int i) {
        final g53 g53Var2;
        i35 i35Var2;
        w95 w95Var2;
        boolean booleanValue;
        ih1Var.e0(-156679250);
        int i2 = i | (ih1Var.d(w95Var == null ? -1 : w95Var.ordinal()) ? 4 : 2) | (ih1Var.h(i35Var) ? 32 : 16) | (ih1Var.f(gv0Var) ? 2048 : 1024);
        if (ih1Var.U(i2 & 1, (i2 & 1171) != 1170)) {
            if (w95Var == null) {
                ih1Var.d0(998064467);
                ih1Var.q(false);
                booleanValue = true;
            } else {
                ih1Var.d0(-244897931);
                booleanValue = ((Boolean) ih1Var.j(zy3.a)).booleanValue();
                ih1Var.q(false);
            }
            if (booleanValue) {
                ey3 u = ih1Var.u();
                if (u != null) {
                    final byte b = 0;
                    u.d = new pg1(w95Var, i35Var, g53Var, gv0Var, i, b) { // from class: x95
                        public final /* synthetic */ byte o;
                        public final /* synthetic */ w95 p;
                        public final /* synthetic */ i35 q;
                        public final /* synthetic */ g53 r;
                        public final /* synthetic */ gv0 s;

                        {
                            this.o = b;
                        }

                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b2 = this.o;
                            t45 t45Var = t45.a;
                            switch (b2) {
                                case u42.s /* 0 */:
                                    ((Integer) obj2).getClass();
                                    int Z = e44.Z(385);
                                    xm6.a(this.p, this.q, this.r, this.s, (ih1) obj, Z);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int Z2 = e44.Z(385);
                                    xm6.a(this.p, this.q, this.r, this.s, (ih1) obj, Z2);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    return;
                }
                return;
            }
            i35Var2 = i35Var;
            w95Var2 = w95Var;
            float b2 = ((tu0) ih1Var.j(qc0.h)).b();
            Resources resources = (Resources) ih1Var.j(e7.c);
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object P = ih1Var.P();
            Object obj = yb0.a;
            if (z || P == obj) {
                w95Var2.getClass();
                int ordinal = w95Var2.ordinal();
                Iterable R = ordinal != 10 ? ordinal != 11 ? s31.o : w70.R(2131165337, 2131165338, 2131165339, 2131165340, 2131165341, 2131165342) : w70.R(2131165331, 2131165332, 2131165333, 2131165334, 2131165335, 2131165336);
                ArrayList arrayList = new ArrayList(w70.s(R, 10));
                Iterator it = R.iterator();
                while (it.hasNext()) {
                    Drawable drawable = resources.getDrawable(((Number) it.next()).intValue(), null);
                    drawable.getClass();
                    arrayList.add(new z8(((BitmapDrawable) drawable).getBitmap()));
                }
                ih1Var.m0(arrayList);
                P = arrayList;
            }
            List list = (List) P;
            boolean f = (i3 == 4) | ih1Var.f(i35Var2);
            Object P2 = ih1Var.P();
            if (f || P2 == obj) {
                int hashCode = i35Var2.hashCode();
                int i4 = hashCode >> 31;
                int i5 = ~hashCode;
                tl5 tl5Var = new tl5();
                tl5Var.p = hashCode;
                tl5Var.q = i4;
                tl5Var.r = 0;
                tl5Var.s = 0;
                tl5Var.t = i5;
                tl5Var.u = (hashCode << 10) ^ (i4 >>> 4);
                if ((hashCode | i4 | i5) == 0) {
                    kp.q("Initial state must have at least one non-zero element.");
                    return;
                }
                for (int i6 = 0; i6 < 64; i6++) {
                    tl5Var.c();
                }
                P2 = new xh4(w95Var2, b2, tl5Var, list);
                ih1Var.m0(P2);
            }
            xh4 xh4Var = (xh4) P2;
            boolean f2 = (i3 == 4) | ih1Var.f(i35Var2);
            Object P3 = ih1Var.P();
            if (f2 || P3 == obj) {
                P3 = new rm3(0L);
                ih1Var.m0(P3);
            }
            rm3 rm3Var = (rm3) P3;
            Object P4 = ih1Var.P();
            if (P4 == obj) {
                P4 = ux5.x(new qc3(0L));
                ih1Var.m0(P4);
            }
            w83 w83Var = (w83) P4;
            boolean h = ih1Var.h(xh4Var) | ih1Var.f(rm3Var);
            Object P5 = ih1Var.P();
            if (h || P5 == obj) {
                P5 = new y95(xh4Var, rm3Var, null);
                ih1Var.m0(P5);
            }
            kp0.n((pg1) P5, ih1Var, xh4Var);
            boolean h2 = ih1Var.h(xh4Var);
            Object P6 = ih1Var.P();
            if (h2 || P6 == obj) {
                P6 = new le4((Object) xh4Var, (Object) w83Var, (byte) 12);
                ih1Var.m0(P6);
            }
            g53Var2 = g53Var;
            g53 F = d7.F(g53Var2, (bg1) P6);
            boolean f3 = ih1Var.f(rm3Var) | ih1Var.h(xh4Var) | ((i2 & 7168) == 2048);
            Object P7 = ih1Var.P();
            if (f3 || P7 == obj) {
                Object neVar = new ne((Object) xh4Var, (Object) gv0Var, (Object) rm3Var, (Object) w83Var, (byte) 18);
                ih1Var.m0(neVar);
                P7 = neVar;
            }
            n63.b(F, (bg1) P7, ih1Var, 0);
        } else {
            g53Var2 = g53Var;
            i35Var2 = i35Var;
            w95Var2 = w95Var;
            ih1Var.X();
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            final byte b3 = 1;
            final w95 w95Var3 = w95Var2;
            final i35 i35Var3 = i35Var2;
            u2.d = new pg1(w95Var3, i35Var3, g53Var2, gv0Var, i, b3) { // from class: x95
                public final /* synthetic */ byte o;
                public final /* synthetic */ w95 p;
                public final /* synthetic */ i35 q;
                public final /* synthetic */ g53 r;
                public final /* synthetic */ gv0 s;

                {
                    this.o = b3;
                }

                @Override // defpackage.pg1
                public final Object f(Object obj2, Object obj22) {
                    byte b22 = this.o;
                    t45 t45Var = t45.a;
                    switch (b22) {
                        case u42.s /* 0 */:
                            ((Integer) obj22).getClass();
                            int Z = e44.Z(385);
                            xm6.a(this.p, this.q, this.r, this.s, (ih1) obj2, Z);
                            break;
                        default:
                            ((Integer) obj22).getClass();
                            int Z2 = e44.Z(385);
                            xm6.a(this.p, this.q, this.r, this.s, (ih1) obj2, Z2);
                            break;
                    }
                    return t45Var;
                }
            };
        }
    }

    public static final lv0 b(View view) {
        Context context = view.getContext();
        Context context2 = context;
        while (context2 instanceof ContextWrapper) {
            if ((context2 instanceof Activity) || (context2 instanceof InputMethodService) || (context2 instanceof Application)) {
                break;
            }
            ContextWrapper contextWrapper = (ContextWrapper) context2;
            if (contextWrapper.getBaseContext() == null) {
                break;
            }
            context2 = contextWrapper.getBaseContext();
        }
        context2 = null;
        if (context2 == null) {
            Configuration configuration = context.getResources().getConfiguration();
            xu0 h = kp0.h(context);
            long a = or4.a(configuration.screenWidthDp, configuration.screenHeightDp);
            long t0 = h.t0(a);
            return new lv0((((int) Float.intBitsToFloat((int) (t0 & 4294967295L))) & 4294967295L) | (((int) Float.intBitsToFloat((int) (t0 >> 32))) << 32), a);
        }
        sf5.a.getClass();
        rf5 rf5Var = rf5.a;
        tf5 tf5Var = rf5.b;
        tf5Var.getClass();
        ContextWrapper contextWrapper2 = (ContextWrapper) context2;
        int i = Build.VERSION.SDK_INT;
        qf5 a2 = (i >= 34 ? vu0.p : i >= 30 ? rz.p : t57.D).a(contextWrapper2, tf5Var.b);
        long height = (4294967295L & a2.a().height()) | (a2.a().width() << 32);
        return new lv0(height, kp0.h(context2).A(x92.j0(height)));
    }

    public static final w95 c(d20 d20Var) {
        int ordinal = d20Var.ordinal();
        if (ordinal == 0) {
            return w95.z;
        }
        switch (ordinal) {
            case 5:
                return w95.y;
            case 6:
                return w95.p;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return w95.u;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return w95.w;
            case 9:
                return w95.t;
            case 10:
                return w95.o;
            case 11:
                return w95.x;
            case w17.c /* 12 */:
                return w95.v;
            case 13:
                return w95.r;
            case 14:
                return w95.q;
            case ho4.e /* 15 */:
                return w95.s;
            default:
                return null;
        }
    }
}
