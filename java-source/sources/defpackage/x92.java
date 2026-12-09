package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public abstract class x92 {
    public static final rx0 a;
    public static final lp b;
    public static final c53 e;
    public static final g70 f;
    public static final lp c = new lp(0);
    public static final za6 d = new za6(11);
    public static final za6 g = new za6(15);
    public static final cb h = new cb(2);
    public static final StackTraceElement[] i = new StackTraceElement[0];
    public static final m04 j = new m04((Object) "NO_VALUE", (byte) 23);
    public static final g70 k = new g70(22);

    static {
        byte b2 = 1;
        a = new rx0(b2);
        b = new lp(b2);
        byte b3 = 12;
        e = new c53(b3);
        f = new g70(b3);
    }

    public static final Paint A(aa aaVar) {
        if (aaVar == null) {
            g72.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + fz3.a(aaVar.getClass()).b());
        }
        return aaVar.a;
    }

    public static final Object B(ta4 ta4Var, gb4 gb4Var) {
        Object g2 = ta4Var.o.g(gb4Var);
        if (g2 == null) {
            return null;
        }
        return g2;
    }

    public static final int C(int i2, int i3, int i4) {
        if (i4 > 0) {
            if (i2 < i3) {
                int i5 = i3 % i4;
                if (i5 < 0) {
                    i5 += i4;
                }
                int i6 = i2 % i4;
                if (i6 < 0) {
                    i6 += i4;
                }
                int i7 = (i5 - i6) % i4;
                if (i7 < 0) {
                    i7 += i4;
                }
                return i3 - i7;
            }
        } else {
            if (i4 >= 0) {
                kp.q("Step is zero.");
                return 0;
            }
            if (i2 > i3) {
                int i8 = -i4;
                int i9 = i2 % i8;
                if (i9 < 0) {
                    i9 += i8;
                }
                int i10 = i3 % i8;
                if (i10 < 0) {
                    i10 += i8;
                }
                int i11 = (i9 - i10) % i8;
                if (i11 < 0) {
                    i11 += i8;
                }
                return i11 + i3;
            }
        }
        return i3;
    }

    public static final i70 D(c85 c85Var) {
        i70 i70Var;
        c85Var.getClass();
        synchronized (k) {
            i70Var = (i70) c85Var.V("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (i70Var == null) {
                rh0 rh0Var = p31.o;
                try {
                    lq0 lq0Var = vw0.a;
                    rh0Var = i13.a.t;
                } catch (IllegalStateException | qb3 unused) {
                }
                i70 i70Var2 = new i70(rh0Var.l(aq4.a()));
                c85Var.T("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", i70Var2);
                i70Var = i70Var2;
            }
        }
        return i70Var;
    }

    public static final void E(xk2 xk2Var) {
        X(xk2Var).E();
    }

    public static final g53 F(g53 g53Var, zc2 zc2Var, io2 io2Var, li3 li3Var, boolean z) {
        return g53Var.f(new lo2(zc2Var, io2Var, li3Var, z));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long G(long r19, long r21, float r23) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x92.G(long, long, float):long");
    }

    public static final float H(long j2) {
        q80 e2 = b80.e(j2);
        if (!b33.F(e2.b, 12884901888L)) {
            g72.a("The specified color must be encoded in an RGB color space. The supplied color space is ".concat(b33.f0(e2.b)));
        }
        c34 c34Var = ((g34) e2).p;
        double c2 = c34Var.c(b80.g(j2));
        float c3 = (float) ((c34Var.c(b80.d(j2)) * 0.0722d) + (c34Var.c(b80.f(j2)) * 0.7152d) + (c2 * 0.2126d));
        if (c3 < 0.0f) {
            c3 = 0.0f;
        }
        if (c3 > 1.0f) {
            return 1.0f;
        }
        return c3;
    }

    public static xi4 I(xi4 xi4Var) {
        if (xi4Var instanceof b25) {
            b25 b25Var = (b25) xi4Var;
            if (b25Var.t == ho4.a()) {
                b25Var.r = null;
                return xi4Var;
            }
        }
        if (xi4Var instanceof c25) {
            c25 c25Var = (c25) xi4Var;
            if (c25Var.i == ho4.a()) {
                c25Var.h = null;
                return xi4Var;
            }
        }
        xi4 e2 = ej4.e(xi4Var, null, false);
        e2.j();
        return e2;
    }

    public static final rh0 J(ai0 ai0Var, rh0 rh0Var) {
        rh0 v = v(ai0Var.j(), rh0Var, true);
        lq0 lq0Var = vw0.a;
        return (v == lq0Var || v.q(za6.p) != null) ? v : v.l(lq0Var);
    }

    public static Object K(mv0 mv0Var, zf1 zf1Var) {
        xi4 b25Var;
        xi4 xi4Var = (xi4) ej4.b.h();
        if (xi4Var instanceof b25) {
            b25 b25Var2 = (b25) xi4Var;
            if (b25Var2.t == ho4.a()) {
                bg1 bg1Var = b25Var2.r;
                bg1 bg1Var2 = b25Var2.s;
                try {
                    ((b25) xi4Var).r = ej4.i(mv0Var, bg1Var, true);
                    ((b25) xi4Var).s = bg1Var2;
                    return zf1Var.a();
                } finally {
                    b25Var2.r = bg1Var;
                    b25Var2.s = bg1Var2;
                }
            }
        }
        if (xi4Var == null || (xi4Var instanceof v83)) {
            b25Var = new b25(xi4Var instanceof v83 ? (v83) xi4Var : null, mv0Var, null, true, false);
        } else {
            b25Var = xi4Var.u(mv0Var);
        }
        try {
            xi4 j2 = b25Var.j();
            try {
                Object a2 = zf1Var.a();
                xi4.q(j2);
                b25Var.c();
                return a2;
            } catch (Throwable th) {
                xi4.q(j2);
                throw th;
            }
        } catch (Throwable th2) {
            b25Var.c();
            throw th2;
        }
    }

    public static void L(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float f2 = (i2 - i4) / 2.0f;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i8;
        }
    }

    public static void M(int i2, int[] iArr, int[] iArr2, boolean z) {
        if (iArr.length == 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float max = (i2 - i4) / Math.max(iArr.length - 1, 1);
        float f2 = (z && iArr.length == 1) ? max : 0.0f;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i6 = iArr[length];
                iArr2[length] = Math.round(f2);
                f2 += i6 + max;
            }
            return;
        }
        int length2 = iArr.length;
        int i7 = 0;
        while (i3 < length2) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f2);
            f2 += i8 + max;
            i3++;
            i7++;
        }
    }

    public static void N(int i2, int[] iArr, int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = (i2 - i4) / (iArr.length + 1);
        if (z) {
            float f2 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i6 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f3 = length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f3);
            f3 += i8 + length;
            i3++;
            i7++;
        }
    }

    public static final f53 O(z83 z83Var) {
        int i2;
        if (z83Var == null || (i2 = z83Var.q) == 0) {
            return null;
        }
        return (f53) z83Var.k(i2 - 1);
    }

    public static n43 P(MappedByteBuffer mappedByteBuffer) {
        long j2;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i2 = duplicate.getShort() & 65535;
        if (i2 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                j2 = -1;
                break;
            }
            int i4 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j2 = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i4) {
                break;
            }
            i3++;
        }
        if (j2 != -1) {
            duplicate.position(duplicate.position() + ((int) (j2 - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j3 = duplicate.getInt() & 4294967295L;
            for (int i5 = 0; i5 < j3; i5++) {
                int i6 = duplicate.getInt();
                long j4 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i6 || 1701669481 == i6) {
                    duplicate.position((int) (j4 + j2));
                    n43 n43Var = new n43();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    n43Var.r = duplicate;
                    n43Var.o = position;
                    int i7 = position - duplicate.getInt(position);
                    n43Var.p = i7;
                    n43Var.q = ((ByteBuffer) n43Var.r).getShort(i7);
                    return n43Var;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final f85 Q(f85 f85Var, ih1 ih1Var) {
        Context context = (Context) ih1Var.j(e7.b);
        boolean f2 = ih1Var.f(context) | ih1Var.f(f85Var);
        Object P = ih1Var.P();
        if (f2 || P == yb0.a) {
            context.getClass();
            f85Var.getClass();
            while (context instanceof ContextWrapper) {
                if (context instanceof la0) {
                    jn0 jn0Var = (jn0) ((jv1) n63.u((la0) context, jv1.class));
                    P = new lv1(jn0Var.a(), f85Var, new n13(jn0Var.a, jn0Var.b));
                    ih1Var.m0(P);
                } else {
                    context = ((ContextWrapper) context).getBaseContext();
                    context.getClass();
                }
            }
            kp.e(context, "Expected an activity context for creating a HiltViewModelFactory but instead found: ");
            return null;
        }
        return (f85) P;
    }

    public static final void R(fi4 fi4Var, int i2, Object obj) {
        int g2 = fi4Var.g(i2);
        Object[] objArr = fi4Var.c;
        Object obj2 = objArr[g2];
        objArr[g2] = yb0.a;
        if (obj == obj2) {
            return;
        }
        cc0.a("Slot table is out of sync (expected " + obj + ", got " + obj2 + ")");
    }

    public static final void S(List list, int i2, int i3) {
        int u = u(i2, list);
        if (u < 0) {
            u = -(u + 1);
        }
        while (u < list.size() && ((ia2) list.get(u)).b < i3) {
        }
    }

    public static final void T(fr0 fr0Var) {
        n5 m16getAutofillManager;
        gl2 X = X(fr0Var);
        if (X.H || (m16getAutofillManager = ((n6) jl2.a(X)).m16getAutofillManager()) == null) {
            return;
        }
        Rect rect = m16getAutofillManager.t;
        xy3 xy3Var = m16getAutofillManager.r;
        gl2 gl2Var = (gl2) xy3Var.a.b(X.p);
        if (gl2Var == null || gl2Var.u == -4) {
            return;
        }
        v73 v73Var = xy3Var.c;
        int d2 = xy3Var.d(gl2Var);
        long[] jArr = (long[]) v73Var.b;
        long j2 = jArr[d2];
        long j3 = jArr[d2 + 1];
        rect.set((int) (j2 >> 32), (int) j2, (int) (j3 >> 32), (int) j3);
        m16getAutofillManager.o.t().requestAutofill(m16getAutofillManager.q, X.p, rect);
    }

    public static final cb3 U(fr0 fr0Var, int i2) {
        cb3 cb3Var = ((f53) fr0Var).o.v;
        cb3Var.getClass();
        if (cb3Var.k1() != fr0Var || !db3.g(i2)) {
            return cb3Var;
        }
        cb3 cb3Var2 = cb3Var.J;
        cb3Var2.getClass();
        return cb3Var2;
    }

    public static final rt1 V(f53 f53Var) {
        return ((n6) Y(f53Var)).getGraphicsContext();
    }

    public static final cb3 W(fr0 fr0Var) {
        if (!((f53) fr0Var).o.B) {
            h72.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        cb3 U = U(fr0Var, 2);
        if (!U.k1().B) {
            h72.b("LayoutCoordinates is not attached.");
        }
        return U;
    }

    public static final gl2 X(fr0 fr0Var) {
        cb3 cb3Var = ((f53) fr0Var).o.v;
        if (cb3Var != null) {
            return cb3Var.I;
        }
        throw ru3.d("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final wj3 Y(fr0 fr0Var) {
        wj3 wj3Var = X(fr0Var).B;
        if (wj3Var != null) {
            return wj3Var;
        }
        throw ru3.d("This node does not have an owner.");
    }

    public static void Z(xi4 xi4Var, xi4 xi4Var2, bg1 bg1Var) {
        if (xi4Var != xi4Var2) {
            xi4Var2.getClass();
            xi4.q(xi4Var);
            xi4Var2.c();
        } else if (xi4Var instanceof b25) {
            ((b25) xi4Var).r = bg1Var;
        } else if (xi4Var instanceof c25) {
            ((c25) xi4Var).h = bg1Var;
        } else {
            kp.l(xi4Var, "Non-transparent snapshot was reused: ");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final long a(float r21, float r22, float r23, float r24, defpackage.q80 r25) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x92.a(float, float, float, float, q80):long");
    }

    public static void a0(RuntimeException runtimeException, String str) {
        StackTraceElement[] stackTrace = runtimeException.getStackTrace();
        int length = stackTrace.length;
        int i2 = -1;
        for (int i3 = 0; i3 < length; i3++) {
            if (str.equals(stackTrace[i3].getClassName())) {
                i2 = i3;
            }
        }
        runtimeException.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i2 + 1, length));
    }

    public static final long b(int i2) {
        long j2 = i2 << 32;
        int i3 = b80.m;
        return j2;
    }

    public static final void b0(Object[] objArr, long j2, Object obj) {
        objArr[((int) j2) & (objArr.length - 1)] = obj;
    }

    public static final long c(long j2) {
        long j3 = j2 << 32;
        int i2 = b80.m;
        return j3;
    }

    public static final void c0(ei3 ei3Var, int i2, Object obj) {
        ei3Var.k[(ei3Var.l - ei3Var.g[ei3Var.h - 1].b) + i2] = obj;
    }

    public static long d(int i2, int i3, int i4) {
        return b(((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255));
    }

    public static final void d0(ei3 ei3Var, int i2, Object obj, int i3, Object obj2) {
        int i4 = ei3Var.l - ei3Var.g[ei3Var.h - 1].b;
        Object[] objArr = ei3Var.k;
        objArr[i2 + i4] = obj;
        objArr[i4 + i3] = obj2;
    }

    public static final void e(ab0 ab0Var, ih1 ih1Var, int i2) {
        ih1Var.e0(-709502251);
        if (ih1Var.U(i2 & 1, (i2 & 3) != 2)) {
            ww3 ww3Var = y54.a;
            Object obj = (w54) ih1Var.j(ww3Var);
            ih1Var.d0(1967007413);
            Object[] objArr = new Object[0];
            Object P = ih1Var.P();
            Object obj2 = yb0.a;
            if (P == obj2) {
                P = new ut2((byte) 14);
                ih1Var.m0(P);
            }
            u54 u54Var = (u54) ux5.E(objArr, u54.s, (zf1) P, ih1Var, 384);
            u54Var.q = (w54) ih1Var.j(ww3Var);
            ih1Var.q(false);
            Object[] objArr2 = {obj};
            byte b2 = 15;
            f44 f44Var = new f44(new eb0(b2), new v4(obj, u54Var, (byte) 6), b2);
            boolean h2 = ih1Var.h(obj) | ih1Var.h(u54Var);
            Object P2 = ih1Var.P();
            if (h2 || P2 == obj2) {
                P2 = new ic(obj, u54Var, (byte) 9);
                ih1Var.m0(P2);
            }
            Object obj3 = (fp2) ux5.E(objArr2, f44Var, (zf1) P2, ih1Var, 0);
            b33.a(ww3Var.a(obj3), d7.I(-412824043, new c00(ab0Var, obj3, (byte) 7), ih1Var), ih1Var, 56);
        } else {
            ih1Var.X();
        }
        ey3 u = ih1Var.u();
        if (u != null) {
            u.d = new ej1(ab0Var, i2);
        }
    }

    public static final void e0(ei3 ei3Var, Object obj, Object obj2, Object obj3) {
        int i2 = ei3Var.l - ei3Var.g[ei3Var.h - 1].b;
        Object[] objArr = ei3Var.k;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        objArr[i2 + 2] = obj3;
    }

    public static bg4 f(int i2, int i3, b10 b10Var) {
        int i4 = (i3 & 1) != 0 ? 0 : 1;
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        int i5 = i3 & 4;
        b10 b10Var2 = b10.o;
        if (i5 != 0) {
            b10Var = b10Var2;
        }
        if (i2 < 0) {
            k64.a(ru3.j(i2, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i4 <= 0 && i2 <= 0 && b10Var != b10Var2) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + b10Var).toString());
        }
        int i6 = i2 + i4;
        if (i6 < 0) {
            i6 = Integer.MAX_VALUE;
        }
        return new bg4(i4, i6, b10Var);
    }

    public static final void f0(c44 c44Var) {
        if (((AtomicBoolean) c44Var.g.q).get()) {
            kp.w("Database is closed");
        }
    }

    public static final aa g() {
        return new aa(new Paint(7));
    }

    public static void g0(String str) {
        u90 u90Var = new u90(ru3.o("lateinit property ", str, " has not been initialized"), (byte) 5);
        a0(u90Var, x92.class.getName());
        throw u90Var;
    }

    public static final void h(z83 z83Var, f53 f53Var) {
        z83 z = X(f53Var).z();
        int i2 = z.q - 1;
        Object[] objArr = z.o;
        if (i2 < objArr.length) {
            while (i2 >= 0) {
                z83Var.b(((gl2) objArr[i2]).T.f);
                i2--;
            }
        }
    }

    public static final int h0(long j2) {
        float[] fArr = s80.a;
        return (int) (b80.a(j2, s80.e) >>> 32);
    }

    public static final g53 i(g53 g53Var, float f2) {
        return f2 == 1.0f ? g53Var : n63.D(g53Var, f2, null, 1044475);
    }

    public static final void i0(List list, ha haVar) {
        Path path;
        Path path2;
        int i2;
        float f2;
        int i3;
        co3 co3Var;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        List list2 = list;
        ha haVar2 = haVar;
        Path path3 = haVar2.a;
        Path.FillType fillType = path3.getFillType();
        Path.FillType fillType2 = Path.FillType.EVEN_ODD;
        boolean z = fillType == fillType2;
        path3.rewind();
        if (!z) {
            fillType2 = Path.FillType.WINDING;
        }
        path3.setFillType(fillType2);
        co3 co3Var2 = list2.isEmpty() ? kn3.c : (co3) list2.get(0);
        int size = list2.size();
        float f14 = 0.0f;
        int i4 = 0;
        float f15 = 0.0f;
        float f16 = 0.0f;
        float f17 = 0.0f;
        float f18 = 0.0f;
        float f19 = 0.0f;
        float f20 = 0.0f;
        while (i4 < size) {
            co3 co3Var3 = (co3) list2.get(i4);
            if (co3Var3 instanceof kn3) {
                haVar2.d();
                path2 = path3;
                i2 = size;
                f2 = f14;
                i3 = i4;
                co3Var = co3Var3;
                f15 = f19;
                f17 = f15;
                f16 = f20;
            } else {
                if (co3Var3 instanceof wn3) {
                    wn3 wn3Var = (wn3) co3Var3;
                    float f21 = wn3Var.c;
                    f17 += f21;
                    float f22 = wn3Var.d;
                    f18 += f22;
                    path3.rMoveTo(f21, f22);
                    path2 = path3;
                    i2 = size;
                    f2 = f14;
                    i3 = i4;
                    f19 = f17;
                    f20 = f18;
                } else {
                    if (co3Var3 instanceof on3) {
                        on3 on3Var = (on3) co3Var3;
                        float f23 = on3Var.c;
                        float f24 = on3Var.d;
                        haVar2.h(f23, f24);
                        path2 = path3;
                        f18 = f24;
                        f20 = f18;
                        f17 = f23;
                        f19 = f17;
                    } else {
                        if (co3Var3 instanceof vn3) {
                            vn3 vn3Var = (vn3) co3Var3;
                            float f25 = vn3Var.d;
                            float f26 = vn3Var.c;
                            path3.rLineTo(f26, f25);
                            f17 += f26;
                            f18 += f25;
                        } else if (co3Var3 instanceof nn3) {
                            nn3 nn3Var = (nn3) co3Var3;
                            float f27 = nn3Var.d;
                            float f28 = nn3Var.c;
                            haVar2.g(f28, f27);
                            path2 = path3;
                            f17 = f28;
                            f18 = f27;
                        } else if (co3Var3 instanceof un3) {
                            float f29 = ((un3) co3Var3).c;
                            path3.rLineTo(f29, f14);
                            f17 += f29;
                        } else if (co3Var3 instanceof mn3) {
                            float f30 = ((mn3) co3Var3).c;
                            haVar2.g(f30, f18);
                            path2 = path3;
                            f17 = f30;
                        } else if (co3Var3 instanceof ao3) {
                            float f31 = ((ao3) co3Var3).c;
                            path3.rLineTo(f14, f31);
                            f18 += f31;
                        } else if (co3Var3 instanceof bo3) {
                            float f32 = ((bo3) co3Var3).c;
                            haVar2.g(f17, f32);
                            path2 = path3;
                            f18 = f32;
                        } else {
                            if (co3Var3 instanceof tn3) {
                                tn3 tn3Var = (tn3) co3Var3;
                                path3.rCubicTo(tn3Var.c, tn3Var.d, tn3Var.e, tn3Var.f, tn3Var.g, tn3Var.h);
                                path = path3;
                                float f33 = tn3Var.e + f17;
                                float f34 = tn3Var.f + f18;
                                f17 += tn3Var.g;
                                f18 += tn3Var.h;
                                f15 = f33;
                                f16 = f34;
                            } else {
                                path = path3;
                                if (co3Var3 instanceof ln3) {
                                    ln3 ln3Var = (ln3) co3Var3;
                                    haVar2.e(ln3Var.c, ln3Var.d, ln3Var.e, ln3Var.f, ln3Var.g, ln3Var.h);
                                    f8 = ln3Var.e;
                                    f9 = ln3Var.f;
                                    f10 = ln3Var.g;
                                    f11 = ln3Var.h;
                                } else {
                                    if (co3Var3 instanceof yn3) {
                                        if (co3Var2.a) {
                                            f13 = f18 - f16;
                                            f12 = f17 - f15;
                                        } else {
                                            f12 = f14;
                                            f13 = f12;
                                        }
                                        yn3 yn3Var = (yn3) co3Var3;
                                        path.rCubicTo(f12, f13, yn3Var.c, yn3Var.d, yn3Var.e, yn3Var.f);
                                        f5 = yn3Var.c + f17;
                                        f6 = yn3Var.d + f18;
                                        f17 += yn3Var.e;
                                        f18 += yn3Var.f;
                                    } else if (co3Var3 instanceof qn3) {
                                        if (co3Var2.a) {
                                            f17 = (f17 * 2.0f) - f15;
                                            f18 = (2.0f * f18) - f16;
                                        }
                                        qn3 qn3Var = (qn3) co3Var3;
                                        haVar.e(f17, f18, qn3Var.c, qn3Var.d, qn3Var.e, qn3Var.f);
                                        f8 = qn3Var.c;
                                        f9 = qn3Var.d;
                                        f10 = qn3Var.e;
                                        f11 = qn3Var.f;
                                    } else {
                                        if (co3Var3 instanceof xn3) {
                                            xn3 xn3Var = (xn3) co3Var3;
                                            float f35 = xn3Var.f;
                                            float f36 = xn3Var.e;
                                            float f37 = xn3Var.d;
                                            float f38 = xn3Var.c;
                                            path.rQuadTo(f38, f37, f36, f35);
                                            f8 = f38 + f17;
                                            f7 = f37 + f18;
                                            f17 += f36;
                                            f18 += f35;
                                        } else if (co3Var3 instanceof pn3) {
                                            pn3 pn3Var = (pn3) co3Var3;
                                            float f39 = pn3Var.f;
                                            float f40 = pn3Var.e;
                                            f7 = pn3Var.d;
                                            f8 = pn3Var.c;
                                            path.quadTo(f8, f7, f40, f39);
                                            f18 = f39;
                                            f17 = f40;
                                        } else if (co3Var3 instanceof zn3) {
                                            if (co3Var2.b) {
                                                f3 = f17 - f15;
                                                f4 = f18 - f16;
                                            } else {
                                                f3 = f14;
                                                f4 = f3;
                                            }
                                            zn3 zn3Var = (zn3) co3Var3;
                                            float f41 = zn3Var.d;
                                            float f42 = zn3Var.c;
                                            path.rQuadTo(f3, f4, f42, f41);
                                            f5 = f3 + f17;
                                            f6 = f4 + f18;
                                            f17 += f42;
                                            f18 += f41;
                                        } else if (co3Var3 instanceof rn3) {
                                            if (co3Var2.b) {
                                                f17 = (f17 * 2.0f) - f15;
                                                f18 = (2.0f * f18) - f16;
                                            }
                                            rn3 rn3Var = (rn3) co3Var3;
                                            float f43 = rn3Var.d;
                                            float f44 = rn3Var.c;
                                            path.quadTo(f17, f18, f44, f43);
                                            path2 = path;
                                            i2 = size;
                                            f2 = f14;
                                            i3 = i4;
                                            f15 = f17;
                                            f16 = f18;
                                            co3Var = co3Var3;
                                            f17 = f44;
                                            f18 = f43;
                                            i4 = i3 + 1;
                                            haVar2 = haVar;
                                            co3Var2 = co3Var;
                                            path3 = path2;
                                            size = i2;
                                            f14 = f2;
                                            list2 = list;
                                        } else if (co3Var3 instanceof sn3) {
                                            sn3 sn3Var = (sn3) co3Var3;
                                            float f45 = sn3Var.h + f17;
                                            float f46 = sn3Var.i + f18;
                                            co3Var = co3Var3;
                                            i3 = i4;
                                            path2 = path;
                                            f2 = 0.0f;
                                            i2 = size;
                                            t(haVar, f17, f18, f45, f46, sn3Var.c, sn3Var.d, sn3Var.e, sn3Var.f, sn3Var.g);
                                            f15 = f45;
                                            f17 = f15;
                                            f16 = f46;
                                        } else {
                                            path2 = path;
                                            i2 = size;
                                            f2 = f14;
                                            i3 = i4;
                                            co3Var = co3Var3;
                                            if (!(co3Var instanceof jn3)) {
                                                kp.r();
                                                return;
                                            }
                                            jn3 jn3Var = (jn3) co3Var;
                                            t(haVar, f17, f18, jn3Var.a(), jn3Var.b(), jn3Var.c(), jn3Var.e(), jn3Var.d(), jn3Var.f(), jn3Var.g());
                                            f15 = jn3Var.a();
                                            f17 = f15;
                                            f16 = jn3Var.b();
                                        }
                                        f16 = f7;
                                        path2 = path;
                                        i2 = size;
                                        f2 = f14;
                                        i3 = i4;
                                        co3Var = co3Var3;
                                        f15 = f8;
                                        i4 = i3 + 1;
                                        haVar2 = haVar;
                                        co3Var2 = co3Var;
                                        path3 = path2;
                                        size = i2;
                                        f14 = f2;
                                        list2 = list;
                                    }
                                    f15 = f5;
                                    f16 = f6;
                                }
                                f16 = f9;
                                f17 = f10;
                                f18 = f11;
                                path2 = path;
                                i2 = size;
                                f2 = f14;
                                i3 = i4;
                                co3Var = co3Var3;
                                f15 = f8;
                                i4 = i3 + 1;
                                haVar2 = haVar;
                                co3Var2 = co3Var;
                                path3 = path2;
                                size = i2;
                                f14 = f2;
                                list2 = list;
                            }
                            path2 = path;
                        }
                        path2 = path3;
                    }
                    i2 = size;
                    f2 = f14;
                    i3 = i4;
                }
                co3Var = co3Var3;
                i4 = i3 + 1;
                haVar2 = haVar;
                co3Var2 = co3Var;
                path3 = path2;
                size = i2;
                f14 = f2;
                list2 = list;
            }
            f18 = f16;
            i4 = i3 + 1;
            haVar2 = haVar;
            co3Var2 = co3Var;
            path3 = path2;
            size = i2;
            f14 = f2;
            list2 = list;
        }
    }

    public static boolean j(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    public static final long j0(long j2) {
        return (Float.floatToRawIntBits((int) (j2 & 4294967295L)) & 4294967295L) | (Float.floatToRawIntBits((int) (j2 >> 32)) << 32);
    }

    public static final dh1 k(dh1 dh1Var) {
        if (dh1Var == null) {
            dh1Var = null;
        }
        if (dh1Var != null) {
            return dh1Var;
        }
        cc0.b("Inconsistent composition");
        kp.o();
        return null;
    }

    public static final n45 k0(ne0 ne0Var, rh0 rh0Var, Object obj) {
        n45 n45Var = null;
        if ((ne0Var instanceof ci0) && rh0Var.q(a40.r) != null) {
            ci0 ci0Var = (ci0) ne0Var;
            while (true) {
                if ((ci0Var instanceof rw0) || (ci0Var = ci0Var.d()) == null) {
                    break;
                }
                if (ci0Var instanceof n45) {
                    n45Var = (n45) ci0Var;
                    break;
                }
            }
            if (n45Var != null) {
                n45Var.p0(rh0Var, obj);
            }
        }
        return n45Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final xk2 l(f53 f53Var) {
        if ((f53Var.q & 2) != 0) {
            if (f53Var instanceof xk2) {
                return (xk2) f53Var;
            }
            if (f53Var instanceof gr0) {
                f53 f53Var2 = ((gr0) f53Var).D;
                while (f53Var2 != 0) {
                    if (f53Var2 instanceof xk2) {
                        return (xk2) f53Var2;
                    }
                    f53Var2 = (!(f53Var2 instanceof gr0) || (f53Var2.q & 2) == 0) ? f53Var2.t : ((gr0) f53Var2).D;
                }
            }
        }
        return null;
    }

    public static final Bundle m(dm3... dm3VarArr) {
        Bundle bundle = new Bundle(dm3VarArr.length);
        for (dm3 dm3Var : dm3VarArr) {
            String str = (String) dm3Var.o;
            Object obj = dm3Var.p;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        kp.q(ru3.p("Illegal value array type ", componentType.getCanonicalName(), " for key \"", str, "\""));
                        return null;
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    kp.q(ru3.p("Illegal value type ", obj.getClass().getCanonicalName(), " for key \"", str, "\""));
                    return null;
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static final Object n(ha1 ha1Var, pg1 pg1Var, rq4 rq4Var) {
        int i2 = fb1.a;
        Object b2 = b33.s(new e50(new eb1((lg1) pg1Var, (ne0) null, (byte) 0), ha1Var, p31.o, -2, b10.o), 0).b(ob3.o, rq4Var);
        t45 t45Var = t45.a;
        bi0 bi0Var = bi0.o;
        if (b2 != bi0Var) {
            b2 = t45Var;
        }
        return b2 == bi0Var ? b2 : t45Var;
    }

    public static final void o(bi4 bi4Var, ArrayList arrayList, int i2) {
        boolean l = bi4Var.l(i2);
        int[] iArr = bi4Var.b;
        if (l) {
            arrayList.add(bi4Var.n(i2));
            return;
        }
        int i3 = iArr[(i2 * 5) + 3] + i2;
        for (int i4 = i2 + 1; i4 < i3; i4 += iArr[(i4 * 5) + 3]) {
            o(bi4Var, arrayList, i4);
        }
    }

    public static int p(int i2, int i3) {
        if (i2 < i3) {
            return -1;
        }
        return i2 == i3 ? 0 : 1;
    }

    public static int q(long j2, long j3) {
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    public static final void r(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        kp.m(ru3.n("toIndex (", i2, ") is greater than size (", i3, ")."));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object s(lc0 lc0Var, ww3 ww3Var) {
        if (!((f53) lc0Var).o.B) {
            h72.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        to3 to3Var = (to3) X(lc0Var).P;
        to3Var.getClass();
        return n63.N(to3Var, ww3Var);
    }

    public static final void t(ha haVar, double d2, double d3, double d4, double d5, double d6, double d7, double d8, boolean z, boolean z2) {
        double d9;
        double d10;
        double d11 = d6;
        double d12 = (d8 / 180.0d) * 3.141592653589793d;
        double cos = Math.cos(d12);
        double sin = Math.sin(d12);
        double d13 = ((d3 * sin) + (d2 * cos)) / d11;
        double d14 = ((d3 * cos) + ((-d2) * sin)) / d7;
        double d15 = ((d5 * sin) + (d4 * cos)) / d11;
        double d16 = ((d5 * cos) + ((-d4) * sin)) / d7;
        double d17 = d13 - d15;
        double d18 = d14 - d16;
        double d19 = (d13 + d15) / 2.0d;
        double d20 = (d14 + d16) / 2.0d;
        double d21 = (d18 * d18) + (d17 * d17);
        if (d21 == 0.0d) {
            return;
        }
        double d22 = (1.0d / d21) - 0.25d;
        if (d22 < 0.0d) {
            double sqrt = (float) (Math.sqrt(d21) / 1.99999d);
            t(haVar, d2, d3, d4, d5, d11 * sqrt, d7 * sqrt, d8, z, z2);
            return;
        }
        double sqrt2 = Math.sqrt(d22);
        double d23 = d17 * sqrt2;
        double d24 = sqrt2 * d18;
        if (z == z2) {
            d9 = d19 - d24;
            d10 = d20 + d23;
        } else {
            d9 = d19 + d24;
            d10 = d20 - d23;
        }
        double atan2 = Math.atan2(d14 - d10, d13 - d9);
        double atan22 = Math.atan2(d16 - d10, d15 - d9) - atan2;
        if (z2 != (atan22 >= 0.0d)) {
            atan22 = atan22 > 0.0d ? atan22 - 6.283185307179586d : atan22 + 6.283185307179586d;
        }
        double d25 = d9 * d11;
        double d26 = d10 * d7;
        double d27 = (d25 * cos) - (d26 * sin);
        double d28 = (d26 * cos) + (d25 * sin);
        int ceil = (int) Math.ceil(Math.abs((atan22 * 4.0d) / 3.141592653589793d));
        double cos2 = Math.cos(d12);
        double sin2 = Math.sin(d12);
        double cos3 = Math.cos(atan2);
        double sin3 = Math.sin(atan2);
        double d29 = -d11;
        double d30 = d29 * cos2;
        double d31 = d7 * sin2;
        double d32 = (d30 * sin3) - (d31 * cos3);
        double d33 = d29 * sin2;
        double d34 = d7 * cos2;
        double d35 = (cos3 * d34) + (sin3 * d33);
        double d36 = atan22 / ceil;
        double d37 = atan2;
        double d38 = d32;
        int i2 = 0;
        double d39 = d35;
        double d40 = d3;
        while (i2 < ceil) {
            double d41 = d37 + d36;
            double sin4 = Math.sin(d41);
            double cos4 = Math.cos(d41);
            int i3 = ceil;
            double d42 = (((d11 * cos2) * cos4) + d27) - (d31 * sin4);
            double d43 = (d34 * sin4) + (d11 * sin2 * cos4) + d28;
            double d44 = (d30 * sin4) - (d31 * cos4);
            double d45 = (cos4 * d34) + (sin4 * d33);
            double d46 = d41 - d37;
            double tan = Math.tan(d46 / 2.0d);
            double sqrt3 = ((Math.sqrt(((tan * 3.0d) * tan) + 4.0d) - 1.0d) * Math.sin(d46)) / 3.0d;
            haVar.e((float) ((d38 * sqrt3) + d2), (float) ((d39 * sqrt3) + d40), (float) (d42 - (sqrt3 * d44)), (float) (d43 - (sqrt3 * d45)), (float) d42, (float) d43);
            d36 = d36;
            d2 = d42;
            i2++;
            d33 = d33;
            sin2 = sin2;
            d27 = d27;
            d37 = d41;
            d39 = d45;
            d38 = d44;
            ceil = i3;
            d40 = d43;
            d11 = d6;
        }
    }

    public static final int u(int i2, List list) {
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int p = p(((ia2) list.get(i4)).b, i2);
            if (p < 0) {
                i3 = i4 + 1;
            } else {
                if (p <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final rh0 v(rh0 rh0Var, rh0 rh0Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        byte b2 = 7;
        boolean booleanValue = ((Boolean) rh0Var.t(new eb0(b2), bool)).booleanValue();
        boolean booleanValue2 = ((Boolean) rh0Var2.t(new eb0(b2), bool)).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return rh0Var.l(rh0Var2);
        }
        eb0 eb0Var = new eb0((byte) 8);
        p31 p31Var = p31.o;
        rh0 rh0Var3 = (rh0) rh0Var.t(eb0Var, p31Var);
        Object obj = rh0Var2;
        if (booleanValue2) {
            obj = rh0Var2.t(new eb0((byte) 9), p31Var);
        }
        return rh0Var3.l((rh0) obj);
    }

    public static final ha1 w(yf4 yf4Var, rh0 rh0Var, int i2, b10 b10Var) {
        return ((i2 == 0 || i2 == -3) && b10Var == b10.o) ? yf4Var : new a50(yf4Var, rh0Var, i2, b10Var);
    }

    public static xi4 x() {
        return (xi4) ej4.b.h();
    }

    public static Set y() {
        try {
            Object invoke = Class.forName("android.text.EmojiConsistency").getMethod("getEmojiConsistencySet", null).invoke(null, null);
            if (invoke == null) {
                return Collections.EMPTY_SET;
            }
            Set set = (Set) invoke;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof int[])) {
                    return Collections.EMPTY_SET;
                }
            }
            return set;
        } catch (Throwable unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static final Object z(Object obj, o50 o50Var, Integer num) {
        gc2 gc2Var = obj instanceof gc2 ? (gc2) obj : null;
        if (gc2Var == null) {
            return null;
        }
        Object obj2 = gc2Var.b;
        Object obj3 = gc2Var.a;
        if (obj3.equals(o50Var) && j(obj2, num)) {
            return obj;
        }
        Object z = z(obj3, o50Var, num);
        return z == null ? z(obj2, o50Var, num) : z;
    }
}
