package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class d7 {
    public static final m04 c;
    public static final m04 d;
    public static final m04 e;
    public static final m04 f;
    public static final m04 g;
    public static final m04 j;
    public static final m04 k;
    public static final m04 l;
    public static final m04 m;
    public static final m04 n;
    public static final /* synthetic */ int q = 0;
    public static final /* synthetic */ int r = 0;
    public static final /* synthetic */ int s = 0;
    public static final j1 a = new j1(0);
    public static final ab0 b = new ab0(-1759434350, false, new eb0(1));
    public static final m31 h = new m31(false);
    public static final m31 i = new m31(true);
    public static final vy3 o = new vy3(0.0f, 0.0f, 1.0f, 0.05f);
    public static final vy3 p = new vy3(0.0f, 0.95f, 1.0f, 1.0f);

    static {
        byte b2 = 23;
        c = new m04("COMPLETING_ALREADY", b2);
        d = new m04("COMPLETING_WAITING_CHILDREN", b2);
        e = new m04("COMPLETING_RETRY", b2);
        f = new m04("TOO_LATE_TO_CANCEL", b2);
        g = new m04("SEALED", b2);
        j = new m04("STATE_REG", b2);
        k = new m04("STATE_COMPLETED", b2);
        l = new m04("STATE_CANCELLED", b2);
        m = new m04("NO_RESULT", b2);
        n = new m04("PARAM_CLAUSE_0", b2);
    }

    public static final long B(long j2) {
        if (j2 < 0) {
            g70 g70Var = q11.p;
            return q11.r;
        }
        g70 g70Var2 = q11.p;
        return q11.q;
    }

    public static final boolean C(ya4 ya4Var, Resources resources) {
        if (kp0.J(ya4Var)) {
            return false;
        }
        ta4 ta4Var = ya4Var.d;
        if (ta4Var.q) {
            return true;
        }
        Object g2 = ta4Var.o.g(db4.a);
        if (g2 == null) {
            g2 = null;
        }
        List list = (List) g2;
        return !((list != null ? (String) v70.w0(list) : null) == null && y(ya4Var) == null && x(ya4Var, resources) == null && !w(ya4Var)) && D(ya4Var);
    }

    public static final boolean D(ya4 ya4Var) {
        List i2;
        int i3;
        if (!ya4Var.n()) {
            i2 = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
            int size = i2.size();
            for (i3 = 0; i3 < size; i3++) {
                if (e44.H((ya4) i2.get(i3))) {
                }
            }
            gl2 u = ya4Var.c.u();
            while (true) {
                if (u == null) {
                    u = null;
                    break;
                }
                ta4 w = u.w();
                if (w != null && w.q) {
                    break;
                }
                u = u.u();
            }
            return !(u != null);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void E(f53 f53Var, zf1 zf1Var) {
        oc3 oc3Var = f53Var.u;
        if (oc3Var == null) {
            oc3Var = new oc3((nc3) f53Var);
            f53Var.u = oc3Var;
        }
        yj3 snapshotObserver = ((n6) x92.Y(f53Var)).getSnapshotObserver();
        snapshotObserver.a.d(oc3Var, oc3.p, zf1Var);
    }

    public static final g53 F(g53 g53Var, bg1 bg1Var) {
        return g53Var.f(new ld3(bg1Var));
    }

    public static final Object H(Object obj, Object obj2) {
        if (obj == null) {
            return obj2;
        }
        if (obj instanceof ArrayList) {
            ((ArrayList) obj).add(obj2);
            return obj;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(obj2);
        return arrayList;
    }

    public static final ab0 I(int i2, lg1 lg1Var, ih1 ih1Var) {
        Object P = ih1Var.P();
        if (P == yb0.a) {
            P = new ab0(i2, true, lg1Var);
            ih1Var.m0(P);
        }
        ab0 ab0Var = (ab0) P;
        if (!ab0Var.q.equals(lg1Var)) {
            ab0Var.q = lg1Var;
            if (ab0Var.p) {
                ey3 ey3Var = ab0Var.r;
                if (ey3Var != null) {
                    fy3 fy3Var = ey3Var.a;
                    if (fy3Var != null) {
                        fy3Var.a(ey3Var, null);
                    }
                    ab0Var.r = null;
                }
                ArrayList arrayList = ab0Var.s;
                if (arrayList != null) {
                    int size = arrayList.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        ey3 ey3Var2 = (ey3) arrayList.get(i3);
                        fy3 fy3Var2 = ey3Var2.a;
                        if (fy3Var2 != null) {
                            fy3Var2.a(ey3Var2, null);
                        }
                    }
                    arrayList.clear();
                }
            }
        }
        return ab0Var;
    }

    public static final Object J(er2 er2Var, rq2 rq2Var, pg1 pg1Var, rq4 rq4Var) {
        Object o2;
        if (rq2Var != rq2.p) {
            return (er2Var.i != rq2.o && (o2 = n63.o(new t4(er2Var, rq2Var, pg1Var, null, (byte) 5), rq4Var)) == bi0.o) ? o2 : t45.a;
        }
        kp.q("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        return null;
    }

    public static final long K(long j2, long j3) {
        long j4 = j2 - j3;
        long j5 = (j4 ^ j2) & (~(j4 ^ j3));
        s11 s11Var = s11.NANOSECONDS;
        if (j5 >= 0) {
            return u42.U(j4, s11Var);
        }
        s11 s11Var2 = s11.MILLISECONDS;
        if (s11Var.compareTo(s11Var2) >= 0) {
            return q11.g(B(j4));
        }
        long j6 = (j2 / 1000000) - (j3 / 1000000);
        long j7 = (j2 % 1000000) - (j3 % 1000000);
        g70 g70Var = q11.p;
        return q11.e(u42.U(j6, s11Var2), u42.U(j7, s11Var));
    }

    public static final g71 L(File file) {
        List list;
        String path = file.getPath();
        path.getClass();
        int z = z(path);
        String substring = path.substring(0, z);
        String substring2 = path.substring(z);
        if (substring2.length() == 0) {
            list = s31.o;
        } else {
            List K = ko4.K(substring2, new char[]{File.separatorChar}, 6);
            ArrayList arrayList = new ArrayList(w70.s(K, 10));
            Iterator it = K.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new g71(new File(substring), list);
    }

    public static String M(int i2) {
        return i2 == 0 ? "Unspecified" : i2 == 1 ? "Text" : i2 == 2 ? "Ascii" : i2 == 3 ? "Number" : i2 == 4 ? "Phone" : i2 == 5 ? "Uri" : i2 == 6 ? "Email" : i2 == 7 ? "Password" : i2 == 8 ? "NumberPassword" : i2 == 9 ? "Decimal" : i2 == 10 ? "PasswordVisible" : i2 == 11 ? "PostalAddress" : i2 == 12 ? "PersonName" : i2 == 13 ? "EmailSubject" : i2 == 14 ? "ShortMessage" : i2 == 15 ? "LongMessage" : i2 == 16 ? "Filter" : i2 == 17 ? "Phonetic" : i2 == 18 ? "DateTime" : i2 == 19 ? "Date" : i2 == 20 ? "Time" : i2 == 21 ? "NumberSigned" : i2 == 22 ? "DecimalSigned" : i2 == 23 ? "DecimalPassword" : i2 == 24 ? "NumberPasswordSigned" : i2 == 25 ? "DecimalPasswordSigned" : "Invalid";
    }

    public static final Object N(Object obj) {
        e62 e62Var = obj instanceof e62 ? (e62) obj : null;
        return e62Var != null ? e62Var.a : obj;
    }

    public static final void a(int i2, ih1 ih1Var, boolean z) {
        ih1Var.e0(2124098278);
        byte b2 = 2;
        byte b3 = 4;
        int i3 = (ih1Var.g(z) ? 4 : 2) | i2;
        if (ih1Var.U(i3 & 1, (i3 & 3) != 2)) {
            View view = (View) ih1Var.j(e7.f);
            Boolean valueOf = Boolean.valueOf(z);
            boolean h2 = ih1Var.h(view) | ((i3 & 14) == 4);
            Object P = ih1Var.P();
            if (h2 || P == yb0.a) {
                P = new rl(view, z, b3);
                ih1Var.m0(P);
            }
            kp0.j(view, valueOf, (bg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new zi(z, i2, b2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void b(final defpackage.si1 r24, final defpackage.g53 r25, final defpackage.xn1 r26, defpackage.fo1 r27, defpackage.h4 r28, defpackage.dn1 r29, defpackage.ri1 r30, defpackage.b80 r31, final defpackage.qg1 r32, defpackage.ih1 r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7.b(si1, g53, xn1, fo1, h4, dn1, ri1, b80, qg1, ih1, int, int):void");
    }

    public static final void c(d13 d13Var, fb5 fb5Var, ih1 ih1Var, int i2) {
        fb5Var.getClass();
        ih1Var.e0(484843940);
        int i3 = (ih1Var.f(d13Var) ? 4 : 2) | i2 | (ih1Var.f(fb5Var) ? 32 : 16);
        if (ih1Var.U(i3 & 1, (i3 & 19) != 18)) {
            View view = (View) ih1Var.j(e7.f);
            Object m2 = m(d13Var, o, fb5Var);
            Object m3 = m(d13Var, p, fb5Var);
            boolean h2 = ih1Var.h(view) | ih1Var.f(m2) | ih1Var.f(m3);
            Object P = ih1Var.P();
            if (h2 || P == yb0.a) {
                P = new kb2(view, m2, m3, null, (byte) 1);
                ih1Var.m0(P);
            }
            kp0.o(m2, m3, (pg1) P, ih1Var);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new c00(d13Var, fb5Var, i2);
        }
    }

    public static final void d(ZipOutputStream zipOutputStream, String str, InputStream inputStream) {
        zipOutputStream.putNextEntry(new ZipEntry(str));
        try {
            pp6.a(inputStream, zipOutputStream);
            inputStream.close();
            zipOutputStream.closeEntry();
        } finally {
        }
    }

    public static final int e(int i2, int i3) {
        return i2 << (((i3 % 10) * 3) + 1);
    }

    public static void f(Object obj) {
        if (obj != null) {
            return;
        }
        kp.t("Cannot return null from a non-@Nullable @Provides method");
    }

    public static final g53 g(g53 g53Var, pf4 pf4Var) {
        return n63.D(g53Var, 0.0f, pf4Var, 1042431);
    }

    public static final g53 h(g53 g53Var) {
        return n63.D(g53Var, 0.0f, null, 1044479);
    }

    public static final boolean i(View view, View view2) {
        if (view2.equals(view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    public static final qd1 j(Context context) {
        return new qd1(new o8(context), new p8(Build.VERSION.SDK_INT >= 31 ? re1.a.a(context) : 0));
    }

    public static a64 k(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            a64 a64Var = new a64();
            new LinkedHashMap();
            a64Var.a = new k5(t31.o);
            return a64Var;
        }
        ClassLoader classLoader = a64.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        s13 s13Var = new s13(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            s13Var.put(str, bundle.get(str));
        }
        s13 b2 = s13Var.b();
        a64 a64Var2 = new a64();
        new LinkedHashMap();
        a64Var2.a = new k5(b2);
        return a64Var2;
    }

    public static final Boolean m(d13 d13Var, vy3 vy3Var, fb5 fb5Var) {
        hr4 hr4Var;
        fb5Var.getClass();
        if (d13Var != null) {
            return Boolean.valueOf(d13Var.a(vy3Var) > 0.5f);
        }
        if (!(fb5Var instanceof db5) || (hr4Var = ((db5) fb5Var).b) == null) {
            return null;
        }
        return Boolean.valueOf(hr4Var.b());
    }

    public static final Boolean n(d13 d13Var, fb5 fb5Var) {
        fb5Var.getClass();
        return m(d13Var, o, fb5Var);
    }

    public static final float o(float[] fArr, int i2, float[] fArr2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    public static final g53 p(g53 g53Var, bg1 bg1Var) {
        return g53Var.f(new d01(bg1Var));
    }

    public static final g53 q(g53 g53Var, bg1 bg1Var) {
        return g53Var.f(new j01(bg1Var));
    }

    public static final g53 r(g53 g53Var, bg1 bg1Var) {
        return g53Var.f(new k01(bg1Var));
    }

    public static final boolean s(ya4 ya4Var) {
        ta4 k2 = ya4Var.k();
        return !k2.o.c(db4.j);
    }

    public static final int t(int i2, nn2 nn2Var, Object obj) {
        int e2;
        return (obj == null || nn2Var.a() == 0 || (i2 < nn2Var.a() && obj.equals(nn2Var.b(i2))) || (e2 = nn2Var.e(obj)) == -1) ? i2 : e2;
    }

    public static final m33 u(sn2 sn2Var, int i2, long j2, fl3 fl3Var, long j3, li3 li3Var, fy fyVar, gy gyVar, pk2 pk2Var, int i3, s73 s73Var) {
        List list;
        Object b2 = fl3Var.b(i2);
        List list2 = (List) s73Var.b(i2);
        if (list2 != null) {
            list = list2;
        } else {
            List a2 = sn2Var.a(i2);
            int size = a2.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i4 = 0; i4 < size; i4++) {
                arrayList.add(((d33) a2.get(i4)).e(j2));
            }
            s73Var.i(i2, arrayList);
            list = arrayList;
        }
        return new m33(i2, i3, list, j3, b2, li3Var, fyVar, gyVar, pk2Var);
    }

    public static final long v(long j2) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j2 >> 32)) / 2.0f;
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j2 & 4294967295L)) / 2.0f;
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }

    public static final boolean w(ya4 ya4Var) {
        Object g2 = ya4Var.d.o.g(db4.J);
        if (g2 == null) {
            g2 = null;
        }
        v05 v05Var = (v05) g2;
        q83 q83Var = ya4Var.d.o;
        Object g3 = q83Var.g(db4.x);
        if (g3 == null) {
            g3 = null;
        }
        t34 t34Var = (t34) g3;
        boolean z = v05Var != null;
        Object g4 = q83Var.g(db4.I);
        if (((Boolean) (g4 != null ? g4 : null)) == null || (t34Var != null && t34Var.a == 4)) {
            return z;
        }
        return true;
    }

    public static final String x(ya4 ya4Var, Resources resources) {
        ta4 ta4Var = ya4Var.d;
        ta4 ta4Var2 = ya4Var.d;
        Object g2 = ta4Var.o.g(db4.b);
        String str = null;
        if (g2 == null) {
            g2 = null;
        }
        q83 q83Var = ta4Var2.o;
        Object g3 = q83Var.g(db4.J);
        if (g3 == null) {
            g3 = null;
        }
        v05 v05Var = (v05) g3;
        Object g4 = q83Var.g(db4.x);
        if (g4 == null) {
            g4 = null;
        }
        t34 t34Var = (t34) g4;
        if (v05Var != null) {
            int ordinal = v05Var.ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        kp.r();
                        return null;
                    }
                    if (g2 == null) {
                        g2 = resources.getString(2131756118);
                    }
                } else if (t34Var != null && t34Var.a == 2 && g2 == null) {
                    g2 = resources.getString(2131756281);
                }
            } else if (t34Var != null && t34Var.a == 2 && g2 == null) {
                g2 = resources.getString(2131756282);
            }
        }
        Object g5 = q83Var.g(db4.I);
        if (g5 == null) {
            g5 = null;
        }
        Boolean bool = (Boolean) g5;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if ((t34Var == null || t34Var.a != 4) && g2 == null) {
                g2 = booleanValue ? resources.getString(2131756278) : resources.getString(2131756236);
            }
        }
        Object g6 = q83Var.g(db4.c);
        if (g6 == null) {
            g6 = null;
        }
        iw3 iw3Var = (iw3) g6;
        if (iw3Var != null) {
            iw3 iw3Var2 = iw3.d;
            if (iw3Var != kz5.a()) {
                if (g2 == null) {
                    j70 b2 = iw3Var.b();
                    float f2 = b2.b;
                    float f3 = b2.a;
                    float a2 = f2 - f3 == 0.0f ? 0.0f : (iw3Var.a() - f3) / (b2.b - f3);
                    if (a2 < 0.0f) {
                        a2 = 0.0f;
                    }
                    if (a2 > 1.0f) {
                        a2 = 1.0f;
                    }
                    g2 = resources.getString(2131756296, Integer.valueOf(a2 == 0.0f ? 0 : a2 == 1.0f ? 100 : b33.y(Math.round(a2 * 100.0f), 1, 99)));
                }
            } else if (g2 == null) {
                g2 = resources.getString(2131756117);
            }
        }
        gb4 gb4Var = db4.E;
        if (q83Var.c(gb4Var)) {
            q83 q83Var2 = new ya4(ya4Var.a, true, ya4Var.c, ta4Var2).k().o;
            Object g7 = q83Var2.g(db4.a);
            if (g7 == null) {
                g7 = null;
            }
            Collection collection = (Collection) g7;
            if (collection == null || collection.isEmpty()) {
                Object g8 = q83Var2.g(db4.A);
                if (g8 == null) {
                    g8 = null;
                }
                Collection collection2 = (Collection) g8;
                if (collection2 == null || collection2.isEmpty()) {
                    Object g9 = q83Var2.g(gb4Var);
                    if (g9 == null) {
                        g9 = null;
                    }
                    CharSequence charSequence = (CharSequence) g9;
                    if (charSequence == null || charSequence.length() == 0) {
                        str = resources.getString(2131756280);
                    }
                }
            }
            g2 = str;
        }
        return (String) g2;
    }

    public static final rg y(ya4 ya4Var) {
        Object g2 = ya4Var.d.o.g(db4.E);
        if (g2 == null) {
            g2 = null;
        }
        rg rgVar = (rg) g2;
        Object g3 = ya4Var.d.o.g(db4.A);
        if (g3 == null) {
            g3 = null;
        }
        List list = (List) g3;
        return rgVar == null ? list != null ? (rg) v70.w0(list) : null : rgVar;
    }

    public static final int z(String str) {
        int z;
        char c2 = File.separatorChar;
        int z2 = ko4.z(str, c2, 0, 4);
        if (z2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c2 || (z = ko4.z(str, c2, 2, 4)) < 0) {
                return 1;
            }
            int z3 = ko4.z(str, c2, z + 1, 4);
            return z3 >= 0 ? z3 + 1 : str.length();
        }
        if (z2 > 0 && str.charAt(z2 - 1) == ':') {
            return z2 + 1;
        }
        if (z2 == -1 && ko4.w(str, ':')) {
            return str.length();
        }
        return 0;
    }

    public k44 A(Context context, Object obj) {
        return null;
    }

    public abstract Object G(Intent intent, int i2);

    public abstract Intent l(Context context, Object obj);
}
