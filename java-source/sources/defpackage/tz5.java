package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.Log;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class tz5 implements hx, d5, gi0, td3, id3, mg, t65, gx, k04, kd3, hd3, ry6, bq4 {
    public static volatile tz5 q;
    public final /* synthetic */ byte o;
    public Object p;

    public tz5(byte b) {
        this.o = b;
        switch (b) {
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                this.p = new tz5((byte) 21);
                break;
            case 6:
                this.p = new LinkedHashMap();
                break;
            case 9:
                break;
            case 20:
                this.p = new CountDownLatch(1);
                break;
            case 21:
                this.p = new t67();
                break;
            case 22:
                this.p = new EnumMap(z86.class);
                break;
            default:
                this.p = new CopyOnWriteArrayList();
                break;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static java.util.ArrayList x(java.lang.String r22, defpackage.tz5 r23) {
        /*
            Method dump skipped, instructions count: 924
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz5.x(java.lang.String, tz5):java.util.ArrayList");
    }

    public void A(z86 z86Var, int i) {
        l86 l86Var;
        if (i != -30) {
            if (i != -20) {
                if (i == -10) {
                    l86Var = l86.MANIFEST;
                } else if (i != 0) {
                    l86Var = i != 30 ? l86.UNSET : l86.INITIALIZATION;
                }
            }
            l86Var = l86.API;
        } else {
            l86Var = l86.TCF;
        }
        ((EnumMap) this.p).put((EnumMap) z86Var, (z86) l86Var);
    }

    public void B(z86 z86Var, l86 l86Var) {
        ((EnumMap) this.p).put((EnumMap) z86Var, (z86) l86Var);
    }

    @Override // defpackage.t65, defpackage.q65
    public boolean a() {
        return false;
    }

    @Override // defpackage.k04
    public void accept(Object obj, Object obj2) {
        ms4 ms4Var = (ms4) obj2;
        zm5 zm5Var = (zm5) ((gn5) obj).s();
        qs4 qs4Var = (qs4) this.p;
        Parcel obtain = Parcel.obtain();
        obtain.writeInterfaceToken(zm5Var.f);
        jm5.c(obtain, qs4Var);
        try {
            zm5Var.e.transact(1, obtain, null, 1);
            obtain.recycle();
            ms4Var.a.l(null);
        } catch (Throwable th) {
            obtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.gx
    public void b(ed0 ed0Var) {
        ((lt1) this.p).b(ed0Var);
    }

    @Override // defpackage.ry6
    public void c(String str, String str2, Bundle bundle) {
        boolean isEmpty = TextUtils.isEmpty(str);
        mr6 mr6Var = (mr6) this.p;
        if (!isEmpty) {
            kp.w("Unexpected call on client side");
            return;
        }
        ui6 ui6Var = (ui6) mr6Var.o;
        ui6Var.y.getClass();
        long currentTimeMillis = System.currentTimeMillis();
        ui6Var.y.getClass();
        mr6Var.a0("auto", "_err", bundle, true, true, currentTimeMillis, SystemClock.elapsedRealtime());
    }

    @Override // defpackage.q65
    public long d(lg lgVar, lg lgVar2, lg lgVar3) {
        return ((m40) this.p).d(lgVar, lgVar2, lgVar3);
    }

    @Override // defpackage.gi0
    public Object e(fi0 fi0Var) {
        return ((bg1) this.p).k(fi0Var);
    }

    @Override // defpackage.hx
    public void f(ed0 ed0Var) {
        boolean z = ed0Var.p == 0;
        ix ixVar = (ix) this.p;
        if (z) {
            ixVar.k(null, ixVar.r());
            return;
        }
        gx gxVar = ixVar.D;
        if (gxVar != null) {
            gxVar.b(ed0Var);
        }
    }

    @Override // defpackage.hd3
    public void g() {
        ((CountDownLatch) this.p).countDown();
    }

    @Override // defpackage.bq4
    public Object get() {
        byte b = this.o;
        Object obj = this.p;
        switch (b) {
            case 25:
                Context context = (Context) ((sh) obj).a;
                Object obj2 = ow6.i;
                try {
                    ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.gms", 0);
                    applicationInfo.getClass();
                    return new yu3(applicationInfo);
                } catch (PackageManager.NameNotFoundException unused) {
                    return h.o;
                }
            default:
                u57 u57Var = (u57) obj;
                u53 u53Var = (u53) u57Var.c.get();
                u53Var.getClass();
                wy6 wy6Var = (wy6) u57Var.b.get();
                wy6Var.getClass();
                ju6 ju6Var = wy6Var.a;
                ls4 b2 = ls4.b();
                b2.d = new qs1(ju6Var);
                b2.a = new j61[]{vi6.c};
                b2.b = false;
                i b3 = wy6.b(ju6Var.b(0, b2.a()));
                j jVar = new j(b3, py6.class, yt5.e);
                b3.a(jVar, x77.a(u53Var, jVar));
                q27 q27Var = new q27(u57Var, (byte) 1);
                int i = p1.v;
                o1 o1Var = new o1(jVar, q27Var);
                jVar.a(o1Var, x77.a(u53Var, o1Var));
                o1Var.a(new dw0((Object) o1Var, (byte) 19), u53Var);
                return o1Var;
        }
    }

    @Override // defpackage.td3
    public void h(Object obj) {
        switch (this.o) {
            case 11:
                ((ye) this.p).k(obj);
                break;
            default:
                ((CountDownLatch) this.p).countDown();
                break;
        }
    }

    public void i() {
        ((t67) ((tz5) this.p).p).m(null);
    }

    @Override // defpackage.id3
    public void j(t67 t67Var) {
        t67Var.getClass();
        if (t67Var.d) {
            ((x30) this.p).p(null);
            return;
        }
        boolean j = t67Var.j();
        x30 x30Var = (x30) this.p;
        if (j) {
            x30Var.h(t67Var.h());
            return;
        }
        Exception g = t67Var.g();
        if (g == null) {
            g = new IllegalStateException("The task failed");
        }
        x30Var.h(new k24(g));
    }

    public void l() {
        ((LinkedHashMap) this.p).clear();
    }

    public KeyListener m(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        if (keyListener instanceof f31) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new f31(keyListener);
    }

    @Override // defpackage.q65
    public lg n(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        return ((m40) this.p).n(j, lgVar, lgVar2, lgVar3);
    }

    @Override // defpackage.q65
    public lg p(long j, lg lgVar, lg lgVar2, lg lgVar3) {
        return ((m40) this.p).p(j, lgVar, lgVar2, lgVar3);
    }

    @Override // defpackage.q65
    public lg q(lg lgVar, lg lgVar2, lg lgVar3) {
        return ((m40) this.p).q(lgVar, lgVar2, lgVar3);
    }

    public Object r(String str) {
        f23 b;
        Object key;
        t23 t23Var = (t23) this.p;
        do {
            if (str == null) {
                b = null;
            } else {
                int a = t23Var.a(str);
                b = t23Var.b(a).b(a, str);
            }
            if (b != null && (key = b.getKey()) != null) {
                return key;
            }
        } while (((b23) t23Var.putIfAbsent(str, b23.o)) != null);
        return str;
    }

    @Override // defpackage.d5
    public void s(Bundle bundle) {
        a5 a5Var = (a5) ((z4) this.p);
        a5Var.getClass();
        if (e06.c.contains("clx") || e06.b.contains("_ae")) {
            return;
        }
        kz3 kz3Var = e06.d;
        int i = kz3Var.r;
        int i2 = 0;
        while (i2 < i) {
            boolean containsKey = bundle.containsKey((String) kz3Var.get(i2));
            i2++;
            if (containsKey) {
                return;
            }
        }
        bundle.putLong("_r", 1L);
        a5Var.a.logEvent("clx", "_ae", bundle);
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        ((CountDownLatch) this.p).countDown();
    }

    public String toString() {
        switch (this.o) {
            case 22:
                StringBuilder sb = new StringBuilder("1");
                for (z86 z86Var : z86.values()) {
                    l86 l86Var = (l86) ((EnumMap) this.p).get(z86Var);
                    if (l86Var == null) {
                        l86Var = l86.UNSET;
                    }
                    sb.append(l86Var.o);
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public void u(int i, Context context, i22 i22Var) {
        context.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.p;
        Integer valueOf = Integer.valueOf(i);
        Object obj = linkedHashMap.get(valueOf);
        if (obj == null) {
            obj = new LinkedHashMap();
            linkedHashMap.put(valueOf, obj);
        }
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) obj;
        linkedHashMap2.remove(context);
        linkedHashMap2.put(context, i22Var);
    }

    public void v(y37 y37Var) {
        ((t67) this.p).d(ns4.a, new qs1(this, y37Var));
    }

    public void w(fi fiVar, Thread thread, Throwable th) {
        qi0 qi0Var = (qi0) this.p;
        synchronized (qi0Var) {
            String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str, null);
            }
            ft6.a();
            try {
                a65.a(((ik0) qi0Var.e.p).b(new oi0(qi0Var, System.currentTimeMillis(), th, thread, fiVar)));
            } catch (TimeoutException unused) {
                Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
            }
        }
    }

    public LinkedHashMap y(Context context) {
        context.getClass();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.p;
        Collection values = linkedHashMap.values();
        values.getClass();
        Iterator it = values.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((LinkedHashMap) it.next()).remove(context) != null) {
                z = true;
            }
        }
        if (!z) {
            return null;
        }
        Collection values2 = linkedHashMap.values();
        values2.getClass();
        Iterator it2 = values2.iterator();
        while (it2.hasNext()) {
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) it2.next();
            linkedHashMap2.getClass();
            if (linkedHashMap2.isEmpty()) {
                it2.remove();
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(v23.Y(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Collection values3 = ((LinkedHashMap) entry.getValue()).values();
            values3.getClass();
            linkedHashMap3.put(key, v70.B0(values3));
        }
        return linkedHashMap3;
    }

    public void z(boolean z) {
        l31 l31Var = (l31) ((c23) ((qs1) this.p).o).q;
        if (l31Var.q != z) {
            if (l31Var.p != null) {
                w21 a = w21.a();
                k31 k31Var = l31Var.p;
                a.getClass();
                kp0.v(k31Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(k31Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            l31Var.q = z;
            if (z) {
                l31.a(l31Var.o, w21.a().c());
            }
        }
    }

    public /* synthetic */ tz5(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    public tz5(float f, float f2, lg lgVar) {
        mg mgVar;
        this.o = (byte) 15;
        int i = r65.a;
        if (lgVar == null && f == 1.0f && f2 == 1500.0f) {
            mgVar = qq0.o;
        } else if (lgVar != null) {
            mgVar = new tz5(lgVar, f, f2);
        } else {
            k44 k44Var = new k44();
            k44Var.o = new ea1(f, f2);
            mgVar = k44Var;
        }
        this.p = new m40(mgVar);
    }

    public tz5(ix ixVar) {
        this.o = (byte) 2;
        Objects.requireNonNull(ixVar);
        this.p = ixVar;
    }

    public tz5(EnumMap enumMap) {
        this.o = (byte) 22;
        EnumMap enumMap2 = new EnumMap(z86.class);
        this.p = enumMap2;
        enumMap2.putAll(enumMap);
    }

    public tz5(qh qhVar) {
        this.o = (byte) 1;
        this.p = new qs1(qhVar);
    }

    public tz5(c23 c23Var) {
        t23 t23Var;
        this.o = (byte) 7;
        y41 y41Var = y41.q;
        xv6 xv6Var = (xv6) c23Var.q;
        if (xv6Var == null) {
            c23Var.q = y41Var;
            int i = t23.x;
            Enum r0 = (j23) c23Var.p;
            Enum r1 = k23.o;
            if ((r0 != null ? r0 : r1) == r1) {
                t23Var = new t23(c23Var, t57.v);
            } else {
                if ((r0 == null ? r1 : r0) == k23.p) {
                    t23Var = new t23(c23Var, y57.v);
                } else {
                    throw new AssertionError();
                }
            }
            this.p = t23Var;
            return;
        }
        kp.w(tf6.a("key equivalence was already set to %s", xv6Var));
        throw null;
    }

    public tz5(lg lgVar, float f, float f2) {
        this.o = (byte) 14;
        int b = lgVar.b();
        ea1[] ea1VarArr = new ea1[b];
        for (int i = 0; i < b; i++) {
            ea1VarArr[i] = new ea1(f, f2, lgVar.a(i));
        }
        this.p = ea1VarArr;
    }

    @Override // defpackage.mg
    public aa1 get(int i) {
        return ((ea1[]) this.p)[i];
    }
}
