package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Parcel;
import android.util.Log;
import android.widget.Magnifier;
import java.io.IOException;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class k44 implements e5, f00, vp4, yo, mg {
    public static k44 p;
    public static volatile k44 s;
    public Object o;
    public static final l44 q = new l44(0, false, false, 0, 0);
    public static final Object r = new Object();
    public static final b87 t = new b87();

    public k44(byte b) {
        switch (b) {
            case 24:
                this.o = new c13();
                break;
            case 28:
                this.o = Collections.synchronizedMap(new xp(0));
                break;
            default:
                this.o = new ConcurrentHashMap();
                break;
        }
    }

    public static k44 j(t70 t70Var) {
        k44 k44Var = t70Var.a;
        if (k44Var != null) {
            return k44Var;
        }
        k44 k44Var2 = new k44();
        k92.a(t70Var, "output");
        k44Var2.o = t70Var;
        t70Var.a = k44Var2;
        return k44Var2;
    }

    public static void j0(String str, a87 a87Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(a87Var.b / 1000000)));
        sb.append(": logging error [");
        co5 co5Var = a87Var.d;
        if (co5Var == null) {
            kp.w("cannot request log site information prior to postProcess()");
            return;
        }
        cp6.c(1, co5Var, sb);
        sb.append("]: ");
        sb.append(str);
        System.err.println(sb);
        System.err.flush();
    }

    public static synchronized k44 k() {
        k44 k44Var;
        synchronized (k44.class) {
            k44Var = p;
            if (k44Var == null) {
                k44Var = new k44();
                p = k44Var;
            }
        }
        return k44Var;
    }

    public static k44 l() {
        if (s == null) {
            synchronized (r) {
                try {
                    if (s == null) {
                        s = new k44((byte) 1);
                    }
                } finally {
                }
            }
        }
        k44 k44Var = s;
        o35.t(k44Var);
        return k44Var;
    }

    public static String s(String str, Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    public void A(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof wx0) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                double doubleValue = ((Double) list.get(i2)).doubleValue();
                t70Var.getClass();
                t70Var.V(i, Double.doubleToRawLongBits(doubleValue));
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Double) list.get(i4)).getClass();
            i3 += 8;
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.W(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
            i2++;
        }
    }

    public void B(int i) {
        ((t70) this.o).c0(i, 4);
    }

    public void C(int i, int i2) {
        ((t70) this.o).X(i, i2);
    }

    public void D(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof m82) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.X(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += t70.J(((Integer) list.get(i4)).intValue());
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.Y(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public void E(int i, int i2) {
        ((t70) this.o).T(i, i2);
    }

    public void F(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof m82) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.T(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.U(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public void G(int i, long j) {
        ((t70) this.o).V(i, j);
    }

    public void H(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof c03) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.V(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.W(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public void I(float f, int i) {
        t70 t70Var = (t70) this.o;
        t70Var.getClass();
        t70Var.T(i, Float.floatToRawIntBits(f));
    }

    public void J(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof ba1) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                float floatValue = ((Float) list.get(i2)).floatValue();
                t70Var.getClass();
                t70Var.T(i, Float.floatToRawIntBits(floatValue));
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Float) list.get(i4)).getClass();
            i3 += 4;
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.U(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
            i2++;
        }
    }

    public void K(int i, Object obj, z64 z64Var) {
        t70 t70Var = (t70) this.o;
        t70Var.c0(i, 3);
        z64Var.b((p0) obj, t70Var.a);
        t70Var.c0(i, 4);
    }

    public void L(int i, List list, z64 z64Var) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            K(i, list.get(i2), z64Var);
        }
    }

    public void M(int i, int i2) {
        ((t70) this.o).X(i, i2);
    }

    public void N(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof m82) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.X(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += t70.J(((Integer) list.get(i4)).intValue());
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.Y(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public void O(int i, long j) {
        ((t70) this.o).f0(i, j);
    }

    public void P(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof c03) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.f0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += t70.J(((Long) list.get(i4)).longValue());
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.g0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public void Q(int i, sk skVar, y13 y13Var) {
        t70 t70Var = (t70) this.o;
        t70Var.getClass();
        for (Map.Entry entry : y13Var.entrySet()) {
            t70Var.c0(i, 2);
            t70Var.e0(x13.a(skVar, entry.getKey(), entry.getValue()));
            Object key = entry.getKey();
            Object value = entry.getValue();
            d71.c(t70Var, (jg5) skVar.o, 1, key);
            d71.c(t70Var, (jg5) skVar.p, 2, value);
        }
    }

    public void R(int i, Object obj, z64 z64Var) {
        t70 t70Var = (t70) this.o;
        p0 p0Var = (p0) obj;
        t70Var.c0(i, 2);
        t70Var.e0(p0Var.a(z64Var));
        z64Var.b(p0Var, t70Var.a);
    }

    public void S(int i, List list, z64 z64Var) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            R(i, list.get(i2), z64Var);
        }
    }

    public void T(int i, int i2) {
        ((t70) this.o).T(i, i2);
    }

    public void U(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof m82) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.T(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Integer) list.get(i4)).getClass();
            i3 += 4;
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.U(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public void V(int i, long j) {
        ((t70) this.o).V(i, j);
    }

    public void W(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof c03) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.V(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Long) list.get(i4)).getClass();
            i3 += 8;
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.W(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public void X(int i, int i2) {
        ((t70) this.o).d0(i, (i2 >> 31) ^ (i2 << 1));
    }

    public void Y(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof m82) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                int intValue = ((Integer) list.get(i2)).intValue();
                t70Var.d0(i, (intValue >> 31) ^ (intValue << 1));
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += t70.A(((Integer) list.get(i4)).intValue());
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            int intValue2 = ((Integer) list.get(i2)).intValue();
            t70Var.e0((intValue2 >> 31) ^ (intValue2 << 1));
            i2++;
        }
    }

    public void Z(int i, long j) {
        ((t70) this.o).f0(i, (j >> 63) ^ (j << 1));
    }

    @Override // defpackage.f00
    public void a(ti0 ti0Var) {
        this.o = ti0Var;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Registered Firebase Analytics event receiver for breadcrumbs", null);
        }
    }

    public void a0(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof c03) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                long longValue = ((Long) list.get(i2)).longValue();
                t70Var.f0(i, (longValue >> 63) ^ (longValue << 1));
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += t70.C(((Long) list.get(i4)).longValue());
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            long longValue2 = ((Long) list.get(i2)).longValue();
            t70Var.g0((longValue2 >> 63) ^ (longValue2 << 1));
            i2++;
        }
    }

    @Override // defpackage.e5
    public void b(String str, Bundle bundle) {
        ti0 ti0Var = (ti0) this.o;
        if (ti0Var != null) {
            try {
                final String str2 = "$A$:" + s(str, bundle);
                final wi0 wi0Var = ti0Var.a;
                wi0Var.getClass();
                final long currentTimeMillis = System.currentTimeMillis() - wi0Var.d;
                ((ik0) wi0Var.o.p).b(new Callable() { // from class: ui0
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        final wi0 wi0Var2 = wi0.this;
                        ik0 ik0Var = (ik0) wi0Var2.o.q;
                        final long j = currentTimeMillis;
                        final String str3 = str2;
                        return ik0Var.a(new Runnable() { // from class: vi0
                            @Override // java.lang.Runnable
                            public final void run() {
                                qi0 qi0Var = wi0.this.g;
                                hk0 hk0Var = qi0Var.n;
                                if (hk0Var == null || !hk0Var.e.get()) {
                                    ((f71) qi0Var.i.q).n(str3, j);
                                }
                            }
                        });
                    }
                });
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    public void b0(int i) {
        ((t70) this.o).c0(i, 3);
    }

    public long c(long j) {
        c13 c13Var = (c13) this.o;
        if (z65.d(j) <= 0.0f || z65.e(j) <= 0.0f) {
            h72.b("maximumVelocity should be a positive value. You specified=".concat(z65.h(j)));
        }
        return dm6.a(((b75) c13Var.b).c(z65.d(j)), ((b75) c13Var.c).c(z65.e(j)));
    }

    public void c0(int i, String str) {
        ((t70) this.o).a0(i, str);
    }

    @Override // defpackage.vp4
    public t67 d(Object obj) {
        qd4 qd4Var = (qd4) obj;
        oi0 oi0Var = (oi0) this.o;
        if (qd4Var == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings, cannot send reports at crash time.", null);
            return dh6.h(null);
        }
        Throwable th = oi0Var.b;
        qi0 qi0Var = oi0Var.e;
        if (th instanceof OutOfMemoryError) {
            Log.i("FirebaseCrashlytics", "OOMs will be sent on restart", null);
            return dh6.h(null);
        }
        ii0 ii0Var = qi0.s;
        return dh6.k(Arrays.asList(qi0Var.g(), qi0Var.m.s(null, (ik0) qi0Var.e.p)));
    }

    public void d0(int i, List list) {
        t70 t70Var = (t70) this.o;
        int i2 = 0;
        if (!(list instanceof jp2)) {
            while (i2 < list.size()) {
                t70Var.a0(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        jp2 jp2Var = (jp2) list;
        while (i2 < list.size()) {
            Object c = jp2Var.c();
            if (c instanceof String) {
                t70Var.a0(i, (String) c);
            } else {
                t70Var.R(i, (i20) c);
            }
            i2++;
        }
    }

    @Override // defpackage.yo
    public Object e(a84 a84Var, Float f, Float f2, bg1 bg1Var, pi4 pi4Var) {
        float floatValue = f.floatValue();
        float floatValue2 = f2.floatValue();
        Object h = w70.h(a84Var, Math.signum(floatValue2) * Math.abs(floatValue), floatValue, o35.a(0.0f, floatValue2, 28), (fg) this.o, bg1Var, pi4Var);
        return h == bi0.o ? h : (cg) h;
    }

    public void e0(int i, int i2) {
        ((t70) this.o).d0(i, i2);
    }

    public String f(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            mc2 mc2Var = (mc2) this.o;
            sc2 sc2Var = new sc2(stringWriter, mc2Var.o, mc2Var.p, mc2Var.q, mc2Var.r);
            sc2Var.h(obj);
            sc2Var.j();
            sc2Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    public void f0(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof m82) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.d0(i, ((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += t70.H(((Integer) list.get(i4)).intValue());
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.e0(((Integer) list.get(i2)).intValue());
            i2++;
        }
    }

    public void g(byte b) {
        ((Parcel) this.o).writeByte(b);
    }

    public void g0(int i, long j) {
        ((t70) this.o).f0(i, j);
    }

    @Override // defpackage.mg
    public aa1 get(int i) {
        return (ea1) this.o;
    }

    public void h(float f) {
        ((Parcel) this.o).writeFloat(f);
    }

    public void h0(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof c03) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.f0(i, ((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            i3 += t70.J(((Long) list.get(i4)).longValue());
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.g0(((Long) list.get(i2)).longValue());
            i2++;
        }
    }

    public void i(long j) {
        long b = lw4.b(j);
        byte b2 = 0;
        if (!mw4.a(b, 0L)) {
            if (mw4.a(b, 4294967296L)) {
                b2 = 1;
            } else if (mw4.a(b, 8589934592L)) {
                b2 = 2;
            }
        }
        g(b2);
        if (mw4.a(lw4.b(j), 0L)) {
            return;
        }
        h(lw4.c(j));
    }

    public boolean i0(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.o;
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((nl5.a(context).o.getPackageManager().getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    Log.w("ConnectionTracker", "Attempted to bind to a service in a STOPPED package.");
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (serviceConnection instanceof hx6) {
            if (executor == null) {
                executor = null;
            }
            return executor != null ? context.bindService(intent, i, executor, serviceConnection) : context.bindService(intent, serviceConnection, i);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) concurrentHashMap.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            Log.w("ConnectionTracker", String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction()));
        }
        if (executor == null) {
            executor = null;
        }
        try {
            boolean bindService = executor != null ? context.bindService(intent, i, executor, serviceConnection) : context.bindService(intent, serviceConnection, i);
            if (bindService) {
                return bindService;
            }
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th) {
            concurrentHashMap.remove(serviceConnection, serviceConnection);
            throw th;
        }
    }

    public void k0(int i, Object obj, jt5 jt5Var) {
        ur5 ur5Var = (ur5) this.o;
        br5 br5Var = (br5) obj;
        ur5Var.p(i, 2);
        ur5Var.M(br5Var.c(jt5Var));
        jt5Var.f(br5Var, this);
    }

    public Typeface m() {
        return (Typeface) this.o;
    }

    public long n() {
        Magnifier magnifier = (Magnifier) this.o;
        return (magnifier.getWidth() << 32) | (magnifier.getHeight() & 4294967295L);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object o(defpackage.ic5 r11, int r12, int r13, defpackage.pe0 r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof defpackage.m14
            if (r0 == 0) goto L13
            r0 = r14
            m14 r0 = (defpackage.m14) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            m14 r0 = new m14
            r0.<init>(r10, r14)
        L18:
            java.lang.Object r14 = r0.r
            int r1 = r0.t
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 != r3) goto L26
            defpackage.u42.R(r14)
            goto L4b
        L26:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r10)
            return r2
        L2c:
            defpackage.u42.R(r14)
            java.lang.Object r10 = r10.o
            r5 = r10
            yd5 r5 = (defpackage.yd5) r5
            fd5 r6 = r11.a
            r0.t = r3
            th0 r10 = r5.c
            wd5 r4 = new wd5
            r9 = 0
            r7 = r12
            r8 = r13
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r14 = defpackage.kp0.Z(r10, r4, r0)
            bi0 r10 = defpackage.bi0.o
            if (r14 != r10) goto L4b
            return r10
        L4b:
            android.graphics.Bitmap r14 = (android.graphics.Bitmap) r14
            if (r14 == 0) goto L55
            z8 r10 = new z8
            r10.<init>(r14)
            return r10
        L55:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k44.o(ic5, int, int, pe0):java.lang.Object");
    }

    public qd4 p(JSONObject jSONObject) {
        vd4 t57Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            t57Var = new y57((byte) 16);
        } else {
            t57Var = new t57((byte) 23);
        }
        return t57Var.j((av6) this.o, jSONObject);
    }

    public void q() {
        c13 c13Var = (c13) this.o;
        b75 b75Var = (b75) c13Var.b;
        do0[] do0VarArr = b75Var.d;
        aq.s0(0, do0VarArr.length, null, do0VarArr);
        b75Var.e = 0;
        b75 b75Var2 = (b75) c13Var.c;
        do0[] do0VarArr2 = b75Var2.d;
        aq.s0(0, do0VarArr2.length, null, do0VarArr2);
        b75Var2.e = 0;
        c13Var.a = 0L;
    }

    public ArrayList r(int i) {
        ArrayList arrayList = new ArrayList();
        ym2 ym2Var = (ym2) this.o;
        xi4 x = x92.x();
        bg1 e = x != null ? x.e() : null;
        xi4 I = x92.I(x);
        try {
            pm2 pm2Var = ym2Var.b ? ym2Var.c : (pm2) ym2Var.e.getValue();
            if (pm2Var != null) {
                cz3 cz3Var = new cz3();
                cz3Var.o = 1;
                List list = (List) pm2Var.k.k(Integer.valueOf(i));
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    dm3 dm3Var = (dm3) list.get(i2);
                    eo2 eo2Var = ym2Var.o;
                    int intValue = ((Number) dm3Var.o).intValue();
                    long j = ((od0) dm3Var.p).a;
                    f44 f44Var = ym2.w;
                    cz3Var = cz3Var;
                    arrayList.add(eo2Var.a(intValue, j, false, new ne((ArrayList) null, cz3Var, list, i, pm2Var)));
                }
            }
            x92.Z(x, I, e);
            return arrayList;
        } catch (Throwable th) {
            x92.Z(x, I, e);
            throw th;
        }
    }

    public void t(Exception exc) {
        pr0 pr0Var = (pr0) this.o;
        if (f1.t.b(pr0Var, null, new a1(exc))) {
            f1.d(pr0Var);
        }
    }

    public void u(Context context, ServiceConnection serviceConnection) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.o;
        if ((serviceConnection instanceof hx6) || !concurrentHashMap.containsKey(serviceConnection)) {
            try {
                context.unbindService(serviceConnection);
            } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
            }
        } else {
            try {
                try {
                    context.unbindService((ServiceConnection) concurrentHashMap.get(serviceConnection));
                } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused2) {
                }
            } finally {
                concurrentHashMap.remove(serviceConnection);
            }
        }
    }

    public void v(int i, boolean z) {
        ((t70) this.o).Q(i, z);
    }

    public void w(int i, List list, boolean z) {
        t70 t70Var = (t70) this.o;
        if (list instanceof uy) {
            kp.x();
            return;
        }
        int i2 = 0;
        if (!z) {
            while (i2 < list.size()) {
                t70Var.Q(i, ((Boolean) list.get(i2)).booleanValue());
                i2++;
            }
            return;
        }
        t70Var.c0(i, 2);
        int i3 = 0;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ((Boolean) list.get(i4)).getClass();
            i3++;
        }
        t70Var.e0(i3);
        while (i2 < list.size()) {
            t70Var.O(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public void x(int i, i20 i20Var) {
        ((t70) this.o).R(i, i20Var);
    }

    public void y(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            ((t70) this.o).R(i, (i20) list.get(i2));
        }
    }

    public void z(double d, int i) {
        t70 t70Var = (t70) this.o;
        t70Var.getClass();
        t70Var.V(i, Double.doubleToRawLongBits(d));
    }

    public /* synthetic */ k44(Object obj, Object obj2) {
        this.o = obj;
    }

    public /* synthetic */ k44(Object obj) {
        this.o = obj;
    }

    public k44(yd5 yd5Var) {
        yd5Var.getClass();
        this.o = yd5Var;
    }
}
