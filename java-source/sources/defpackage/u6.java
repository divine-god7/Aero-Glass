package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class u6 extends u1 implements View.OnAttachStateChangeListener, AccessibilityManager.AccessibilityStateChangeListener, AccessibilityManager.TouchExplorationStateChangeListener {
    public static final r73 b0;
    public m2 A;
    public m2 B;
    public boolean C;
    public final s73 D;
    public final s73 E;
    public final qk4 F;
    public final qk4 G;
    public int H;
    public Integer I;
    public final zp J;
    public final i10 K;
    public boolean L;
    public r6 M;
    public s73 N;
    public final t73 O;
    public final q73 P;
    public final q73 Q;
    public final String R;
    public final String S;
    public final sk T;
    public final s73 U;
    public za4 V;
    public boolean W;
    public final q73 X;
    public final z Y;
    public final ArrayList Z;
    public final o6 a0;
    public final n6 r;
    public int s = Integer.MIN_VALUE;
    public final o6 t = new o6(this, 0);
    public final AccessibilityManager u;
    public long v;
    public List w;
    public final q6 x;
    public int y;
    public int z;

    static {
        int[] iArr = {2131296263, 2131296264, 2131296275, 2131296286, 2131296289, 2131296290, 2131296291, 2131296292, 2131296293, 2131296294, 2131296265, 2131296266, 2131296267, 2131296268, 2131296269, 2131296270, 2131296271, 2131296272, 2131296273, 2131296274, 2131296276, 2131296277, 2131296278, 2131296279, 2131296280, 2131296281, 2131296282, 2131296283, 2131296284, 2131296285, 2131296287, 2131296288};
        r73 r73Var = p82.a;
        r73 r73Var2 = new r73(32);
        int i = r73Var2.b;
        if (i < 0) {
            u26.e("");
            throw null;
        }
        int i2 = i + 32;
        int[] iArr2 = r73Var2.a;
        if (iArr2.length < i2) {
            iArr2 = Arrays.copyOf(iArr2, Math.max(i2, (iArr2.length * 3) / 2));
            r73Var2.a = iArr2;
        }
        int i3 = r73Var2.b;
        if (i != i3) {
            aq.n0(iArr2, iArr2, i2, i, i3);
        }
        aq.q0(iArr, iArr2, i, 0, 12);
        r73Var2.b += 32;
        b0 = r73Var2;
    }

    public u6(n6 n6Var) {
        this.r = n6Var;
        Object systemService = n6Var.getContext().getSystemService("accessibility");
        systemService.getClass();
        this.u = (AccessibilityManager) systemService;
        this.v = 100L;
        new Handler(Looper.getMainLooper());
        this.x = new q6(this);
        this.y = Integer.MIN_VALUE;
        this.z = Integer.MIN_VALUE;
        this.D = new s73();
        this.E = new s73();
        this.F = new qk4(0);
        this.G = new qk4(0);
        this.H = -1;
        this.J = new zp(0);
        byte b = 1;
        this.K = e44.g(1, 6, null);
        this.L = true;
        s73 s73Var = s82.a;
        s73Var.getClass();
        this.N = s73Var;
        this.O = new t73();
        this.P = new q73();
        this.Q = new q73();
        this.R = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.S = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.T = new sk((byte) 16);
        this.U = new s73();
        this.V = new za4(n6Var.getSemanticsOwner().a(), s73Var);
        int i = n82.a;
        this.X = new q73();
        n6Var.addOnAttachStateChangeListener(this);
        this.Y = new z(this, b);
        this.Z = new ArrayList();
        this.a0 = new o6(this, b);
    }

    public static Rect E(n63 n63Var, float f, float f2) {
        if (!(n63Var instanceof oi3) && !(n63Var instanceof pi3)) {
            return null;
        }
        vy3 v = n63Var.v();
        return new Rect((int) (v.a + f), (int) (v.b + f2), (int) (v.c + f), (int) (v.d + f2));
    }

    public static float[] G(n63 n63Var) {
        if (!(n63Var instanceof pi3)) {
            return null;
        }
        m44 m44Var = ((pi3) n63Var).h;
        long j = m44Var.h;
        long j2 = m44Var.g;
        long j3 = m44Var.f;
        long j4 = m44Var.e;
        return new float[]{Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L))};
    }

    public static Region H(n63 n63Var, float f, float f2) {
        if (!(n63Var instanceof ni3)) {
            return null;
        }
        ni3 ni3Var = (ni3) n63Var;
        vy3 j = ni3Var.v().j(f, f2);
        Region region = new Region(new Rect((int) (j.a + 0.0f), (int) (j.b + 0.0f), (int) (j.c + 0.0f), (int) (j.d + 0.0f)));
        Region region2 = new Region();
        ha haVar = ni3Var.h;
        if (!(haVar instanceof ha)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = haVar.a;
        path.offset(f, f2);
        region2.setPath(path, region);
        return region2;
    }

    public static CharSequence I(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                CharSequence subSequence = charSequence.subSequence(0, i);
                subSequence.getClass();
                return subSequence;
            }
        }
        return charSequence;
    }

    public static String m(ya4 ya4Var) {
        rg rgVar;
        if (ya4Var != null) {
            ta4 ta4Var = ya4Var.d;
            q83 q83Var = ta4Var.o;
            gb4 gb4Var = db4.a;
            if (q83Var.c(gb4Var)) {
                return at2.a((List) ta4Var.e(gb4Var), ",", null, 62);
            }
            gb4 gb4Var2 = db4.E;
            if (q83Var.c(gb4Var2)) {
                Object g = q83Var.g(gb4Var2);
                if (g == null) {
                    g = null;
                }
                rg rgVar2 = (rg) g;
                if (rgVar2 != null) {
                    return rgVar2.p;
                }
            } else {
                Object g2 = q83Var.g(db4.A);
                if (g2 == null) {
                    g2 = null;
                }
                List list = (List) g2;
                if (list != null && (rgVar = (rg) v70.w0(list)) != null) {
                    return rgVar.p;
                }
            }
        }
        return null;
    }

    public static final boolean q(p74 p74Var, float f) {
        zf1 zf1Var = p74Var.a;
        if (f >= 0.0f || ((Number) zf1Var.a()).floatValue() <= 0.0f) {
            return f > 0.0f && ((Number) zf1Var.a()).floatValue() < ((Number) p74Var.b.a()).floatValue();
        }
        return true;
    }

    public static final boolean r(p74 p74Var) {
        zf1 zf1Var = p74Var.a;
        if (((Number) zf1Var.a()).floatValue() > 0.0f) {
            return true;
        }
        ((Number) zf1Var.a()).floatValue();
        ((Number) p74Var.b.a()).floatValue();
        return false;
    }

    public static final boolean s(p74 p74Var) {
        zf1 zf1Var = p74Var.a;
        if (((Number) zf1Var.a()).floatValue() < ((Number) p74Var.b.a()).floatValue()) {
            return true;
        }
        ((Number) zf1Var.a()).floatValue();
        return false;
    }

    public static /* synthetic */ void x(u6 u6Var, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        u6Var.w(i, i2, num, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x04e2, code lost:
    
        if (r4.equals(r1) != false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x04e5, code lost:
    
        r11 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x04fb, code lost:
    
        if (r1.isEmpty() != false) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x052a, code lost:
    
        if (r4 != null) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x052f, code lost:
    
        if (r4 == null) goto L242;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0108, code lost:
    
        if (defpackage.x92.j(r1, r13) != false) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(defpackage.r82 r57) {
        /*
            Method dump skipped, instructions count: 1720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6.A(r82):void");
    }

    public final void B(gl2 gl2Var, t73 t73Var) {
        ta4 w;
        if (gl2Var.I() && !this.r.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(gl2Var)) {
            gl2 gl2Var2 = null;
            if (!gl2Var.T.c(8)) {
                gl2Var = gl2Var.u();
                while (true) {
                    if (gl2Var == null) {
                        gl2Var = null;
                        break;
                    } else if (gl2Var.T.c(8)) {
                        break;
                    } else {
                        gl2Var = gl2Var.u();
                    }
                }
            }
            if (gl2Var == null || (w = gl2Var.w()) == null) {
                return;
            }
            if (!w.q) {
                gl2 u = gl2Var.u();
                while (true) {
                    if (u != null) {
                        ta4 w2 = u.w();
                        if (w2 != null && w2.q) {
                            gl2Var2 = u;
                            break;
                        }
                        u = u.u();
                    } else {
                        break;
                    }
                }
                if (gl2Var2 != null) {
                    gl2Var = gl2Var2;
                }
            }
            int i = gl2Var.p;
            if (t73Var.a(i)) {
                x(this, t(i), 2048, 1, 8);
            }
        }
    }

    public final void C(gl2 gl2Var) {
        if (gl2Var.I() && !this.r.getAndroidViewsHandler$ui().getLayoutNodeToHolder().containsKey(gl2Var)) {
            int i = gl2Var.p;
            p74 p74Var = (p74) this.D.b(i);
            p74 p74Var2 = (p74) this.E.b(i);
            if (p74Var == null && p74Var2 == null) {
                return;
            }
            AccessibilityEvent h = h(i, 4096);
            if (p74Var != null) {
                h.setScrollX((int) ((Number) p74Var.a.a()).floatValue());
                h.setMaxScrollX((int) ((Number) p74Var.b.a()).floatValue());
            }
            if (p74Var2 != null) {
                h.setScrollY((int) ((Number) p74Var2.a.a()).floatValue());
                h.setMaxScrollY((int) ((Number) p74Var2.b.a()).floatValue());
            }
            v(h);
        }
    }

    public final boolean D(ya4 ya4Var, int i, int i2, boolean z) {
        String m;
        ta4 ta4Var = ya4Var.d;
        int i3 = ya4Var.f;
        gb4 gb4Var = sa4.j;
        if (ta4Var.o.c(gb4Var) && d7.s(ya4Var)) {
            qg1 qg1Var = (qg1) ((r1) ya4Var.d.e(gb4Var)).b;
            if (qg1Var != null) {
                return ((Boolean) qg1Var.e(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
        } else if ((i != i2 || i2 != this.H) && (m = m(ya4Var)) != null) {
            if (i < 0 || i != i2 || i2 > m.length()) {
                i = -1;
            }
            this.H = i;
            boolean z2 = m.length() > 0;
            v(i(t(i3), z2 ? Integer.valueOf(this.H) : null, z2 ? Integer.valueOf(this.H) : null, z2 ? Integer.valueOf(m.length()) : null, m));
            z(i3);
            return true;
        }
        return false;
    }

    public final Rect F(float f, float f2, float f3, float f4) {
        long floatToRawIntBits = Float.floatToRawIntBits(f);
        n6 n6Var = this.r;
        long t = n6Var.t((Float.floatToRawIntBits(f2) & 4294967295L) | (floatToRawIntBits << 32));
        long t2 = n6Var.t((Float.floatToRawIntBits(f4) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32));
        int i = (int) (t >> 32);
        int i2 = (int) (t2 >> 32);
        int i3 = (int) (t & 4294967295L);
        int i4 = (int) (t2 & 4294967295L);
        return new Rect((int) Math.floor(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.floor(Math.min(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2))), (int) Math.ceil(Math.max(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4))));
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x013f, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0149, code lost:
    
        if (((r7 & ((~r7) << 6)) & r20) == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014b, code lost:
    
        r25 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J() {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6.J():void");
    }

    @Override // defpackage.u1
    public final m04 a(View view) {
        return this.x;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(int r21, defpackage.m2 r22, java.lang.String r23, android.os.Bundle r24) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6.c(int, m2, java.lang.String, android.os.Bundle):void");
    }

    public final Rect d(ab4 ab4Var) {
        x82 x82Var = ab4Var.b;
        return F(x82Var.a, x82Var.b, x82Var.c, x82Var.d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00cb, code lost:
    
        if (defpackage.w70.y(r7, r0) == r5) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070 A[Catch: all -> 0x0032, TryCatch #1 {all -> 0x0032, blocks: (B:12:0x002c, B:14:0x0056, B:20:0x0068, B:22:0x0070, B:24:0x0079, B:31:0x0097, B:34:0x00a6, B:38:0x00ae, B:39:0x00b1, B:41:0x00b2, B:48:0x0040, B:50:0x0047, B:26:0x007e, B:28:0x0083, B:30:0x0094), top: B:7:0x0022, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00cb -> B:13:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.pe0 r11) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u6.e(pe0):java.lang.Object");
    }

    public final boolean f(boolean z, int i, long j) {
        gb4 gb4Var;
        int i2;
        if (x92.j(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            r82 l = l();
            if (!qc3.c(j, 9205357640488583168L) && (((9223372034707292159L & j) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                if (z) {
                    gb4Var = db4.v;
                } else {
                    if (z) {
                        kp.r();
                        return false;
                    }
                    gb4Var = db4.u;
                }
                Object[] objArr = l.c;
                long[] jArr = l.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    boolean z2 = false;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = 8;
                            int i5 = 8 - ((~(i3 - length)) >>> 31);
                            int i6 = 0;
                            while (i6 < i5) {
                                if ((255 & j2) < 128) {
                                    ab4 ab4Var = (ab4) objArr[(i3 << 3) + i6];
                                    x82 x82Var = ab4Var.b;
                                    float f = x82Var.a;
                                    i2 = i4;
                                    float f2 = x82Var.b;
                                    float f3 = x82Var.c;
                                    float f4 = x82Var.d;
                                    float intBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                                    float intBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
                                    if ((intBitsToFloat2 < f4) & (intBitsToFloat >= f) & (intBitsToFloat < f3) & (intBitsToFloat2 >= f2)) {
                                        Object g = ab4Var.a.d.o.g(gb4Var);
                                        if (g == null) {
                                            g = null;
                                        }
                                        p74 p74Var = (p74) g;
                                        if (p74Var != null) {
                                            zf1 zf1Var = p74Var.a;
                                            if (i < 0) {
                                                if (((Number) zf1Var.a()).floatValue() <= 0.0f) {
                                                }
                                                z2 = true;
                                            } else {
                                                if (((Number) zf1Var.a()).floatValue() >= ((Number) p74Var.b.a()).floatValue()) {
                                                }
                                                z2 = true;
                                            }
                                        }
                                    }
                                } else {
                                    i2 = i4;
                                }
                                j2 >>= i2;
                                i6++;
                                i4 = i2;
                            }
                            if (i5 != i4) {
                                return z2;
                            }
                        }
                        if (i3 == length) {
                            return z2;
                        }
                        i3++;
                    }
                }
            }
        }
        return false;
    }

    public final void g() {
        Trace.beginSection("Compose:semantics:sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (o()) {
                u(this.r.getSemanticsOwner().a(), this.V);
            }
            Trace.endSection();
            Trace.beginSection("Compose:semantics:sendSemanticsPropertyChangeEvents");
            try {
                A(l());
                Trace.endSection();
                Trace.beginSection("Compose:semantics:updateSemanticsNodesCopyAndPanes");
                try {
                    J();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent h(int i, int i2) {
        ab4 ab4Var;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        n6 n6Var = this.r;
        obtain.setPackageName(n6Var.getContext().getPackageName());
        obtain.setSource(n6Var, i);
        if (o() && (ab4Var = (ab4) l().b(i)) != null) {
            ya4 ya4Var = ab4Var.a;
            obtain.setPassword(ya4Var.d.o.c(db4.L));
            Object g = ya4Var.d.o.g(db4.n);
            if (g == null) {
                g = null;
            }
            zj6.b(obtain, x92.j(g, Boolean.TRUE));
        }
        return obtain;
    }

    public final AccessibilityEvent i(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent h = h(i, 8192);
        if (num != null) {
            h.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            h.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            h.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            h.getText().add(charSequence);
        }
        return h;
    }

    public final int j(ya4 ya4Var) {
        ta4 ta4Var = ya4Var.d;
        if (!ta4Var.o.c(db4.a)) {
            gb4 gb4Var = db4.F;
            if (ta4Var.o.c(gb4Var)) {
                return (int) (((aw4) ta4Var.e(gb4Var)).a & 4294967295L);
            }
        }
        return this.H;
    }

    public final int k(ya4 ya4Var) {
        ta4 ta4Var = ya4Var.d;
        if (!ta4Var.o.c(db4.a)) {
            gb4 gb4Var = db4.F;
            if (ta4Var.o.c(gb4Var)) {
                return (int) (((aw4) ta4Var.e(gb4Var)).a >> 32);
            }
        }
        return this.H;
    }

    public final r82 l() {
        if (this.L) {
            byte b = 0;
            this.L = false;
            n6 n6Var = this.r;
            int i = 1;
            this.N = kp0.B(n6Var.getSemanticsOwner(), new j1(1 == true ? 1 : 0));
            if (o()) {
                s73 s73Var = this.N;
                Resources resources = n6Var.getContext().getResources();
                q73 q73Var = this.P;
                q73Var.a();
                q73 q73Var2 = this.Q;
                q73Var2.a();
                ab4 ab4Var = (ab4) s73Var.b(-1);
                ya4 ya4Var = ab4Var != null ? ab4Var.a : null;
                ya4Var.getClass();
                ArrayList b2 = ib4.b(ya4Var, new w((Object) s73Var, (byte) 6), new v6(resources, b), w70.Q(ya4Var));
                int size = b2.size() - 1;
                if (1 <= size) {
                    while (true) {
                        int i2 = ((ya4) b2.get(i - 1)).f;
                        int i3 = ((ya4) b2.get(i)).f;
                        q73Var.f(i2, i3);
                        q73Var2.f(i3, i2);
                        if (i == size) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.N;
    }

    public final vy3 n(ya4 ya4Var, Rect rect, pf4 pf4Var) {
        t6 t6Var = new t6(pf4Var);
        gl2 gl2Var = ya4Var.c;
        f53 f53Var = gl2Var.T.f;
        fr0 fr0Var = null;
        if ((f53Var.r & 8) != 0) {
            loop0: while (true) {
                if (f53Var == null) {
                    break;
                }
                if ((f53Var.q & 8) != 0) {
                    f53 f53Var2 = f53Var;
                    z83 z83Var = null;
                    while (f53Var2 != null) {
                        if (f53Var2 instanceof wa4) {
                            ((wa4) f53Var2).w0(t6Var);
                            if (t6Var.a()) {
                                fr0Var = f53Var2;
                                break loop0;
                            }
                        } else if ((f53Var2.q & 8) != 0 && (f53Var2 instanceof gr0)) {
                            int i = 0;
                            for (f53 f53Var3 = ((gr0) f53Var2).D; f53Var3 != null; f53Var3 = f53Var3.t) {
                                if ((f53Var3.q & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        f53Var2 = f53Var3;
                                    } else {
                                        if (z83Var == null) {
                                            z83Var = new z83(new f53[16]);
                                        }
                                        if (f53Var2 != null) {
                                            z83Var.b(f53Var2);
                                            f53Var2 = null;
                                        }
                                        z83Var.b(f53Var3);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        f53Var2 = x92.O(z83Var);
                    }
                }
                if ((f53Var.r & 8) == 0) {
                    break;
                }
                f53Var = f53Var.t;
            }
        }
        fr0 fr0Var2 = (wa4) fr0Var;
        if (fr0Var2 == null || !((f53) fr0Var2).o.B) {
            return w70.p(gl2Var.T.d, false);
        }
        cb3 W = x92.W(fr0Var2);
        vy3 N = w70.B(W).N(W, false);
        Rect F = F(N.a, N.b, N.c, N.d);
        float f = F.left - rect.left;
        float f2 = F.top - rect.top;
        return new vy3(f, f2, F.width() + f, F.height() + f2);
    }

    public final boolean o() {
        AccessibilityManager accessibilityManager = this.u;
        if (!accessibilityManager.isEnabled()) {
            return false;
        }
        List<AccessibilityServiceInfo> list = this.w;
        if (list == null) {
            list = accessibilityManager.getEnabledAccessibilityServiceList(-1);
            this.w = list;
        }
        return !list.isEmpty();
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.w = null;
    }

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.w = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        AccessibilityManager accessibilityManager = this.u;
        if (accessibilityManager.isEnabled()) {
            this.w = null;
        }
        accessibilityManager.addAccessibilityStateChangeListener(this);
        accessibilityManager.addTouchExplorationStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        Handler handler = this.r.getHandler();
        handler.getClass();
        handler.removeCallbacks(this.Y);
        AccessibilityManager accessibilityManager = this.u;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        accessibilityManager.removeTouchExplorationStateChangeListener(this);
    }

    public final void p(gl2 gl2Var) {
        if (this.J.add(gl2Var)) {
            this.K.c(t45.a);
        }
    }

    public final int t(int i) {
        if (i == this.r.getSemanticsOwner().a().f) {
            return -1;
        }
        return i;
    }

    public final void u(ya4 ya4Var, za4 za4Var) {
        List i;
        List i2;
        int[] iArr = a92.a;
        t73 t73Var = new t73();
        i = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
        gl2 gl2Var = ya4Var.c;
        int size = i.size();
        for (int i3 = 0; i3 < size; i3++) {
            ya4 ya4Var2 = (ya4) i.get(i3);
            r82 l = l();
            int i4 = ya4Var2.f;
            if (l.a(i4)) {
                if (!za4Var.b.c(i4)) {
                    p(gl2Var);
                    return;
                }
                t73Var.a(i4);
            }
        }
        t73 t73Var2 = za4Var.b;
        int[] iArr2 = t73Var2.b;
        long[] jArr = t73Var2.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j = jArr[i5];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i5 - length)) >>> 31);
                    for (int i7 = 0; i7 < i6; i7++) {
                        if ((255 & j) < 128 && !t73Var.c(iArr2[(i5 << 3) + i7])) {
                            p(gl2Var);
                            return;
                        }
                        j >>= 8;
                    }
                    if (i6 != 8) {
                        break;
                    }
                }
                if (i5 == length) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        i2 = ya4Var.i((r3 & 1) != 0 ? !ya4Var.b : false, (r3 & 2) == 0);
        int size2 = i2.size();
        for (int i8 = 0; i8 < size2; i8++) {
            ya4 ya4Var3 = (ya4) i2.get(i8);
            za4 za4Var2 = (za4) this.U.b(ya4Var3.f);
            if (za4Var2 != null && l().a(ya4Var3.f)) {
                u(ya4Var3, za4Var2);
            }
        }
    }

    public final boolean v(AccessibilityEvent accessibilityEvent) {
        if (!o()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.C = true;
        }
        try {
            return ((Boolean) this.t.k(accessibilityEvent)).booleanValue();
        } finally {
            this.C = false;
        }
    }

    public final boolean w(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !o()) {
            return false;
        }
        AccessibilityEvent h = h(i, i2);
        if (num != null) {
            h.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            h.setContentDescription(at2.a(list, ",", null, 62));
        }
        return v(h);
    }

    public final void y(int i, int i2, String str) {
        AccessibilityEvent h = h(t(i), 32);
        h.setContentChangeTypes(i2);
        if (str != null) {
            h.getText().add(str);
        }
        v(h);
    }

    public final void z(int i) {
        r6 r6Var = this.M;
        if (r6Var != null) {
            if (i != r6Var.d().f) {
                return;
            }
            if (SystemClock.uptimeMillis() - r6Var.f() <= 1000) {
                AccessibilityEvent h = h(t(r6Var.d().f), 131072);
                h.setFromIndex(r6Var.b());
                h.setToIndex(r6Var.e());
                h.setAction(r6Var.a());
                h.setMovementGranularity(r6Var.c());
                h.getText().add(m(r6Var.d()));
                v(h);
            }
        }
        this.M = null;
    }
}
