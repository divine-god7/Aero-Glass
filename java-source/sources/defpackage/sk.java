package defpackage;

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Message;
import android.os.RemoteException;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.view.KeyEvent;
import android.view.SurfaceControl;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sk implements v54, rr5 {
    public static volatile sk r;
    public static final Object s = new Object();
    public Object o;
    public Object p;
    public Object q;

    public sk(byte b) {
        byte b2 = 22;
        switch (b) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.o = new b13(16);
                long[] jArr = u64.a;
                this.p = new q83();
                this.q = new o63(b2);
                break;
            case 5:
                this.o = new m04((byte) 9);
                this.p = new m04((byte) 9);
                this.q = new m04((byte) 9);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                this.o = new q83();
                break;
            case 13:
                long[] jArr2 = u64.a;
                this.o = new q83();
                break;
            case ho4.e /* 15 */:
                this.o = new AtomicReference(e44.d);
                this.p = new Object();
                break;
            case 16:
                this.o = new WeakHashMap();
                this.p = new WeakHashMap();
                this.q = new WeakHashMap();
                break;
            default:
                this.q = new o63(b2);
                break;
        }
    }

    public static boolean e(Editable editable, KeyEvent keyEvent, boolean z) {
        w35[] w35VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (w35VarArr = (w35[]) editable.getSpans(selectionStart, selectionEnd, w35.class)) != null && w35VarArr.length > 0) {
                for (w35 w35Var : w35VarArr) {
                    int spanStart = editable.getSpanStart(w35Var);
                    int spanEnd = editable.getSpanEnd(w35Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static sk n(Context context) {
        if (r == null) {
            synchronized (s) {
                try {
                    if (r == null) {
                        sk skVar = new sk();
                        skVar.q = context.getApplicationContext();
                        skVar.p = new HashSet();
                        skVar.o = new HashMap();
                        r = skVar;
                    }
                } finally {
                }
            }
        }
        return r;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (r8 != (-1)) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean v(defpackage.e31 r5, android.text.Editable r6, int r7, int r8, boolean r9) {
        /*
            r0 = 0
            if (r6 == 0) goto L7b
            if (r7 < 0) goto L7b
            if (r8 >= 0) goto L9
            goto L7b
        L9:
            int r1 = android.text.Selection.getSelectionStart(r6)
            int r2 = android.text.Selection.getSelectionEnd(r6)
            r3 = -1
            if (r1 == r3) goto L7b
            if (r2 == r3) goto L7b
            if (r1 == r2) goto L19
            goto L7b
        L19:
            if (r9 == 0) goto L30
            int r7 = java.lang.Math.max(r7, r0)
            int r7 = defpackage.gv6.a(r6, r1, r7)
            int r8 = java.lang.Math.max(r8, r0)
            int r8 = defpackage.gv6.b(r6, r2, r8)
            if (r7 == r3) goto L7b
            if (r8 != r3) goto L3e
            goto L7b
        L30:
            int r1 = r1 - r7
            int r7 = java.lang.Math.max(r1, r0)
            int r2 = r2 + r8
            int r8 = r6.length()
            int r8 = java.lang.Math.min(r2, r8)
        L3e:
            java.lang.Class<w35> r9 = defpackage.w35.class
            java.lang.Object[] r9 = r6.getSpans(r7, r8, r9)
            w35[] r9 = (defpackage.w35[]) r9
            if (r9 == 0) goto L7b
            int r1 = r9.length
            if (r1 <= 0) goto L7b
            int r1 = r9.length
            r2 = r0
        L4d:
            if (r2 >= r1) goto L64
            r3 = r9[r2]
            int r4 = r6.getSpanStart(r3)
            int r3 = r6.getSpanEnd(r3)
            int r7 = java.lang.Math.min(r4, r7)
            int r8 = java.lang.Math.max(r3, r8)
            int r2 = r2 + 1
            goto L4d
        L64:
            int r7 = java.lang.Math.max(r7, r0)
            int r9 = r6.length()
            int r8 = java.lang.Math.min(r8, r9)
            r5.beginBatchEdit()
            r6.delete(r7, r8)
            r5.endBatchEdit()
            r5 = 1
            return r5
        L7b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk.v(e31, android.text.Editable, int, int, boolean):boolean");
    }

    public void A(b40 b40Var) {
        ((d40) this.q).o.c = b40Var;
    }

    public void B(tu0 tu0Var) {
        ((d40) this.q).o.a = tu0Var;
    }

    public void C(pk2 pk2Var) {
        ((d40) this.q).o.b = pk2Var;
    }

    public void D(long j) {
        ((d40) this.q).o.d = j;
    }

    public void E() {
        synchronized (this) {
            ((AtomicInteger) this.o).decrementAndGet();
            if (((AtomicInteger) this.o).get() < 0) {
                throw new IllegalStateException("Unbalanced call to unblock() detected.");
            }
        }
    }

    public void F() {
        q83 q83Var = (q83) this.o;
        String str = (String) this.p;
        List list = (List) q83Var.k(str);
        if (list != null) {
            list.remove((zf1) this.q);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        q83Var.m(str, list);
    }

    public void a(gl2 gl2Var, ha2 ha2Var) {
        m04 m04Var = (m04) this.o;
        m04 m04Var2 = (m04) this.p;
        m04 m04Var3 = (m04) this.q;
        int ordinal = ha2Var.ordinal();
        if (ordinal == 0) {
            m04Var.c(gl2Var);
            m04Var3.c(gl2Var);
            return;
        }
        if (ordinal == 1) {
            m04Var2.c(gl2Var);
            m04Var3.c(gl2Var);
            return;
        }
        if (ordinal == 2) {
            if (gl2Var.v != null) {
                m04Var3.c(gl2Var);
                return;
            } else {
                m04Var.c(gl2Var);
                return;
            }
        }
        if (ordinal != 3) {
            kp.r();
        } else if (gl2Var.v != null) {
            m04Var3.c(gl2Var);
        } else {
            m04Var2.c(gl2Var);
        }
    }

    public void b(RectF rectF, SurfaceControl surfaceControl, Message message) {
        Message obtain = Message.obtain();
        Message message2 = (Message) this.q;
        obtain.copyFrom(message2);
        Bundle bundle = new Bundle();
        bundle.putParcelable("gesture_nav_contract_icon_position", rectF);
        bundle.putParcelable("gesture_nav_contract_surface_control", surfaceControl);
        bundle.putParcelable("gesture_nav_contract_finish_callback", message);
        obtain.setData(bundle);
        try {
            message2.replyTo.send(obtain);
        } catch (RemoteException unused) {
        }
    }

    public boolean c() {
        synchronized (this) {
            if (((AtomicBoolean) this.p).get()) {
                return false;
            }
            ((AtomicInteger) this.o).incrementAndGet();
            return true;
        }
    }

    public boolean d(gl2 gl2Var) {
        return !(gl2Var.v == null) && (((ek4) ((m04) this.o).p).contains(gl2Var) || ((ek4) ((m04) this.p).p).contains(gl2Var));
    }

    public void f(Bundle bundle) {
        HashSet hashSet = (HashSet) this.p;
        String string = ((Context) this.q).getString(2131755037);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (e72.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    g((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new u90(e);
            }
        }
    }

    public Object g(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = (HashMap) this.o;
        if (d15.a()) {
            try {
                w55.a(cls.getSimpleName());
            } finally {
                Trace.endSection();
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                e72 e72Var = (e72) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> a = e72Var.a();
                if (!a.isEmpty()) {
                    for (Class cls2 : a) {
                        if (!hashMap.containsKey(cls2)) {
                            g(cls2, hashSet);
                        }
                    }
                }
                obj = e72Var.b((Context) this.q);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th) {
                throw new u90(th);
            }
        }
        return obj;
    }

    public Object h() {
        long a = ho4.a();
        if (a == zx4.a) {
            return this.q;
        }
        vx4 vx4Var = (vx4) ((AtomicReference) this.o).get();
        int a2 = vx4Var.a(a);
        if (a2 >= 0) {
            return vx4Var.c[a2];
        }
        return null;
    }

    public b40 i() {
        return ((d40) this.q).o.c;
    }

    public du2 j() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((o63) this.q)) {
            try {
                du2 du2Var = (du2) this.p;
                if (du2Var != null && localeList == ((LocaleList) this.o)) {
                    return du2Var;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new cu2(localeList.get(i)));
                }
                du2 du2Var2 = new du2(arrayList);
                this.o = localeList;
                this.p = du2Var2;
                return du2Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public tu0 k() {
        return ((d40) this.q).o.a;
    }

    public int l() {
        if (q().a.isEmpty()) {
            return -1;
        }
        long j = ((m33) v70.v0(q().a)).a - q().h;
        if (j < 0) {
            j = 0;
        }
        return (int) j;
    }

    public boolean m() {
        return !q().a.isEmpty();
    }

    public int o() {
        if (q().a.isEmpty()) {
            return -1;
        }
        long j = ((m33) v70.C0(q().a)).a + q().h;
        long u = u() - 1;
        if (j > u) {
            j = u;
        }
        return (int) j;
    }

    public pk2 p() {
        return ((d40) this.q).o.b;
    }

    public il3 q() {
        il3 il3Var = (il3) this.p;
        if (il3Var != null) {
            return il3Var;
        }
        x92.g0("layoutInfo");
        throw null;
    }

    public int r() {
        if (q().a.isEmpty()) {
            return 0;
        }
        return Math.abs(((((m33) v70.C0(q().a)).k + q().b) + q().c) - q().g);
    }

    public int s() {
        if (q().a.isEmpty()) {
            return 0;
        }
        int i = ((m33) v70.v0(q().a)).k + (-q().f);
        return Math.abs(i <= 0 ? i : 0);
    }

    public long t() {
        return ((d40) this.q).o.d;
    }

    public int u() {
        return ((Number) ((vn2) this.o).a()).intValue();
    }

    public boolean w(CharSequence charSequence, int i, int i2, v35 v35Var) {
        if ((v35Var.c & 3) == 0) {
            up0 up0Var = (up0) this.q;
            m43 b = v35Var.b();
            int a = b.a(8);
            if (a != 0) {
                ((ByteBuffer) b.r).getShort(a + b.o);
            }
            up0Var.getClass();
            ThreadLocal threadLocal = up0.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean a2 = uw5.a(up0Var.a, sb.toString());
            int i3 = v35Var.c & 4;
            v35Var.c = a2 ? i3 | 2 : i3 | 1;
        }
        return (v35Var.c & 3) == 2;
    }

    public boolean x() {
        return !(((ek4) ((m04) this.o).p).isEmpty() && ((ek4) ((m04) this.q).p).isEmpty() && ((ek4) ((m04) this.p).p).isEmpty());
    }

    public Object y(CharSequence charSequence, int i, int i2, int i3, boolean z, g31 g31Var) {
        int i4;
        char c;
        i31 i31Var = new i31((o43) ((y8) this.p).b);
        int codePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean z2 = true;
        int i6 = i;
        loop0: while (true) {
            i4 = i6;
            while (i6 < i2 && i5 < i3 && z2) {
                o43 o43Var = (o43) i31Var.c.a.get(codePointAt);
                if (i31Var.a == 2) {
                    if (o43Var != null) {
                        i31Var.c = o43Var;
                        i31Var.f++;
                    } else {
                        if (codePointAt == 65038) {
                            i31Var.a();
                        } else if (codePointAt != 65039) {
                            o43 o43Var2 = i31Var.c;
                            if (o43Var2.b != null) {
                                if (i31Var.f != 1) {
                                    i31Var.d = o43Var2;
                                    i31Var.a();
                                } else if (i31Var.b()) {
                                    i31Var.d = i31Var.c;
                                    i31Var.a();
                                } else {
                                    i31Var.a();
                                }
                                c = 3;
                            } else {
                                i31Var.a();
                            }
                        }
                        c = 1;
                    }
                    c = 2;
                } else if (o43Var == null) {
                    i31Var.a();
                    c = 1;
                } else {
                    i31Var.a = (byte) 2;
                    i31Var.c = o43Var;
                    i31Var.f = 1;
                    c = 2;
                }
                i31Var.e = codePointAt;
                if (c == 1) {
                    i6 = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                    if (i6 < i2) {
                        codePointAt = Character.codePointAt(charSequence, i6);
                    }
                } else if (c == 2) {
                    int charCount = Character.charCount(codePointAt) + i6;
                    if (charCount < i2) {
                        codePointAt = Character.codePointAt(charSequence, charCount);
                    }
                    i6 = charCount;
                } else if (c == 3) {
                    if (z || !w(charSequence, i4, i6, i31Var.d.b)) {
                        z2 = g31Var.c(charSequence, i4, i6, i31Var.d.b);
                        i5++;
                    }
                }
            }
        }
        if (i31Var.a == 2 && i31Var.c.b != null && ((i31Var.f > 1 || i31Var.b()) && i5 < i3 && z2 && (z || !w(charSequence, i4, i6, i31Var.c.b)))) {
            g31Var.c(charSequence, i4, i6, i31Var.c.b);
        }
        return g31Var.a();
    }

    public void z(Object obj) {
        long a = ho4.a();
        if (a == zx4.a) {
            this.q = obj;
            return;
        }
        synchronized (this.p) {
            vx4 vx4Var = (vx4) ((AtomicReference) this.o).get();
            int a2 = vx4Var.a(a);
            if (a2 < 0) {
                ((AtomicReference) this.o).set(vx4Var.b(a, obj));
            } else {
                vx4Var.c[a2] = obj;
            }
        }
    }

    @Override // defpackage.rr5
    public Object zza() {
        return new eb6((u27) ((rr5) this.o).zza(), (a06) ((rr5) this.p).zza(), ((o8) ((m04) this.q).p).a);
    }

    public /* synthetic */ sk(Object obj, Object obj2, Object obj3) {
        this.o = obj;
        this.p = obj2;
        this.q = obj3;
    }
}
