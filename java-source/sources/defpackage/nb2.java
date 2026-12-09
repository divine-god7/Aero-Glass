package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.telephony.TelephonyManager;
import android.text.format.DateFormat;
import android.view.DisplayCutout;
import android.view.View;
import android.view.Window;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class nb2 {
    public static final WeakHashMap a = new WeakHashMap();
    public static final mb2 b = mb2.v;
    public static final float c = 2.0f;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(final int i, ih1 ih1Var, final boolean z) {
        int i2;
        ey3 ey3Var;
        pg1 pg1Var;
        Window window;
        ih1Var.e0(1652059849);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (ih1Var.g(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        final byte b3 = 1;
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            Activity activity = (Activity) ih1Var.j(rt2.a());
            if (activity == null || (window = activity.getWindow()) == null) {
                ey3Var = ih1Var.u();
                if (ey3Var != null) {
                    pg1Var = new pg1() { // from class: ib2
                        @Override // defpackage.pg1
                        public final Object f(Object obj, Object obj2) {
                            byte b4 = r3;
                            t45 t45Var = t45.a;
                            byte b5 = i;
                            boolean z2 = z;
                            ih1 ih1Var2 = (ih1) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case u42.s /* 0 */:
                                    nb2.a(e44.Z(b5 | 1), ih1Var2, z2);
                                    break;
                                default:
                                    nb2.a(e44.Z(b5 | 1), ih1Var2, z2);
                                    break;
                            }
                            return t45Var;
                        }
                    };
                    ey3Var.d = pg1Var;
                }
                return;
            }
            View view = (View) ih1Var.j(e7.f);
            Boolean valueOf = Boolean.valueOf(z);
            boolean z2 = (ih1Var.h(window) ? 1 : 0) | (ih1Var.h(view) ? 1 : 0) | ((i2 & 14) == 4 ? (byte) 1 : (byte) 0);
            Object P = ih1Var.P();
            if (z2 != 0 || P == yb0.a) {
                P = new ij1(window, view, z, b2);
                ih1Var.m0(P);
            }
            kp0.k(window, view, valueOf, (bg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3Var = ih1Var.u();
        if (ey3Var != null) {
            pg1Var = new pg1() { // from class: ib2
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    byte b4 = b3;
                    t45 t45Var = t45.a;
                    byte b5 = i;
                    boolean z22 = z;
                    ih1 ih1Var2 = (ih1) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case u42.s /* 0 */:
                            nb2.a(e44.Z(b5 | 1), ih1Var2, z22);
                            break;
                        default:
                            nb2.a(e44.Z(b5 | 1), ih1Var2, z22);
                            break;
                    }
                    return t45Var;
                }
            };
            ey3Var.d = pg1Var;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x048f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0121  */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [br2, java.lang.Object, ne0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final defpackage.f44 r32, final defpackage.bg1 r33, defpackage.g53 r34, final defpackage.fb2 r35, final java.lang.Boolean r36, boolean r37, defpackage.n74 r38, boolean r39, boolean r40, boolean r41, defpackage.ih1 r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 1276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nb2.b(f44, bg1, g53, fb2, java.lang.Boolean, boolean, n74, boolean, boolean, boolean, ih1, int, int):void");
    }

    public static String c(Context context, Boolean bool) {
        long currentTimeMillis = System.currentTimeMillis();
        context.getClass();
        return DateFormat.format(ly4.c(context, bool) ? "H:mm" : "h:mm", currentTimeMillis).toString();
    }

    public static final vy3 d(DisplayCutout displayCutout, int i, int i2, float f, Integer num) {
        vy3 f2;
        if (displayCutout != null && (f2 = f(displayCutout, i)) != null) {
            return f2;
        }
        long floatToRawIntBits = (Float.floatToRawIntBits(i / 2.0f) << 32) | (Float.floatToRawIntBits(num != null ? num.intValue() / 2.0f : Math.max(f, i2 / 2.0f)) & 4294967295L);
        return o35.g(floatToRawIntBits, floatToRawIntBits);
    }

    public static final pb2 e(Context context, ih1 ih1Var, int i, int i2) {
        Integer num;
        context.getClass();
        byte b2 = 2;
        byte b3 = 1;
        boolean z = (i2 & 2) == 0;
        Boolean bool = (Boolean) ih1Var.j(ly4.a());
        String c2 = c(context, bool);
        Object[] objArr = {context, bool};
        boolean h = ih1Var.h(context) | ih1Var.f(bool);
        Object P = ih1Var.P();
        Object obj = yb0.a;
        Integer num2 = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        Object obj2 = P;
        if (h || P == obj) {
            Object pVar = new p(context, bool, z2 ? 1 : 0, (byte) 19);
            ih1Var.m0(pVar);
            obj2 = pVar;
        }
        w83 a2 = zj6.a(c2, objArr, (pg1) obj2, ih1Var, 0);
        cy cyVar = new cy(100, false);
        Object[] objArr2 = {context};
        boolean h2 = ih1Var.h(context);
        Object P2 = ih1Var.P();
        Object obj3 = P2;
        if (h2 || P2 == obj) {
            Object x50Var = new x50(context, z3 ? 1 : 0, b2);
            ih1Var.m0(x50Var);
            obj3 = x50Var;
        }
        w83 a3 = zj6.a(cyVar, objArr2, (pg1) obj3, ih1Var, 0);
        if (z) {
            ih1Var.d0(-1339641361);
            boolean f = ih1Var.f(context);
            Object P3 = ih1Var.P();
            Object obj4 = P3;
            if (f || P3 == obj) {
                Object obj5 = (TelephonyManager) context.getSystemService(TelephonyManager.class);
                ih1Var.m0(obj5);
                obj4 = obj5;
            }
            Object obj6 = (TelephonyManager) obj4;
            Object[] objArr3 = {obj6};
            boolean h3 = ih1Var.h(obj6);
            Object P4 = ih1Var.P();
            Object obj7 = P4;
            if (h3 || P4 == obj) {
                Object ndVar = new nd(obj6, z4 ? 1 : 0, b2);
                ih1Var.m0(ndVar);
                obj7 = ndVar;
            }
            Integer num3 = (Integer) zj6.a(null, objArr3, (pg1) obj7, ih1Var, 6).getValue();
            ih1Var.q(false);
            num = num3;
        } else {
            ih1Var.d0(1420818949);
            ih1Var.q(false);
            num = null;
        }
        if (z) {
            ih1Var.d0(-1339639475);
            Object P5 = ih1Var.P();
            Object obj8 = P5;
            if (P5 == obj) {
                Object x = ux5.x(null);
                ih1Var.m0(x);
                obj8 = x;
            }
            w83 w83Var = (w83) obj8;
            boolean h4 = ih1Var.h(context);
            Object P6 = ih1Var.P();
            Object obj9 = P6;
            if (h4 || P6 == obj) {
                Object jx1Var = new jx1(context, w83Var, b3);
                ih1Var.m0(jx1Var);
                obj9 = jx1Var;
            }
            kp0.i(context, (bg1) obj9, ih1Var);
            num2 = (Integer) w83Var.getValue();
        } else {
            ih1Var.d0(1420875493);
        }
        ih1Var.q(false);
        return new pb2((String) a2.getValue(), ((cy) a3.getValue()).b(), ((cy) a3.getValue()).a(), num, num2);
    }

    public static final vy3 f(DisplayCutout displayCutout, int i) {
        Object obj;
        displayCutout.getClass();
        List<Rect> boundingRects = displayCutout.getBoundingRects();
        boundingRects.getClass();
        Iterator<T> it = boundingRects.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            Rect rect = (Rect) obj;
            if (rect.top == 0) {
                int i2 = i / 3;
                int i3 = (i * 2) / 3;
                int centerX = rect.centerX();
                if (i2 <= centerX && centerX <= i3) {
                    break;
                }
            }
        }
        if (((Rect) obj) != null) {
            return new vy3(r0.left, r0.top, r0.right, r0.bottom);
        }
        return null;
    }
}
