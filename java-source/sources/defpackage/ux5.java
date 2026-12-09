package defpackage;

import android.R;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Paint;
import android.text.Layout;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class ux5 {
    public static qk6 a;
    public static final ab0 b = new ab0(208977057, false, new db0(23));
    public static final wu0 c = new wu0(1.0f, 1.0f);
    public static final bc5 d = new bc5(0.31006f, 0.31616f);
    public static final bc5 e = new bc5(0.34567f, 0.3585f);
    public static final bc5 f = new bc5(0.32168f, 0.33767f);
    public static final bc5 g = new bc5(0.31271f, 0.32902f);
    public static final float[] h = {0.964212f, 1.0f, 0.825188f};
    public static final za6 i = new za6(21);
    public static final Object j = new Object();

    public static g53 A(g53 g53Var, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return z(g53Var, f2, f3);
    }

    public static final Object B(Object obj) {
        return obj instanceof t90 ? u42.n(((t90) obj).a) : obj;
    }

    public static final Object C(Object[] objArr, zf1 zf1Var, ih1 ih1Var, int i2) {
        return D(Arrays.copyOf(objArr, objArr.length), o35.e, zf1Var, ih1Var, ((i2 << 6) & 7168) | 384);
    }

    public static final Object D(Object[] objArr, m64 m64Var, zf1 zf1Var, ih1 ih1Var, int i2) {
        Object[] objArr2;
        m64 m64Var2;
        final Object obj;
        Object f2;
        long j2 = ih1Var.T;
        or4.i(36);
        final String l = Long.toString(j2, 36);
        l.getClass();
        m64Var.getClass();
        final w54 w54Var = (w54) ih1Var.j(y54.a);
        Object P = ih1Var.P();
        Object obj2 = yb0.a;
        if (P == obj2) {
            Object b2 = (w54Var == null || (f2 = w54Var.f(l)) == null) ? null : m64Var.b(f2);
            if (b2 == null) {
                b2 = zf1Var.a();
            }
            objArr2 = objArr;
            m64Var2 = m64Var;
            Object s54Var = new s54(m64Var2, w54Var, l, b2, objArr2);
            ih1Var.m0(s54Var);
            P = s54Var;
        } else {
            objArr2 = objArr;
            m64Var2 = m64Var;
        }
        final s54 s54Var2 = (s54) P;
        Object obj3 = Arrays.equals(objArr2, s54Var2.s) ? s54Var2.r : null;
        if (obj3 == null) {
            obj3 = zf1Var.a();
        }
        boolean h2 = ih1Var.h(s54Var2) | ((((i2 & 112) ^ 48) > 32 && ih1Var.h(m64Var2)) || (i2 & 48) == 32) | ih1Var.h(w54Var) | ih1Var.f(l) | ih1Var.h(obj3) | ih1Var.h(objArr2);
        Object P2 = ih1Var.P();
        if (h2 || P2 == obj2) {
            final Object[] objArr3 = objArr2;
            obj = obj3;
            final m64 m64Var3 = m64Var2;
            Object obj4 = new zf1() { // from class: yz3
                @Override // defpackage.zf1
                public final Object a() {
                    boolean z;
                    s54 s54Var3 = s54.this;
                    w54 w54Var2 = s54Var3.p;
                    w54 w54Var3 = w54Var;
                    boolean z2 = true;
                    if (w54Var2 != w54Var3) {
                        s54Var3.p = w54Var3;
                        z = true;
                    } else {
                        z = false;
                    }
                    String str = s54Var3.q;
                    String str2 = l;
                    if (x92.j(str, str2)) {
                        z2 = z;
                    } else {
                        s54Var3.q = str2;
                    }
                    s54Var3.o = m64Var3;
                    s54Var3.r = obj;
                    s54Var3.s = objArr3;
                    v54 v54Var = s54Var3.t;
                    if (v54Var != null && z2) {
                        ((sk) v54Var).F();
                        s54Var3.t = null;
                        s54Var3.b();
                    }
                    return t45.a;
                }
            };
            ih1Var.m0(obj4);
            P2 = obj4;
        } else {
            obj = obj3;
        }
        kp0.t((zf1) P2, ih1Var);
        return obj;
    }

    public static final Object E(Object[] objArr, m64 m64Var, zf1 zf1Var, ih1 ih1Var, int i2) {
        return D(Arrays.copyOf(objArr, objArr.length), m64Var, zf1Var, ih1Var, ((i2 << 3) & 7168) | 384);
    }

    public static final w83 F(Object obj, ih1 ih1Var) {
        Object P = ih1Var.P();
        if (P == yb0.a) {
            P = x(obj);
            ih1Var.m0(P);
        }
        w83 w83Var = (w83) P;
        w83Var.setValue(obj);
        return w83Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object G(java.io.File r4, defpackage.bg1 r5, defpackage.pe0 r6) {
        /*
            boolean r0 = r6 instanceof defpackage.o71
            if (r0 == 0) goto L13
            r0 = r6
            o71 r0 = (defpackage.o71) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            o71 r0 = new o71
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.s
            int r1 = r0.t
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            java.io.File r4 = r0.r
            defpackage.u42.R(r6)     // Catch: java.io.IOException -> L27
            return r6
        L27:
            r5 = move-exception
            goto L41
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r4)
            r4 = 0
            return r4
        L30:
            defpackage.u42.R(r6)
            r0.r = r4     // Catch: java.io.IOException -> L27
            r0.t = r2     // Catch: java.io.IOException -> L27
            java.lang.Object r4 = r5.k(r0)     // Catch: java.io.IOException -> L27
            bi0 r5 = defpackage.bi0.o
            if (r4 != r5) goto L40
            return r5
        L40:
            return r4
        L41:
            boolean r6 = r5 instanceof defpackage.fi0
            if (r6 == 0) goto L46
            throw r5
        L46:
            java.io.IOException r4 = defpackage.sw6.a(r4, r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ux5.G(java.io.File, bg1, pe0):java.lang.Object");
    }

    public static final g53 H(g53 g53Var, q84 q84Var, li3 li3Var, mj3 mj3Var, boolean z, u91 u91Var, u73 u73Var, s00 s00Var) {
        li3 li3Var2 = li3.o;
        d53 d53Var = d53.a;
        return g53Var.f(li3Var == li3Var2 ? d7.g(d53Var, g22.c) : d7.g(d53Var, g22.b)).f(new e84(s00Var, u91Var, u73Var, li3Var, mj3Var, q84Var, z, false));
    }

    public static Set I(Object obj) {
        Set singleton = Collections.singleton(obj);
        singleton.getClass();
        return singleton;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String J(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final n63 K(float f2, float f3, long j2) {
        if (f2 <= 0.0f) {
            return new oi3(o35.i(0L, j2));
        }
        ha a2 = ka.a();
        a2.h(f2, 0.0f);
        int i2 = (int) (j2 >> 32);
        a2.g(Float.intBitsToFloat(i2) - f2, 0.0f);
        n(a2, Float.intBitsToFloat(i2) - f2, f2, f2, f3, 4.71238898038469d);
        int i3 = (int) (j2 & 4294967295L);
        a2.g(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3) - f2);
        n(a2, Float.intBitsToFloat(i2) - f2, Float.intBitsToFloat(i3) - f2, f2, f3, 0.0d);
        a2.g(f2, Float.intBitsToFloat(i3));
        n(a2, f2, Float.intBitsToFloat(i3) - f2, f2, f3, 1.5707963267948966d);
        a2.g(0.0f, f2);
        n(a2, f2, f2, f2, f3, 3.141592653589793d);
        a2.d();
        return new ni3(a2);
    }

    public static final int L(ph phVar) {
        phVar.getClass();
        switch (phVar.ordinal()) {
            case u42.s /* 0 */:
                return 2131755434;
            case 1:
                return 2131755432;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return 2131755442;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return 2131755435;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return 2131755441;
            case 5:
                return 2131755439;
            case 6:
                return 2131755436;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return 2131755440;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return 2131755431;
            default:
                kp.r();
                return 0;
        }
    }

    public static final pf4 M(xn1 xn1Var) {
        xn1Var.getClass();
        if (xn1Var instanceof wn1) {
            return q44.a(((wn1) xn1Var).a);
        }
        if (xn1Var instanceof vn1) {
            vn1 vn1Var = (vn1) xn1Var;
            return new qe0(vn1Var.a, vn1Var.b);
        }
        if (xn1Var.equals(un1.a)) {
            return q44.a;
        }
        kp.r();
        return null;
    }

    public static final void a(g53 g53Var, h4 h4Var, final ab0 ab0Var, ih1 ih1Var, final int i2, final int i3) {
        int i4;
        ih1Var.e0(380139498);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (ih1Var.f(g53Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= ih1Var.f(h4Var) ? 32 : 16;
        }
        int i7 = i4 | 384;
        if ((i2 & 3072) == 0) {
            i7 |= ih1Var.h(ab0Var) ? 2048 : 1024;
        }
        byte b2 = 0;
        if (ih1Var.U(i7 & 1, (i7 & 1171) != 1170)) {
            if (i5 != 0) {
                g53Var = d53.a;
            }
            if (i6 != 0) {
                h4Var = g70.p;
            }
            i33 c2 = wz.c(h4Var, false);
            boolean f2 = ih1Var.f(c2) | ((i7 & 7168) == 2048);
            Object P = ih1Var.P();
            if (f2 || P == yb0.a) {
                P = new c00(c2, ab0Var, b2);
                ih1Var.m0(P);
            }
            c(g53Var, (pg1) P, ih1Var, i7 & 14);
        } else {
            ih1Var.X();
        }
        final g53 g53Var2 = g53Var;
        final h4 h4Var2 = h4Var;
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new pg1() { // from class: d00
                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ux5.a(g53.this, h4Var2, ab0Var, (ih1) obj, e44.Z(i2 | 1), i3);
                    return t45.a;
                }
            };
        }
    }

    public static final void b(nn2 nn2Var, Object obj, int i2, Object obj2, ih1 ih1Var, int i3) {
        ih1Var.e0(1439843069);
        int i4 = (ih1Var.f(nn2Var) ? 4 : 2) | i3 | (ih1Var.f(obj) ? 32 : 16) | (ih1Var.d(i2) ? 256 : 128) | (ih1Var.f(obj2) ? 2048 : 1024);
        if (ih1Var.U(i4 & 1, (i4 & 1171) != 1170)) {
            ((t54) obj).b(obj2, d7.I(980966366, new f40(i2, nn2Var, obj2), ih1Var), ih1Var, 48);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4(nn2Var, obj, i2, obj2, i3);
        }
    }

    public static final void c(g53 g53Var, pg1 pg1Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-1298353104);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.f(g53Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.h(pg1Var) ? 32 : 16;
        }
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            Object P = ih1Var.P();
            if (P == yb0.a) {
                P = new gp4(o63.w);
                ih1Var.m0(P);
            }
            d((gp4) P, g53Var, pg1Var, ih1Var, (i3 << 3) & 1008);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new f40((Object) g53Var, (Object) pg1Var, i2, (byte) 6);
        }
    }

    public static final void d(gp4 gp4Var, g53 g53Var, pg1 pg1Var, ih1 ih1Var, int i2) {
        int i3;
        ih1Var.e0(-511989831);
        if ((i2 & 6) == 0) {
            i3 = (ih1Var.h(gp4Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= ih1Var.f(g53Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= ih1Var.h(pg1Var) ? 256 : 128;
        }
        byte b2 = 0;
        if (ih1Var.U(i3 & 1, (i3 & 147) != 146)) {
            int hashCode = Long.hashCode(ih1Var.T);
            gh1 S = kp0.S(ih1Var);
            g53 U = w70.U(ih1Var, g53Var);
            to3 l = ih1Var.l();
            ih1Var.g0();
            if (ih1Var.S) {
                ih1Var.k(gl2.g0);
            } else {
                ih1Var.p0();
            }
            lo4.d(gp4Var.c, ih1Var, gp4Var);
            lo4.d(gp4Var.d, ih1Var, S);
            lo4.d(gp4Var.e, ih1Var, pg1Var);
            sb0.d.getClass();
            lo4.d(c53.s, ih1Var, l);
            lo4.c(ih1Var);
            lo4.d(c53.r, ih1Var, U);
            lo4.d(c53.u, ih1Var, Integer.valueOf(hashCode));
            ih1Var.q(true);
            if (ih1Var.E()) {
                ih1Var.d0(-1259187287);
                ih1Var.q(false);
            } else {
                ih1Var.d0(-1259245908);
                boolean h2 = ih1Var.h(gp4Var);
                Object P = ih1Var.P();
                if (h2 || P == yb0.a) {
                    P = new cp4(gp4Var, b2);
                    ih1Var.m0(P);
                }
                kp0.t((zf1) P, ih1Var);
                ih1Var.q(false);
            }
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new p4((byte) 7, i2, (Object) gp4Var, (Object) g53Var, (Object) pg1Var);
        }
    }

    public static final void e(m2 m2Var, ya4 ya4Var) {
        ta4 ta4Var = ya4Var.d;
        q83 q83Var = ta4Var.o;
        Object g2 = ta4Var.o.g(db4.x);
        if (g2 == null) {
            g2 = null;
        }
        t34 t34Var = (t34) g2;
        if (d7.s(ya4Var)) {
            if (t34Var != null && t34Var.a == 8) {
                return;
            }
            Object g3 = q83Var.g(sa4.y);
            if (g3 == null) {
                g3 = null;
            }
            r1 r1Var = (r1) g3;
            if (r1Var != null) {
                m2Var.a(new f2(null, R.id.accessibilityActionPageUp, r1Var.a, null));
            }
            Object g4 = q83Var.g(sa4.A);
            if (g4 == null) {
                g4 = null;
            }
            r1 r1Var2 = (r1) g4;
            if (r1Var2 != null) {
                m2Var.a(new f2(null, R.id.accessibilityActionPageDown, r1Var2.a, null));
            }
            Object g5 = q83Var.g(sa4.z);
            if (g5 == null) {
                g5 = null;
            }
            r1 r1Var3 = (r1) g5;
            if (r1Var3 != null) {
                m2Var.a(new f2(null, R.id.accessibilityActionPageLeft, r1Var3.a, null));
            }
            Object g6 = q83Var.g(sa4.B);
            if (g6 == null) {
                g6 = null;
            }
            r1 r1Var4 = (r1) g6;
            if (r1Var4 != null) {
                m2Var.a(new f2(null, R.id.accessibilityActionPageRight, r1Var4.a, null));
            }
        }
    }

    public static hd4 f(hd4 hd4Var) {
        s13 s13Var = hd4Var.o;
        s13Var.b();
        return s13Var.w > 0 ? hd4Var : hd4.p;
    }

    public static void g(Object obj, String str) {
        if (obj != null) {
            return;
        }
        kp.t(str);
    }

    public static void h(int i2, int i3, int i4) {
        if (i2 < 0 || i3 > i4) {
            StringBuilder s = ru3.s("fromIndex: ", i2, ", toIndex: ", i3, ", size: ");
            s.append(i4);
            throw new IndexOutOfBoundsException(s.toString());
        }
        if (i2 <= i3) {
            return;
        }
        kp.q(ru3.i(i2, i3, "fromIndex: ", " > toIndex: "));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static String i(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "kotlin.Double.Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "kotlin.Int";
                }
                return null;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "kotlin.Cloneable";
                }
                return null;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "kotlin.Annotation";
                }
                return null;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "kotlin.Comparable";
                }
                return null;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "kotlin.collections.Map";
                }
                return null;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "kotlin.collections.Set";
                }
                return null;
            case -1325958191:
                if (str.equals("double")) {
                    return "kotlin.Double";
                }
                return null;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "kotlin.Byte.Companion";
                }
                return null;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "kotlin.CharSequence";
                }
                return null;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "kotlin.collections.Collection";
                }
                return null;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "kotlin.Float";
                }
                return null;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "kotlin.Short";
                }
                return null;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "kotlin.Char.Companion";
                }
                return null;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "kotlin.Long.Companion";
                }
                return null;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "kotlin.collections.Map.Entry";
                }
                return null;
            case 104431:
                if (str.equals("int")) {
                    return "kotlin.Int";
                }
                return null;
            case 3039496:
                if (str.equals("byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 3052374:
                if (str.equals("char")) {
                    return "kotlin.Char";
                }
                return null;
            case 3327612:
                if (str.equals("long")) {
                    return "kotlin.Long";
                }
                return null;
            case 64711720:
                if (str.equals("boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "kotlin.collections.List";
                }
                return null;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "kotlin.Short.Companion";
                }
                return null;
            case 97526364:
                if (str.equals("float")) {
                    return "kotlin.Float";
                }
                return null;
            case 109413500:
                if (str.equals("short")) {
                    return "kotlin.Short";
                }
                return null;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "kotlin.Char";
                }
                return null;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "kotlin.Enum.Companion";
                }
                return null;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "kotlin.Boolean";
                }
                return null;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "kotlin.Byte";
                }
                return null;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "kotlin.Enum";
                }
                return null;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "kotlin.Long";
                }
                return null;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "kotlin.Float.Companion";
                }
                return null;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "kotlin.collections.Iterator";
                }
                return null;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "kotlin.collections.ListIterator";
                }
                return null;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "kotlin.String.Companion";
                }
                return null;
            case 761287205:
                if (str.equals("java.lang.Double")) {
                    return "kotlin.Double";
                }
                return null;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "kotlin.Number";
                }
                return null;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "kotlin.Any";
                }
                return null;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "kotlin.String";
                }
                return null;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "kotlin.collections.Iterable";
                }
                return null;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "kotlin.Boolean.Companion";
                }
                return null;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "kotlin.Throwable";
                }
                return null;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "kotlin.Int.Companion";
                }
                return null;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.jvm.functions.Function10")) {
                            return "kotlin.Function10";
                        }
                        return null;
                    case -1811142715:
                        if (str.equals("kotlin.jvm.functions.Function11")) {
                            return "kotlin.Function11";
                        }
                        return null;
                    case -1811142714:
                        if (str.equals("kotlin.jvm.functions.Function12")) {
                            return "kotlin.Function12";
                        }
                        return null;
                    case -1811142713:
                        if (str.equals("kotlin.jvm.functions.Function13")) {
                            return "kotlin.Function13";
                        }
                        return null;
                    case -1811142712:
                        if (str.equals("kotlin.jvm.functions.Function14")) {
                            return "kotlin.Function14";
                        }
                        return null;
                    case -1811142711:
                        if (str.equals("kotlin.jvm.functions.Function15")) {
                            return "kotlin.Function15";
                        }
                        return null;
                    case -1811142710:
                        if (str.equals("kotlin.jvm.functions.Function16")) {
                            return "kotlin.Function16";
                        }
                        return null;
                    case -1811142709:
                        if (str.equals("kotlin.jvm.functions.Function17")) {
                            return "kotlin.Function17";
                        }
                        return null;
                    case -1811142708:
                        if (str.equals("kotlin.jvm.functions.Function18")) {
                            return "kotlin.Function18";
                        }
                        return null;
                    case -1811142707:
                        if (str.equals("kotlin.jvm.functions.Function19")) {
                            return "kotlin.Function19";
                        }
                        return null;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.jvm.functions.Function20")) {
                                    return "kotlin.Function20";
                                }
                                return null;
                            case -1811142684:
                                if (str.equals("kotlin.jvm.functions.Function21")) {
                                    return "kotlin.Function21";
                                }
                                return null;
                            case -1811142683:
                                if (str.equals("kotlin.jvm.functions.Function22")) {
                                    return "kotlin.Function22";
                                }
                                return null;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("kotlin.jvm.functions.Function0")) {
                                            return "kotlin.Function0";
                                        }
                                        return null;
                                    case 80123372:
                                        if (str.equals("kotlin.jvm.functions.Function1")) {
                                            return "kotlin.Function1";
                                        }
                                        return null;
                                    case 80123373:
                                        if (str.equals("kotlin.jvm.functions.Function2")) {
                                            return "kotlin.Function2";
                                        }
                                        return null;
                                    case 80123374:
                                        if (str.equals("kotlin.jvm.functions.Function3")) {
                                            return "kotlin.Function3";
                                        }
                                        return null;
                                    case 80123375:
                                        if (str.equals("kotlin.jvm.functions.Function4")) {
                                            return "kotlin.Function4";
                                        }
                                        return null;
                                    case 80123376:
                                        if (str.equals("kotlin.jvm.functions.Function5")) {
                                            return "kotlin.Function5";
                                        }
                                        return null;
                                    case 80123377:
                                        if (str.equals("kotlin.jvm.functions.Function6")) {
                                            return "kotlin.Function6";
                                        }
                                        return null;
                                    case 80123378:
                                        if (str.equals("kotlin.jvm.functions.Function7")) {
                                            return "kotlin.Function7";
                                        }
                                        return null;
                                    case 80123379:
                                        if (str.equals("kotlin.jvm.functions.Function8")) {
                                            return "kotlin.Function8";
                                        }
                                        return null;
                                    case 80123380:
                                        if (str.equals("kotlin.jvm.functions.Function9")) {
                                            return "kotlin.Function9";
                                        }
                                        return null;
                                    default:
                                        return null;
                                }
                        }
                }
        }
    }

    public static final int j(i54 i54Var, String str) {
        i54Var.getClass();
        int columnCount = i54Var.getColumnCount();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= columnCount) {
                i3 = -1;
                break;
            }
            if (str.equals(i54Var.getColumnName(i3))) {
                break;
            }
            i3++;
        }
        if (i3 >= 0) {
            return i3;
        }
        String str2 = "`" + str + '`';
        int columnCount2 = i54Var.getColumnCount();
        while (true) {
            if (i2 >= columnCount2) {
                i2 = -1;
                break;
            }
            if (str2.equals(i54Var.getColumnName(i2))) {
                break;
            }
            i2++;
        }
        if (i2 >= 0) {
            return i2;
        }
        return -1;
    }

    public static w83 k() {
        return new tm3(t45.a, c53.y);
    }

    public static final nh0 l(float f2, float f3, long j2) {
        float b2 = rh4.b(j2) / 2.0f;
        float x = b33.x(f2, 0.0f, b2);
        if (x <= 0.0f) {
            return new nh0(0.0f, 2.0f);
        }
        float x2 = b33.x(f3, 0.0f, Math.min(1.0f, (b2 / x) - 1.0f));
        return new nh0((1.0f + x2) * x, ((2.78f * x2) + 2.0f) - ((0.35f * x2) * x2));
    }

    public static final lg m(lg lgVar) {
        lg c2 = lgVar.c();
        int b2 = c2.b();
        for (int i2 = 0; i2 < b2; i2++) {
            c2.e(lgVar.a(i2), i2);
        }
        return c2;
    }

    public static final void n(ha haVar, float f2, float f3, float f4, float f5, double d2) {
        for (int i2 = 1; i2 < 25; i2++) {
            double d3 = ((i2 * 1.5707963267948966d) / 24.0d) + d2;
            double cos = Math.cos(d3);
            double sin = Math.sin(d3);
            double d4 = 2.0d / f5;
            haVar.g((((float) Math.signum(cos)) * f4 * ((float) Math.pow(Math.abs(cos), d4))) + f2, (((float) Math.signum(sin)) * f4 * ((float) Math.pow(Math.abs(sin), d4))) + f3);
        }
    }

    public static final float o(xn1 xn1Var, long j2, il2 il2Var) {
        xn1Var.getClass();
        if (xn1Var instanceof wn1) {
            return b33.x(il2Var.D(((wn1) xn1Var).a), 0.0f, rh4.b(j2) / 2.0f);
        }
        if (xn1Var instanceof vn1) {
            vn1 vn1Var = (vn1) xn1Var;
            return l(il2Var.D(vn1Var.a), vn1Var.b, j2).a;
        }
        if (xn1Var.equals(un1.a)) {
            return rh4.b(j2) / 2.0f;
        }
        kp.r();
        return 0.0f;
    }

    public static c85 p(Class cls) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (!Modifier.isPublic(declaredConstructor.getModifiers())) {
                throw new RuntimeException("Cannot create an instance of " + cls);
            }
            try {
                Object newInstance = declaredConstructor.newInstance(null);
                newInstance.getClass();
                return (c85) newInstance;
            } catch (IllegalAccessException e2) {
                k64.c("Cannot create an instance of ", cls, e2);
                return null;
            } catch (InstantiationException e3) {
                k64.c("Cannot create an instance of ", cls, e3);
                return null;
            }
        } catch (NoSuchMethodException e4) {
            k64.c("Cannot create an instance of ", cls, e4);
            return null;
        }
    }

    public static final File q(Context context, String str) {
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(str));
    }

    public static final String r(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    public static Application s(Context context) {
        if (context instanceof Application) {
            return (Application) context;
        }
        Context context2 = context;
        while (context2 instanceof ContextWrapper) {
            context2 = ((ContextWrapper) context2).getBaseContext();
            if (context2 instanceof Application) {
                return (Application) context2;
            }
        }
        kp.e(context, "Could not find an Application in the given context: ");
        return null;
    }

    public static final float t(Layout layout, int i2, Paint paint) {
        float lineLeft = layout.getLineLeft(i2);
        ThreadLocal threadLocal = sv4.a;
        if (layout.getEllipsisCount(i2) <= 0 || layout.getParagraphDirection(i2) != 1 || lineLeft >= 0.0f) {
            return 0.0f;
        }
        float measureText = paint.measureText("…") + (layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)) - lineLeft);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment == null ? -1 : g62.a[paragraphAlignment.ordinal()]) == 1) {
            return ru3.b(layout.getWidth(), measureText, 2.0f, Math.abs(lineLeft));
        }
        return (layout.getWidth() - measureText) + Math.abs(lineLeft);
    }

    public static final float u(Layout layout, int i2, Paint paint) {
        float width;
        float width2;
        ThreadLocal threadLocal = sv4.a;
        if (layout.getEllipsisCount(i2) <= 0) {
            return 0.0f;
        }
        if (layout.getParagraphDirection(i2) != -1 || layout.getWidth() >= layout.getLineRight(i2)) {
            return 0.0f;
        }
        float measureText = paint.measureText("…") + (layout.getLineRight(i2) - layout.getPrimaryHorizontal(layout.getEllipsisStart(i2) + layout.getLineStart(i2)));
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i2);
        if ((paragraphAlignment != null ? g62.a[paragraphAlignment.ordinal()] : -1) == 1) {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = (layout.getWidth() - measureText) / 2.0f;
        } else {
            width = layout.getWidth() - layout.getLineRight(i2);
            width2 = layout.getWidth() - measureText;
        }
        return width - width2;
    }

    public static final int v(il3 il3Var) {
        return (int) (il3Var.e == li3.o ? il3Var.i() & 4294967295L : il3Var.i() >> 32);
    }

    public static final f44 w(pg1 pg1Var, bg1 bg1Var) {
        y yVar = new y(pg1Var, (byte) 6);
        o35.l(1, bg1Var);
        return new f44(yVar, bg1Var, (byte) 15);
    }

    public static tm3 x(Object obj) {
        return new tm3(obj, o63.y);
    }

    public static final g53 y(g53 g53Var, bg1 bg1Var) {
        return g53Var.f(new vc3(bg1Var, true));
    }

    public static final g53 z(g53 g53Var, float f2, float f3) {
        return g53Var.f(new sc3(f2, f3));
    }
}
