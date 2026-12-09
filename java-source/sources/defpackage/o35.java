package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class o35 {
    public static final m04 b;
    public static final m04 c;
    public static final m04 d;
    public static final m04 f;
    public static final m04 g;
    public static final ab0 a = new ab0(641200809, false, new eb0(0));
    public static final f44 e = new f44(new eb0(18), new tf2((byte) 22), 15);
    public static final k64 h = new k64((byte) 4);
    public static final k64 i = new k64((byte) 5);

    static {
        byte b2 = 23;
        b = new m04("NULL", b2);
        c = new m04("UNINITIALIZED", b2);
        d = new m04("DONE", b2);
        byte b3 = 23;
        f = new m04("NONE", b3);
        g = new m04("PENDING", b3);
    }

    public static void A(boolean z) {
        if (!z) {
            throw new IllegalStateException();
        }
    }

    public static final w83 B(ha1 ha1Var, Object obj, ih1 ih1Var, int i2, int i3) {
        p31 p31Var = p31.o;
        boolean h2 = ih1Var.h(p31Var) | ih1Var.h(ha1Var);
        Object P = ih1Var.P();
        if (h2 || P == yb0.a) {
            P = new qo0(p31Var, ha1Var, (ne0) null);
            ih1Var.m0(P);
        }
        return or4.Q(obj, ha1Var, p31Var, (pg1) P, ih1Var, ((i2 >> 3) & 14) | (i2 & 896));
    }

    public static final w83 C(in4 in4Var, ih1 ih1Var) {
        return B(in4Var, in4Var.getValue(), ih1Var, 0, 0);
    }

    public static gg D(gg ggVar, float f2, float f3, int i2) {
        if ((i2 & 1) != 0) {
            f2 = ((Number) ggVar.p.getValue()).floatValue();
        }
        if ((i2 & 2) != 0) {
            f3 = ((hg) ggVar.q).a;
        }
        return new gg(ggVar.o, Float.valueOf(f2), new hg(f3), ggVar.r, ggVar.s, ggVar.t);
    }

    public static final nb1 E(c44 c44Var, String[] strArr, bg1 bg1Var) {
        ne0 ne0Var;
        dm3 dm3Var;
        ka2 d2 = c44Var.d();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        x92.f0(d2.a);
        h35 h35Var = d2.b;
        h35Var.getClass();
        strArr2.getClass();
        hd4 hd4Var = new hd4();
        byte b2 = 0;
        for (String str : strArr2) {
            LinkedHashMap linkedHashMap = h35Var.c;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) linkedHashMap.get(lowerCase);
            if (set != null) {
                hd4Var.addAll(set);
            } else {
                hd4Var.add(str);
            }
        }
        String[] strArr3 = (String[]) ux5.f(hd4Var).toArray(new String[0]);
        int length = strArr3.length;
        int[] iArr = new int[length];
        int i2 = 0;
        while (true) {
            ne0Var = null;
            if (i2 >= length) {
                dm3Var = new dm3(strArr3, iArr);
                break;
            }
            String str2 = strArr3[i2];
            LinkedHashMap linkedHashMap2 = h35Var.f;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) linkedHashMap2.get(lowerCase2);
            if (num == null) {
                kp.q("There is no table with name ".concat(str2));
                dm3Var = null;
                break;
            }
            iArr[i2] = num.intValue();
            i2++;
        }
        String[] strArr4 = (String[]) dm3Var.o;
        int[] iArr2 = (int[]) dm3Var.p;
        strArr4.getClass();
        iArr2.getClass();
        po0 po0Var = new po0(new cn0(h35Var, iArr2, strArr4, null), (byte) 3);
        byte b3 = 1;
        return new nb1(b33.s(new ra1(new ta1(new bp(d2, ne0Var, b3), po0Var), new k02(d2, (ne0) null), b2), -1), c44Var, bg1Var, b3);
    }

    public static final mo1 F(mo1 mo1Var, si1 si1Var, int i2) {
        si1Var.getClass();
        mo1 mo1Var2 = mo1.r;
        mo1 mo1Var3 = mo1.q;
        return (mo1Var != mo1Var2 || i2 >= 33) ? (mo1Var == mo1Var3 && (si1Var instanceof jk2) && i2 < 31) ? mo1.p : mo1Var : F(mo1Var3, si1Var, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x0047, code lost:
    
        if (r5.c == r8.hashCode()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.res.ColorStateList G(android.content.Context r8, int r9) {
        /*
            android.content.res.Resources r0 = r8.getResources()
            android.content.res.Resources$Theme r8 = r8.getTheme()
            a24 r1 = new a24
            r1.<init>(r0, r8)
            java.lang.Object r2 = defpackage.c24.c
            monitor-enter(r2)
            java.util.WeakHashMap r3 = defpackage.c24.b     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r3.get(r1)     // Catch: java.lang.Throwable -> L3c
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L3c
            r4 = 0
            if (r3 == 0) goto L50
            int r5 = r3.size()     // Catch: java.lang.Throwable -> L3c
            if (r5 <= 0) goto L50
            java.lang.Object r5 = r3.get(r9)     // Catch: java.lang.Throwable -> L3c
            z14 r5 = (defpackage.z14) r5     // Catch: java.lang.Throwable -> L3c
            if (r5 == 0) goto L50
            android.content.res.Configuration r6 = r5.b     // Catch: java.lang.Throwable -> L3c
            android.content.res.Configuration r7 = r0.getConfiguration()     // Catch: java.lang.Throwable -> L3c
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L4d
            if (r8 != 0) goto L3f
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            if (r6 == 0) goto L49
            goto L3f
        L3c:
            r8 = move-exception
            goto Lb8
        L3f:
            if (r8 == 0) goto L4d
            int r6 = r5.c     // Catch: java.lang.Throwable -> L3c
            int r7 = r8.hashCode()     // Catch: java.lang.Throwable -> L3c
            if (r6 != r7) goto L4d
        L49:
            android.content.res.ColorStateList r3 = r5.a     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            goto L52
        L4d:
            r3.remove(r9)     // Catch: java.lang.Throwable -> L3c
        L50:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            r3 = r4
        L52:
            if (r3 == 0) goto L55
            return r3
        L55:
            java.lang.ThreadLocal r2 = defpackage.c24.a
            java.lang.Object r3 = r2.get()
            android.util.TypedValue r3 = (android.util.TypedValue) r3
            if (r3 != 0) goto L67
            android.util.TypedValue r3 = new android.util.TypedValue
            r3.<init>()
            r2.set(r3)
        L67:
            r2 = 1
            r0.getValue(r9, r3, r2)
            int r2 = r3.type
            r3 = 28
            if (r2 < r3) goto L76
            r3 = 31
            if (r2 > r3) goto L76
            goto L87
        L76:
            android.content.res.XmlResourceParser r2 = r0.getXml(r9)
            android.content.res.ColorStateList r4 = defpackage.t80.a(r0, r2, r8)     // Catch: java.lang.Exception -> L7f
            goto L87
        L7f:
            r2 = move-exception
            java.lang.String r3 = "ResourcesCompat"
            java.lang.String r5 = "Failed to inflate ColorStateList, leaving it to the framework"
            android.util.Log.w(r3, r5, r2)
        L87:
            if (r4 == 0) goto Lb3
            java.lang.Object r2 = defpackage.c24.c
            monitor-enter(r2)
            java.util.WeakHashMap r0 = defpackage.c24.b     // Catch: java.lang.Throwable -> L9f
            java.lang.Object r3 = r0.get(r1)     // Catch: java.lang.Throwable -> L9f
            android.util.SparseArray r3 = (android.util.SparseArray) r3     // Catch: java.lang.Throwable -> L9f
            if (r3 != 0) goto La1
            android.util.SparseArray r3 = new android.util.SparseArray     // Catch: java.lang.Throwable -> L9f
            r3.<init>()     // Catch: java.lang.Throwable -> L9f
            r0.put(r1, r3)     // Catch: java.lang.Throwable -> L9f
            goto La1
        L9f:
            r8 = move-exception
            goto Lb1
        La1:
            z14 r0 = new z14     // Catch: java.lang.Throwable -> L9f
            android.content.res.Resources r1 = r1.a     // Catch: java.lang.Throwable -> L9f
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.Throwable -> L9f
            r0.<init>(r4, r1, r8)     // Catch: java.lang.Throwable -> L9f
            r3.append(r9, r0)     // Catch: java.lang.Throwable -> L9f
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            goto Lb7
        Lb1:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L9f
            throw r8
        Lb3:
            android.content.res.ColorStateList r4 = r0.getColorStateList(r9, r8)
        Lb7:
            return r4
        Lb8:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L3c
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o35.G(android.content.Context, int):android.content.res.ColorStateList");
    }

    public static final int H(i54 i54Var, String str) {
        i54Var.getClass();
        int j = ux5.j(i54Var, str);
        if (j >= 0) {
            return j;
        }
        int columnCount = i54Var.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i2 = 0; i2 < columnCount; i2++) {
            arrayList.add(i54Var.getColumnName(i2));
        }
        kp.i("Column '", str, "' does not exist. Available columns: [", v70.A0(arrayList, null, null, null, null, 63), 93);
        return 0;
    }

    public static boolean K() {
        try {
            if (n6.W0 == null) {
                n6.W0 = Class.forName("android.os.SystemProperties");
            }
            Method method = n6.X0;
            if (method == null) {
                Class cls = n6.W0;
                method = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                n6.X0 = method;
            }
            Object invoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            return x92.j(invoke instanceof Boolean ? (Boolean) invoke : null, Boolean.TRUE);
        } catch (Exception unused) {
            return false;
        }
    }

    public static final Class L(o60 o60Var) {
        o60Var.getClass();
        Class a2 = o60Var.a();
        a2.getClass();
        return a2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    public static final Class M(o60 o60Var) {
        Class a2 = o60Var.a();
        if (a2.isPrimitive()) {
            String name = a2.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return a2;
    }

    public static final g53 O(g53 g53Var, u73 u73Var) {
        g53Var.getClass();
        u73Var.getClass();
        return g53Var.f(new c42(u73Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void P(g01 g01Var) {
        if (((f53) g01Var).o.B) {
            x92.U(g01Var, 1).s1();
        }
    }

    public static boolean Q(int i2, Object obj) {
        if (obj instanceof lg1) {
            if ((obj instanceof zg1 ? ((zg1) obj).c() : obj instanceof zf1 ? 0 : obj instanceof bg1 ? 1 : obj instanceof pg1 ? 2 : obj instanceof qg1 ? 3 : obj instanceof rg1 ? 4 : obj instanceof sg1 ? 5 : obj instanceof tg1 ? 6 : obj instanceof ug1 ? 7 : obj instanceof vg1 ? 8 : obj instanceof wg1 ? 9 : obj instanceof ag1 ? 10 : obj instanceof cg1 ? 11 : obj instanceof eg1 ? 13 : obj instanceof fg1 ? 14 : obj instanceof gg1 ? 15 : obj instanceof hg1 ? 16 : obj instanceof ig1 ? 17 : obj instanceof jg1 ? 18 : obj instanceof kg1 ? 19 : obj instanceof mg1 ? 20 : obj instanceof ng1 ? 21 : -1) == i2) {
                return true;
            }
        }
        return false;
    }

    public static final boolean R(ih1 ih1Var) {
        return (((Configuration) ih1Var.j(e7.a)).uiMode & 48) == 32;
    }

    public static sb4 S(pg1 pg1Var) {
        sb4 sb4Var = new sb4();
        sb4Var.b(n63.q(sb4Var, sb4Var, pg1Var));
        return sb4Var;
    }

    public static final f53 T(fr0 fr0Var, int i2) {
        f53 f53Var = ((f53) fr0Var).o.t;
        if (f53Var == null || (f53Var.r & i2) == 0) {
            return null;
        }
        while (f53Var != null) {
            int i3 = f53Var.q;
            if ((i3 & 2) != 0) {
                return null;
            }
            if ((i3 & i2) != 0) {
                return f53Var;
            }
            f53Var = f53Var.t;
        }
        return null;
    }

    public static final u0 U(Object... objArr) {
        List asList = Arrays.asList(objArr);
        asList.getClass();
        gi4 gi4Var = gi4.p;
        gi4Var.getClass();
        return gi4Var.d(asList);
    }

    public static Intent V(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, Handler handler, int i2) {
        int i3 = i2 & 2;
        if (i3 == 0 && (i2 & 4) == 0) {
            kp.q("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
            return null;
        }
        if (i3 == 0 || (i2 & 4) == 0) {
            return Build.VERSION.SDK_INT >= 33 ? context.registerReceiver(broadcastReceiver, intentFilter, null, handler, i2) : ms6.a(context, broadcastReceiver, intentFilter, handler, i2);
        }
        kp.q("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
        return null;
    }

    public static final po0 W(zf1 zf1Var) {
        return new po0(new qj4(zf1Var, null), (byte) 3);
    }

    public static void X(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(ru3.o(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        x92.a0(classCastException, o35.class.getName());
        throw classCastException;
    }

    public static final s52 Y(Iterable iterable) {
        iterable.getClass();
        s52 s52Var = iterable instanceof s52 ? (s52) iterable : null;
        if (s52Var == null) {
            s52Var = iterable instanceof u0 ? (u0) iterable : null;
            if (s52Var == null) {
                pp3 pp3Var = iterable instanceof pp3 ? (pp3) iterable : null;
                u0 e2 = pp3Var != null ? ((cq3) pp3Var).e() : null;
                if (e2 != null) {
                    return e2;
                }
                gi4 gi4Var = gi4.p;
                gi4Var.getClass();
                if (iterable instanceof Collection) {
                    return gi4Var.d((Collection) iterable);
                }
                cq3 e3 = gi4Var.e();
                a80.k0(e3, iterable);
                return e3.e();
            }
        }
        return s52Var;
    }

    public static String Z(int i2) {
        return i2 == 0 ? "Clear" : i2 == 1 ? "Src" : i2 == 2 ? "Dst" : i2 == 3 ? "SrcOver" : i2 == 4 ? "DstOver" : i2 == 5 ? "SrcIn" : i2 == 6 ? "DstIn" : i2 == 7 ? "SrcOut" : i2 == 8 ? "DstOut" : i2 == 9 ? "SrcAtop" : i2 == 10 ? "DstAtop" : i2 == 11 ? "Xor" : i2 == 12 ? "Plus" : i2 == 13 ? "Modulate" : i2 == 14 ? "Screen" : i2 == 15 ? "Overlay" : i2 == 16 ? "Darken" : i2 == 17 ? "Lighten" : i2 == 18 ? "ColorDodge" : i2 == 19 ? "ColorBurn" : i2 == 20 ? "HardLight" : i2 == 21 ? "Softlight" : i2 == 22 ? "Difference" : i2 == 23 ? "Exclusion" : i2 == 24 ? "Multiply" : i2 == 25 ? "Hue" : i2 == 26 ? "Saturation" : i2 == 27 ? "Color" : i2 == 28 ? "Luminosity" : "Unknown";
    }

    public static gg a(float f2, float f3, int i2) {
        if ((i2 & 2) != 0) {
            f3 = 0.0f;
        }
        return new gg(w70.f, Float.valueOf(f2), new hg(f3), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final g53 a0(g53 g53Var, yy0 yy0Var) {
        g53Var.getClass();
        yy0Var.getClass();
        return g53Var.f(new zy0(yy0Var));
    }

    public static q90 b() {
        q90 q90Var = new q90(true);
        q90Var.U(null);
        return q90Var;
    }

    public static final g53 b0(g53 g53Var, me meVar) {
        return g53Var.f(new jv0(meVar, h));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final defpackage.tl3 r22, final defpackage.g53 r23, defpackage.ek3 r24, defpackage.za6 r25, int r26, defpackage.gy r27, defpackage.qi4 r28, boolean r29, defpackage.bg1 r30, defpackage.aa3 r31, defpackage.vi4 r32, defpackage.mj3 r33, final defpackage.ab0 r34, defpackage.ih1 r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o35.c(tl3, g53, ek3, za6, int, gy, qi4, boolean, bg1, aa3, vi4, mj3, ab0, ih1, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(defpackage.am3 r17, defpackage.g53 r18, defpackage.h4 r19, defpackage.be0 r20, float r21, defpackage.d80 r22, defpackage.ih1 r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 356
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o35.d(am3, g53, h4, be0, float, d80, ih1, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002c, code lost:
    
        if (r1 == defpackage.yb0.a) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(defpackage.z8 r13, defpackage.g53 r14, defpackage.be0 r15, float r16, defpackage.n80 r17, defpackage.ih1 r18, int r19, int r20) {
        /*
            r6 = r18
            r0 = r19
            hy r2 = defpackage.g70.t
            r1 = r20 & 16
            if (r1 == 0) goto Lc
            g70 r15 = defpackage.ae0.b
        Lc:
            r3 = r15
            r15 = r20 & 32
            if (r15 == 0) goto L15
            r15 = 1065353216(0x3f800000, float:1.0)
            r4 = r15
            goto L17
        L15:
            r4 = r16
        L17:
            r15 = r20 & 64
            if (r15 == 0) goto L1e
            r15 = 0
            r5 = r15
            goto L20
        L1e:
            r5 = r17
        L20:
            boolean r15 = r6.f(r13)
            java.lang.Object r1 = r6.P()
            if (r15 != 0) goto L2e
            g70 r15 = defpackage.yb0.a
            if (r1 != r15) goto L51
        L2e:
            android.graphics.Bitmap r15 = r13.a
            int r15 = r15.getWidth()
            android.graphics.Bitmap r1 = r13.a
            int r1 = r1.getHeight()
            long r7 = (long) r15
            r15 = 32
            long r7 = r7 << r15
            long r9 = (long) r1
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r9 = r9 & r11
            long r7 = r7 | r9
            iy r1 = new iy
            r1.<init>(r13, r7)
            r13 = 1
            r1.g = r13
            r6.m0(r1)
        L51:
            iy r1 = (defpackage.iy) r1
            r13 = r0 & 112(0x70, float:1.57E-43)
            r15 = 8
            r13 = r13 | r15
            r15 = r0 & 896(0x380, float:1.256E-42)
            r13 = r13 | r15
            r15 = r0 & 7168(0x1c00, float:1.0045E-41)
            r13 = r13 | r15
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r0
            r13 = r13 | r15
            r15 = 458752(0x70000, float:6.42848E-40)
            r15 = r15 & r0
            r13 = r13 | r15
            r15 = 3670016(0x380000, float:5.142788E-39)
            r15 = r15 & r0
            r7 = r13 | r15
            r8 = 0
            r0 = r1
            r1 = r14
            d(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o35.e(z8, g53, be0, float, n80, ih1, int, int):void");
    }

    public static final kn4 f(Object obj) {
        if (obj == null) {
            obj = b;
        }
        return new kn4(obj);
    }

    public static final vy3 g(long j, long j2) {
        return new vy3(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)));
    }

    public static final vy3 h(float f2, long j) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        return new vy3(Float.intBitsToFloat(i2) - f2, Float.intBitsToFloat(i3) - f2, Float.intBitsToFloat(i2) + f2, Float.intBitsToFloat(i3) + f2);
    }

    public static final vy3 i(long j, long j2) {
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        return new vy3(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat((int) (j2 >> 32)) + Float.intBitsToFloat(i2), Float.intBitsToFloat((int) (j2 & 4294967295L)) + Float.intBitsToFloat(i3));
    }

    public static final void j(final tl3 tl3Var, final g53 g53Var, ek3 ek3Var, za6 za6Var, final float f2, fy fyVar, qi4 qi4Var, final boolean z, final bg1 bg1Var, aa3 aa3Var, vi4 vi4Var, mj3 mj3Var, final ab0 ab0Var, ih1 ih1Var, final int i2) {
        final ek3 ek3Var2;
        final za6 za6Var2;
        final fy fyVar2;
        final qi4 qi4Var2;
        final aa3 aa3Var2;
        final vi4 vi4Var2;
        final mj3 mj3Var2;
        int i3;
        int i4;
        za6 za6Var3;
        vi4 vi4Var3;
        li3 li3Var;
        fy fyVar3;
        mj3 b2;
        ek3 ek3Var3;
        qi4 qi4Var3;
        ih1Var.e0(-1590376023);
        int i5 = i2 | (ih1Var.f(tl3Var) ? 4 : 2) | 5795200 | (ih1Var.g(z) ? 67108864 : 33554432) | 805306368;
        int i6 = (ih1Var.h(bg1Var) ? 4 : 2) | 26000;
        if (ih1Var.U(i5 & 1, ((306783379 & i5) == 306783378 && (i6 & 9363) == 9362) ? false : true)) {
            ih1Var.Z();
            int i7 = i2 & 1;
            li3 li3Var2 = li3.o;
            if (i7 == 0 || ih1Var.B()) {
                gk3 gk3Var = new gk3(0.0f, 0.0f, 0.0f, 0.0f);
                za6 za6Var4 = za6.s;
                fy fyVar4 = g70.C;
                qi4 u = or4.u(tl3Var, null, ih1Var, (i5 & 14) | 196608, 30);
                i3 = (-29360129) & i5;
                hq0 L = or4.L(tl3Var, li3Var2, ih1Var, (i5 & 14) | 432);
                i4 = i6 & (-7281);
                za6Var3 = za6Var4;
                vi4Var3 = c53.z;
                li3Var = li3Var2;
                fyVar3 = fyVar4;
                b2 = oj3.b(ih1Var);
                aa3Var2 = L;
                ek3Var3 = gk3Var;
                qi4Var3 = u;
            } else {
                ih1Var.X();
                i4 = i6 & (-7281);
                za6Var3 = za6Var;
                fyVar3 = fyVar;
                qi4Var3 = qi4Var;
                aa3Var2 = aa3Var;
                vi4Var3 = vi4Var;
                i3 = i5 & (-29360129);
                li3Var = li3Var2;
                ek3Var3 = ek3Var;
                b2 = mj3Var;
            }
            ih1Var.r();
            u42.d(g53Var, tl3Var, ek3Var3, li3Var, qi4Var3, z, b2, 0, f2, za6Var3, aa3Var2, bg1Var, fyVar3, g70.z, vi4Var3, ab0Var, ih1Var, ((i3 >> 6) & 3670016) | ((i3 << 3) & 112) | 28038 | 905969664, ((i4 << 6) & 896) | 1797126);
            fy fyVar5 = fyVar3;
            mj3Var2 = b2;
            fyVar2 = fyVar5;
            ek3Var2 = ek3Var3;
            qi4Var2 = qi4Var3;
            za6Var2 = za6Var3;
            vi4Var2 = vi4Var3;
        } else {
            ih1Var.X();
            ek3Var2 = ek3Var;
            za6Var2 = za6Var;
            fyVar2 = fyVar;
            qi4Var2 = qi4Var;
            aa3Var2 = aa3Var;
            vi4Var2 = vi4Var;
            mj3Var2 = mj3Var;
        }
        ey3 u2 = ih1Var.u();
        if (u2 != null) {
            u2.d = new pg1(g53Var, ek3Var2, za6Var2, f2, fyVar2, qi4Var2, z, bg1Var, aa3Var2, vi4Var2, mj3Var2, ab0Var, i2) { // from class: zk3
                public final /* synthetic */ ab0 A;
                public final /* synthetic */ g53 p;
                public final /* synthetic */ ek3 q;
                public final /* synthetic */ za6 r;
                public final /* synthetic */ float s;
                public final /* synthetic */ fy t;
                public final /* synthetic */ qi4 u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ bg1 w;
                public final /* synthetic */ aa3 x;
                public final /* synthetic */ vi4 y;
                public final /* synthetic */ mj3 z;

                @Override // defpackage.pg1
                public final Object f(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int Z = e44.Z(196657);
                    o35.j(tl3.this, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, (ih1) obj, Z);
                    return t45.a;
                }
            };
        }
    }

    public static Map k(Object obj) {
        if ((obj instanceof uc2) && !(obj instanceof xc2)) {
            X(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            x92.a0(e2, o35.class.getName());
            throw e2;
        }
    }

    public static void l(int i2, Object obj) {
        if (obj == null || Q(i2, obj)) {
            return;
        }
        X(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static void m(String str, boolean z) {
        if (z) {
            return;
        }
        kp.q(str);
    }

    public static void n(boolean z) {
        if (z) {
            return;
        }
        kp.k();
    }

    public static final void o(int i2, int i3) {
        if (i2 < 0 || i2 >= i3) {
            kp.m(ru3.i(i2, i3, "index: ", ", size: "));
        }
    }

    public static void p(Handler handler) {
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            String name = myLooper != null ? myLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            ru3.y(sb, "Must be called on ", name2, " thread, but got ", name);
            sb.append(".");
            throw new IllegalStateException(sb.toString());
        }
    }

    public static void q(String str) {
        if (TextUtils.isEmpty(str)) {
            kp.q("Given String is empty or null");
        }
    }

    public static void r(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            kp.q(str2);
        }
    }

    public static void s(String str) {
        if (dr6.b()) {
            kp.w(str);
        }
    }

    public static void t(Object obj) {
        if (obj != null) {
            return;
        }
        kp.t("null reference");
    }

    public static void u(Object obj, String str) {
        if (obj != null) {
            return;
        }
        kp.t(str);
    }

    public static final void v(int i2, int i3) {
        if (i2 < 0 || i2 > i3) {
            kp.m(ru3.i(i2, i3, "index: ", ", size: "));
        }
    }

    public static final void w(int i2, int i3, int i4) {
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

    public static final void x(long j, li3 li3Var) {
        if (li3Var == li3.o) {
            if (od0.g(j) != Integer.MAX_VALUE) {
                return;
            }
            k72.c("Vertically scrollable component was measured with an infinity maximum height constraints, which is disallowed. One of the common reasons is nesting layouts like LazyColumn and Column(Modifier.verticalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyColumn scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        } else {
            if (od0.h(j) != Integer.MAX_VALUE) {
                return;
            }
            k72.c("Horizontally scrollable component was measured with an infinity maximum width constraints, which is disallowed. One of the common reasons is nesting layouts like LazyRow and Row(Modifier.horizontalScroll()). If you want to add a header before the list of items please add a header as a separate item() before the main items() inside the LazyRow scope. There could be other reasons for this to happen: your ComposeView was added into a LinearLayout with some weight, you applied Modifier.wrapContentSize(unbounded = true) or wrote a custom layout. Please try to remove the source of infinite constraints in the hierarchy above the scrolling container.");
        }
    }

    public static int y(Context context, String str) {
        y33.f(str, "permission must be non-null");
        return (Build.VERSION.SDK_INT >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) ? context.checkPermission(str, Process.myPid(), Process.myUid()) : sv0.a(new yb3(context).a) ? 0 : -1;
    }

    public static void z(String str, boolean z) {
        if (z) {
            return;
        }
        kp.w(str);
    }

    public Object I(int i2) {
        n92 b2 = J().b(i2);
        return b2.c.a().k(Integer.valueOf(i2 - b2.a));
    }

    public abstract v73 J();

    public Object N(int i2) {
        Object k;
        n92 b2 = J().b(i2);
        int i3 = i2 - b2.a;
        bg1 key = b2.c.getKey();
        return (key == null || (k = key.k(Integer.valueOf(i3))) == null) ? h37.a(i2) : k;
    }
}
