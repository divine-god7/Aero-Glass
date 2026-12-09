package defpackage;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class b13 {
    public int a;
    public final h85 b;
    public final o63 c;
    public int d;
    public int e;
    public int f;

    public b13(int i) {
        this.a = i;
        if (i <= 0) {
            u26.c("maxSize <= 0");
            throw null;
        }
        this.b = new h85((byte) 1);
        this.c = new o63((byte) 17);
    }

    public Object a(Object obj) {
        obj.getClass();
        return null;
    }

    public void b(Object obj, Object obj2, Object obj3) {
        obj.getClass();
    }

    public final Object c(Object obj) {
        Object put;
        obj.getClass();
        synchronized (this.c) {
            Object obj2 = this.b.b.get(obj);
            if (obj2 != null) {
                this.e++;
                return obj2;
            }
            this.f++;
            Object a = a(obj);
            if (a == null) {
                return null;
            }
            synchronized (this.c) {
                try {
                    put = this.b.b.put(obj, a);
                    if (put != null) {
                        this.b.b.put(obj, put);
                    } else {
                        this.d++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (put != null) {
                b(obj, a, put);
                return put;
            }
            f(this.a);
            return a;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object put;
        obj.getClass();
        synchronized (this.c) {
            this.d++;
            put = this.b.b.put(obj, obj2);
            if (put != null) {
                this.d--;
            }
        }
        if (put != null) {
            b(obj, put, obj2);
        }
        f(this.a);
        return put;
    }

    public final Object e(Object obj) {
        Object remove;
        obj.getClass();
        synchronized (this.c) {
            remove = this.b.b.remove(obj);
            if (remove != null) {
                this.d--;
            }
        }
        if (remove != null) {
            b(obj, remove, null);
        }
        return remove;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0081, code lost:
    
        defpackage.u26.d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0084, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f A[Catch: all -> 0x0017, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x0012, B:16:0x001a, B:18:0x001e, B:20:0x0029, B:22:0x003a, B:25:0x0059, B:27:0x005f, B:33:0x0044, B:34:0x004a, B:37:0x0055, B:12:0x0081, B:13:0x0084), top: B:3:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(int r6) {
        /*
            r5 = this;
        L0:
            o63 r0 = r5.c
            monitor-enter(r0)
            int r1 = r5.d     // Catch: java.lang.Throwable -> L17
            r2 = 0
            if (r1 < 0) goto L81
            h85 r1 = r5.b     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r1 = r1.b     // Catch: java.lang.Throwable -> L17
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L1a
            int r1 = r5.d     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L81
            goto L1a
        L17:
            r5 = move-exception
            goto L85
        L1a:
            int r1 = r5.d     // Catch: java.lang.Throwable -> L17
            if (r1 <= r6) goto L7f
            h85 r1 = r5.b     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r1 = r1.b     // Catch: java.lang.Throwable -> L17
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L29
            goto L7f
        L29:
            h85 r1 = r5.b     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r1 = r1.b     // Catch: java.lang.Throwable -> L17
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L17
            r1.getClass()     // Catch: java.lang.Throwable -> L17
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L17
            boolean r3 = r1 instanceof java.util.List     // Catch: java.lang.Throwable -> L17
            if (r3 == 0) goto L4a
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> L17
            boolean r3 = r1.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r3 == 0) goto L44
        L42:
            r1 = r2
            goto L59
        L44:
            r3 = 0
            java.lang.Object r1 = r1.get(r3)     // Catch: java.lang.Throwable -> L17
            goto L59
        L4a:
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L17
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L17
            if (r3 != 0) goto L55
            goto L42
        L55:
            java.lang.Object r1 = r1.next()     // Catch: java.lang.Throwable -> L17
        L59:
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L17
            if (r1 != 0) goto L5f
            monitor-exit(r0)
            return
        L5f:
            java.lang.Object r3 = r1.getKey()     // Catch: java.lang.Throwable -> L17
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L17
            h85 r4 = r5.b     // Catch: java.lang.Throwable -> L17
            r3.getClass()     // Catch: java.lang.Throwable -> L17
            java.util.LinkedHashMap r4 = r4.b     // Catch: java.lang.Throwable -> L17
            r4.remove(r3)     // Catch: java.lang.Throwable -> L17
            int r4 = r5.d     // Catch: java.lang.Throwable -> L17
            r1.getClass()     // Catch: java.lang.Throwable -> L17
            int r4 = r4 + (-1)
            r5.d = r4     // Catch: java.lang.Throwable -> L17
            monitor-exit(r0)
            r5.b(r3, r1, r2)
            goto L0
        L7f:
            monitor-exit(r0)
            return
        L81:
            defpackage.u26.d()     // Catch: java.lang.Throwable -> L17
            throw r2     // Catch: java.lang.Throwable -> L17
        L85:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b13.f(int):void");
    }

    public final String toString() {
        String str;
        synchronized (this.c) {
            try {
                int i = this.e;
                int i2 = this.f + i;
                str = "LruCache[maxSize=" + this.a + ",hits=" + this.e + ",misses=" + this.f + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
