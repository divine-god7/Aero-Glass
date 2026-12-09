package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.media.session.MediaController;
import android.media.session.MediaSessionManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Trace;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.siddastic.launcher.core.database.LauncherDatabase_Impl;
import java.io.File;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final /* synthetic */ class e9 implements zf1 {
    public final /* synthetic */ byte o;
    public final /* synthetic */ Object p;

    public /* synthetic */ e9(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [ne0] */
    /* JADX WARN: Type inference failed for: r7v11 */
    @Override // defpackage.zf1
    public final Object a() {
        Integer r;
        kc0 kc0Var;
        Float f;
        Float L;
        boolean z;
        boolean z2;
        int i;
        long j = 0;
        boolean z3 = true;
        switch (this.o) {
            case u42.s /* 0 */:
                zv3 zv3Var = (zv3) this.p;
                t45 t45Var = t45.a;
                zv3Var.c(t45Var);
                return t45Var;
            case 1:
                y9 y9Var = (y9) this.p;
                kn4 kn4Var = y9Var.e;
                int i2 = y9Var.j;
                kn4 kn4Var2 = y9Var.f;
                y9Var.j = i2 + 1;
                if (i2 == 0 || !((Boolean) kn4Var2.getValue()).booleanValue()) {
                    ComponentName componentName = y9Var.d;
                    MediaSessionManager mediaSessionManager = y9Var.c;
                    if (mediaSessionManager != null) {
                        try {
                            mediaSessionManager.addOnActiveSessionsChangedListener(y9Var.m, componentName, (Handler) y9Var.b.getValue());
                        } catch (IllegalArgumentException unused) {
                            Boolean bool = Boolean.FALSE;
                            kn4Var2.getClass();
                            kn4Var2.k(null, bool);
                            kn4Var.j(null);
                        } catch (SecurityException unused2) {
                            Boolean bool2 = Boolean.FALSE;
                            kn4Var2.getClass();
                            kn4Var2.k(null, bool2);
                            kn4Var.j(null);
                        }
                    }
                    Boolean bool3 = Boolean.TRUE;
                    kn4Var2.getClass();
                    kn4Var2.k(null, bool3);
                    List<MediaController> activeSessions = mediaSessionManager != null ? mediaSessionManager.getActiveSessions(componentName) : null;
                    if (activeSessions == null) {
                        activeSessions = s31.o;
                    }
                    y9Var.h(activeSessions);
                }
                return t45.a;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                PackageInfo f2 = ((x10) this.p).f();
                r7 = f2 != null ? f2.versionName : 0;
                return Boolean.valueOf((r7 == 0 || (r = so4.r(ko4.O(r7, '.'))) == null || r.intValue() >= 1) ? false : true);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                zf1 zf1Var = ((h90) this.p).X;
                if (zf1Var != null) {
                    zf1Var.a();
                }
                return Boolean.TRUE;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                wb0 wb0Var = (wb0) this.p;
                boolean a = b92.a(0L, 0L);
                View view = wb0Var.a;
                return a ? xm6.b(view) : vt6.a(kp0.h(view.getContext()));
            case 5:
                File file = (File) this.p;
                synchronized (k71.e) {
                    k71.d.remove(file.getAbsolutePath());
                }
                return t45.a;
            case 6:
                pf1 pf1Var = (pf1) this.p;
                Context context = pf1Var.o;
                String str = pf1Var.p;
                n13 n13Var = new n13();
                n13Var.o = null;
                of1 of1Var = new of1(context, str, n13Var, pf1Var.q);
                of1Var.setWriteAheadLoggingEnabled(pf1Var.s);
                return of1Var;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((ih1) this.p).n();
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return Float.valueOf(((Number) ((re) this.p).d()).floatValue());
            case 9:
                return Float.valueOf(((r12) this.p).e.h());
            case 10:
                Object systemService = ((View) ((sk) this.p).o).getContext().getSystemService("input_method");
                systemService.getClass();
                return (InputMethodManager) systemService;
            case 11:
                LauncherDatabase_Impl launcherDatabase_Impl = ((ka2) this.p).a;
                return Boolean.valueOf(!launcherDatabase_Impl.g() || launcherDatabase_Impl.i());
            case w17.c /* 12 */:
                kl2 kl2Var = ((gl2) this.p).U;
                kl2Var.p.N = true;
                a13 a13Var = kl2Var.q;
                if (a13Var != null) {
                    a13Var.H = true;
                }
                return t45.a;
            case 13:
                ml2 ml2Var = (ml2) this.p;
                if (!((Boolean) ml2Var.g.getValue()).booleanValue() && (kc0Var = ml2Var.c) != null) {
                    kc0Var.o();
                }
                return t45.a;
            case 14:
                return (nn2) ((zf1) ((w83) this.p).getValue()).a();
            case ho4.e /* 15 */:
                l13 l13Var = (l13) ((hr2) this.p).a.p;
                if (!l13Var.p) {
                    if (l13Var.q) {
                        du3.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    l13Var.a();
                    l13Var.q = true;
                }
                return t45.a;
            case 16:
                ps2 ps2Var = (ps2) this.p;
                ps2Var.M = (xi1) x92.s(ps2Var, kl1.a);
                ps2Var.N = (l95) x92.s(ps2Var, np4.a());
                ps2Var.M.a();
                long j2 = ((qc3) ps2Var.M.a.a.getValue()).a;
                ps2Var.M.c.h();
                cl1 cl1Var = ps2Var.F;
                if (cl1Var != null && !rh4.c(ps2Var.J)) {
                    if (ps2Var.M.a() == mo1.o) {
                        L = Float.valueOf(x92.H(ps2Var.E.n));
                    } else {
                        kn1 kn1Var = (kn1) x92.s(ps2Var, ln1.a());
                        if (kn1Var != null) {
                            xi4 x = x92.x();
                            bg1 e = x != null ? x.e() : null;
                            xi4 I = x92.I(x);
                            try {
                                long j3 = ((qc3) ((be) kn1Var.b()).a()).a;
                                x92.Z(x, I, e);
                                j = j3;
                            } finally {
                            }
                        }
                        if (kn1Var != null) {
                            xi4 x2 = x92.x();
                            bg1 e2 = x2 != null ? x2.e() : null;
                            xi4 I2 = x92.I(x2);
                            try {
                                f = (Float) ((oq1) kn1Var.a()).a();
                                x92.Z(x2, I2, e2);
                            } finally {
                            }
                        } else {
                            f = null;
                        }
                        L = e44.L(ps2Var.D, o35.i(qc3.f(ps2Var.I, j), ps2Var.J), f);
                    }
                    ps2Var.K = ps2Var.I;
                    xi4 x3 = x92.x();
                    bg1 e3 = x3 != null ? x3.e() : null;
                    xi4 I3 = x92.I(x3);
                    try {
                        if (cl1Var.b(L)) {
                            zm4 zm4Var = ps2Var.L;
                            if (zm4Var != null) {
                                zm4Var.e(null);
                            }
                            ps2Var.L = kp0.M(ps2Var.S0(), null, new gy1((Object) cl1Var, (Object) ps2Var, (ne0) r7, (byte) 11), 3);
                        }
                    } finally {
                    }
                }
                return t45.a;
            case 17:
                return ((da3) this.p).d;
            case 18:
                return ((ha3) this.p).e1();
            case 19:
                return new ed3((fd3) this.p);
            case 20:
                fn3 fn3Var = (fn3) this.p;
                return fn3Var.o.a(fn3Var.p);
            case 21:
                File file2 = (File) ((zf1) this.p).a();
                file2.getClass();
                String name = file2.getName();
                name.getClass();
                int lastIndexOf = name.lastIndexOf(46, name.length() - 1);
                if ((lastIndexOf != -1 ? name.substring(lastIndexOf + 1, name.length()) : "").equals("preferences_pb")) {
                    File absoluteFile = file2.getAbsoluteFile();
                    absoluteFile.getClass();
                    return absoluteFile;
                }
                throw new IllegalStateException(("File extension for file: " + file2 + " does not match required extension for Preferences file: preferences_pb").toString());
            case 22:
                xy3 xy3Var = (xy3) this.p;
                xy3Var.i = null;
                Trace.beginSection("OnPositionedDispatch");
                try {
                    xy3Var.a();
                    Trace.endSection();
                    return t45.a;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 23:
                s54 s54Var = (s54) this.p;
                m64 m64Var = s54Var.o;
                Object obj = s54Var.r;
                if (obj != null) {
                    return m64Var.d(s54Var, obj);
                }
                kp.q("Value should be initialized");
                return null;
            case 24:
                f44 f44Var = ((z54) this.p).q;
                if (f44Var == null) {
                    return null;
                }
                Bundle m = x92.m((dm3[]) Arrays.copyOf(new dm3[0], 0));
                f44Var.y(m);
                if (m.isEmpty()) {
                    return null;
                }
                return m;
            case 25:
                return or4.y((i85) this.p);
            case 26:
                i64 i64Var = (i64) this.p;
                i64Var.h().a(new uy3(i64Var, (byte) 0));
                return t45.a;
            case 27:
                f84 f84Var = (f84) this.p;
                nj3 nj3Var = (nj3) x92.s(f84Var, oj3.a);
                f84Var.O = nj3Var;
                f84Var.P = nj3Var != null ? nj3Var.a() : null;
                return t45.a;
            case 28:
                hk2 hk2Var = (hk2) this.p;
                ik2.e(hk2Var.c, hk2Var.a);
                return t45.a;
            default:
                xj4 xj4Var = (xj4) this.p;
                while (true) {
                    synchronized (xj4Var.g) {
                        try {
                            if (xj4Var.c) {
                                z = z3;
                            } else {
                                xj4Var.c = z3;
                                try {
                                    z83 z83Var = xj4Var.f;
                                    Object[] objArr = z83Var.o;
                                    int i3 = z83Var.q;
                                    int i4 = 0;
                                    while (i4 < i3) {
                                        wj4 wj4Var = (wj4) objArr[i4];
                                        r83 r83Var = wj4Var.g;
                                        bg1 bg1Var = wj4Var.a;
                                        Object[] objArr2 = r83Var.b;
                                        long[] jArr = r83Var.a;
                                        int length = jArr.length - 2;
                                        if (length >= 0) {
                                            int i5 = 0;
                                            while (true) {
                                                long j4 = jArr[i5];
                                                z2 = z3;
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i6 = 8;
                                                    int i7 = 8 - ((~(i5 - length)) >>> 31);
                                                    int i8 = 0;
                                                    while (i8 < i7) {
                                                        if ((j4 & 255) < 128) {
                                                            i = i6;
                                                            bg1Var.k(objArr2[(i5 << 3) + i8]);
                                                        } else {
                                                            i = i6;
                                                        }
                                                        j4 >>= i;
                                                        i8++;
                                                        i6 = i;
                                                    }
                                                    if (i7 != i6) {
                                                    }
                                                }
                                                if (i5 != length) {
                                                    i5++;
                                                    z3 = z2;
                                                }
                                            }
                                        } else {
                                            z2 = z3;
                                        }
                                        r83Var.b();
                                        i4++;
                                        z3 = z2;
                                    }
                                    z = z3;
                                    xj4Var.c = false;
                                } catch (Throwable th2) {
                                    xj4Var.c = false;
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                    if (!xj4Var.c()) {
                        return t45.a;
                    }
                    z3 = z;
                }
        }
    }
}
