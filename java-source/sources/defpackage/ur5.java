package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class ur5 implements cm6 {
    public Object o;

    public ur5(byte b) {
        switch (b) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                s73 s73Var = s82.a;
                this.o = new s73();
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                this.o = new ConcurrentHashMap();
                break;
            default:
                this.o = new ArrayList();
                break;
        }
    }

    public abstract void A(int i, long j);

    public abstract void B(Object obj, long j, double d);

    public abstract void C(int i, long j);

    public abstract void D(int i, boolean z);

    public abstract void E(int i, String str);

    public abstract void F(int i, ir5 ir5Var);

    public void G() {
        xb6 xb6Var = ((ui6) this.o).u;
        ui6.m(xb6Var);
        xb6Var.G();
    }

    public abstract void H(ir5 ir5Var);

    public abstract void I(int i, byte[] bArr);

    public abstract void J(br5 br5Var);

    public abstract void K(byte b);

    public abstract void L(int i);

    public abstract void M(int i);

    public abstract void N(int i);

    public abstract void O(long j);

    public abstract void P(long j);

    public abstract void Q(String str);

    public int R() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    @Override // defpackage.cm6
    public av6 a() {
        return ((ui6) this.o).q;
    }

    @Override // defpackage.cm6
    public av6 b() {
        return ((ui6) this.o).y;
    }

    @Override // defpackage.cm6
    public gf6 d() {
        gf6 gf6Var = ((ui6) this.o).t;
        ui6.m(gf6Var);
        return gf6Var;
    }

    @Override // defpackage.cm6
    public xb6 e() {
        xb6 xb6Var = ((ui6) this.o).u;
        ui6.m(xb6Var);
        return xb6Var;
    }

    @Override // defpackage.cm6
    public Context f() {
        return ((ui6) this.o).o;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x003a, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean g(int r8, defpackage.kh1 r9, java.lang.Object r10) {
        /*
            r7 = this;
            java.util.ArrayList r0 = r9.a
            r1 = 1
            if (r0 != 0) goto La
            r10 = 0
            r7.h(r8, r9, r10)
            return r1
        La:
            int r2 = r0.size()
            r3 = 0
            r4 = r3
        L10:
            if (r4 >= r2) goto L3a
            java.lang.Object r5 = r0.get(r4)
            boolean r6 = r5 instanceof defpackage.dh1
            if (r6 == 0) goto L21
            if (r5 == r10) goto L1d
            goto L32
        L1d:
            r7.h(r3, r9, r5)
            return r1
        L21:
            boolean r6 = r5 instanceof defpackage.kh1
            if (r6 == 0) goto L35
            r6 = r5
            kh1 r6 = (defpackage.kh1) r6
            boolean r6 = r7.g(r8, r6, r10)
            if (r6 == 0) goto L32
            r7.h(r3, r9, r5)
            return r1
        L32:
            int r4 = r4 + 1
            goto L10
        L35:
            java.lang.String r7 = "Unexpected child source info "
            defpackage.kp.l(r5, r7)
        L3a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ur5.g(int, kh1, java.lang.Object):boolean");
    }

    public void h(int i, kh1 kh1Var, Object obj) {
        ((ArrayList) this.o).add(new rb0(i, null, null));
    }

    public List i(sn2 sn2Var, int i, long j) {
        s73 s73Var = (s73) this.o;
        List list = (List) s73Var.b(i);
        if (list != null) {
            return list;
        }
        List a = sn2Var.a(i);
        int size = a.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(((d33) a.get(i2)).e(j));
        }
        s73Var.i(i, arrayList);
        return arrayList;
    }

    public void j(int i, Object obj, kh1 kh1Var, Object obj2) {
        if (x92.j(obj, yb0.a)) {
            h(i, kh1Var, null);
        }
    }

    public void k() {
        if (R() > 0) {
            kp.w("Did not write as much data as expected.");
        } else {
            if (R() >= 0) {
                return;
            }
            kp.w("Wrote more data than expected.");
        }
    }

    public abstract Object l();

    public abstract void m(byte[] bArr, int i, int i2);

    public abstract boolean n(long j, Object obj);

    public Object o(do5 do5Var, fp6 fp6Var) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.o;
        Object obj = concurrentHashMap.get(do5Var);
        if (obj != null) {
            return obj;
        }
        Object l = l();
        Object putIfAbsent = concurrentHashMap.putIfAbsent(do5Var, l);
        if (putIfAbsent != null) {
            return putIfAbsent;
        }
        int b = fp6Var.b();
        for (int i = 0; i < b; i++) {
            if (d87.f.equals(fp6Var.c(i))) {
                fp6Var.d(i);
            }
        }
        return l;
    }

    public abstract void p(int i, int i2);

    public abstract void q(Object obj, long j, boolean z);

    public boolean r(Level level) {
        return true;
    }

    public abstract float s(long j, Object obj);

    public abstract void t(int i, int i2);

    public abstract void u(a87 a87Var);

    public abstract void v(int i, int i2);

    public abstract void w(Object obj, long j, float f);

    public void x(RuntimeException runtimeException, a87 a87Var) {
        Log.e("AbstractAndroidBackend", "Internal logging error", runtimeException);
    }

    public abstract double y(long j, Object obj);

    public abstract void z(int i, int i2);

    public ur5(ui6 ui6Var) {
        o35.t(ui6Var);
        this.o = ui6Var;
    }

    public /* synthetic */ ur5(Object obj) {
        this.o = obj;
    }
}
