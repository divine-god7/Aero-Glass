package defpackage;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class va0 implements na0 {
    public static final sa0 h = new sa0();
    public final a51 e;
    public final ra0 g;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final HashSet d = new HashSet();
    public final AtomicReference f = new AtomicReference();

    public va0(ArrayList arrayList, ArrayList arrayList2, ra0 ra0Var) {
        a51 a51Var = new a51();
        this.e = a51Var;
        this.g = ra0Var;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(z90.c(a51Var, a51.class, tp4.class, gx3.class));
        int i = 0;
        arrayList3.add(z90.c(this, va0.class, new Class[0]));
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            z90 z90Var = (z90) obj;
            if (z90Var != null) {
                arrayList3.add(z90Var);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList4.add(obj2);
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it = arrayList4.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((zw3) it.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.g.e(componentRegistrar));
                        it.remove();
                    }
                } catch (ga2 e) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                Object[] array = ((z90) it2.next()).b.toArray();
                int length = array.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        Object obj3 = array[i4];
                        if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.d.contains(obj3.toString())) {
                                it2.remove();
                                break;
                            }
                            this.d.add(obj3.toString());
                        }
                        i4++;
                    }
                }
            }
            if (this.a.isEmpty()) {
                e44.w(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.a.keySet());
                arrayList6.addAll(arrayList3);
                e44.w(arrayList6);
            }
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList3.get(i5);
                i5++;
                final z90 z90Var2 = (z90) obj4;
                this.a.put(z90Var2, new zl2(new zw3() { // from class: ta0
                    @Override // defpackage.zw3
                    public final Object get() {
                        z90 z90Var3 = z90Var2;
                        return z90Var3.f.r(new sh(z90Var3, va0.this));
                    }
                }));
            }
            arrayList5.addAll(k(arrayList3));
            arrayList5.addAll(l());
            j();
        }
        int size4 = arrayList5.size();
        while (i < size4) {
            Object obj5 = arrayList5.get(i);
            i++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) this.f.get();
        if (bool != null) {
            h(this.a, bool.booleanValue());
        }
    }

    @Override // defpackage.na0
    public final synchronized zw3 b(jx3 jx3Var) {
        hp2 hp2Var = (hp2) this.c.get(jx3Var);
        if (hp2Var != null) {
            return hp2Var;
        }
        return h;
    }

    @Override // defpackage.na0
    public final ii3 e(jx3 jx3Var) {
        zw3 f = f(jx3Var);
        return f == null ? ii3.a() : f instanceof ii3 ? (ii3) f : ii3.b(f);
    }

    @Override // defpackage.na0
    public final synchronized zw3 f(jx3 jx3Var) {
        ux5.g(jx3Var, "Null interface requested.");
        return (zw3) this.b.get(jx3Var);
    }

    public final void h(HashMap hashMap, boolean z) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            z90 z90Var = (z90) entry.getKey();
            zw3 zw3Var = (zw3) entry.getValue();
            byte b = z90Var.d;
            if (b == 1 || (b == 2 && z)) {
                zw3Var.get();
            }
        }
        a51 a51Var = this.e;
        synchronized (a51Var) {
            try {
                arrayDeque = a51Var.b;
                if (arrayDeque != null) {
                    a51Var.b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                kp.x();
            }
        }
    }

    public final void i(boolean z) {
        HashMap hashMap;
        AtomicReference atomicReference = this.f;
        Boolean valueOf = Boolean.valueOf(z);
        while (!atomicReference.compareAndSet(null, valueOf)) {
            if (atomicReference.get() != null) {
                return;
            }
        }
        synchronized (this) {
            hashMap = new HashMap(this.a);
        }
        h(hashMap, z);
    }

    public final void j() {
        HashMap hashMap = this.b;
        HashMap hashMap2 = this.c;
        for (z90 z90Var : this.a.keySet()) {
            for (yu0 yu0Var : z90Var.c) {
                boolean z = yu0Var.b == 2;
                jx3 jx3Var = yu0Var.a;
                if (z && !hashMap2.containsKey(jx3Var)) {
                    Set set = Collections.EMPTY_SET;
                    hp2 hp2Var = new hp2();
                    hp2Var.b = null;
                    hp2Var.a = Collections.newSetFromMap(new ConcurrentHashMap());
                    hp2Var.a.addAll(set);
                    hashMap2.put(jx3Var, hp2Var);
                } else if (hashMap.containsKey(jx3Var)) {
                    continue;
                } else {
                    byte b = yu0Var.b;
                    if (b == 1) {
                        throw new zu0("Unsatisfied dependency for component " + z90Var + ": " + jx3Var);
                    }
                    if (b != 2) {
                        hashMap.put(jx3Var, ii3.a());
                    }
                }
            }
        }
    }

    public final ArrayList k(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            z90 z90Var = (z90) obj;
            if (!z90Var.e) {
                zw3 zw3Var = (zw3) this.a.get(z90Var);
                for (jx3 jx3Var : z90Var.b) {
                    HashMap hashMap = this.b;
                    if (hashMap.containsKey(jx3Var)) {
                        arrayList2.add(new ba0((ii3) ((zw3) hashMap.get(jx3Var)), zw3Var, (byte) 1));
                    } else {
                        hashMap.put(jx3Var, zw3Var);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList l() {
        HashMap hashMap = this.c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : this.a.entrySet()) {
            z90 z90Var = (z90) entry.getKey();
            if (z90Var.e) {
                zw3 zw3Var = (zw3) entry.getValue();
                for (jx3 jx3Var : z90Var.b) {
                    if (!hashMap2.containsKey(jx3Var)) {
                        hashMap2.put(jx3Var, new HashSet());
                    }
                    ((Set) hashMap2.get(jx3Var)).add(zw3Var);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                hp2 hp2Var = (hp2) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new ba0(hp2Var, (zw3) it.next(), (byte) 2));
                }
            } else {
                jx3 jx3Var2 = (jx3) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                hp2 hp2Var2 = new hp2();
                hp2Var2.b = null;
                hp2Var2.a = Collections.newSetFromMap(new ConcurrentHashMap());
                hp2Var2.a.addAll(set);
                hashMap.put(jx3Var2, hp2Var2);
            }
        }
        return arrayList;
    }
}
