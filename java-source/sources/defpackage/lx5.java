package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lx5 implements ly5, a41, id3, bq4 {
    public final /* synthetic */ byte o;
    public Object p;
    public Object q;

    public lx5(byte b) {
        this.o = b;
        switch (b) {
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                this.p = new HashMap();
                this.q = new HashMap();
                break;
            case 6:
                break;
            default:
                this.p = new HashMap();
                this.q = new ex5((byte) 6);
                ex5 ex5Var = new ex5((byte) 0);
                wy5 wy5Var = wy5.t;
                ArrayList arrayList = ex5Var.a;
                arrayList.add(wy5Var);
                arrayList.add(wy5.u);
                arrayList.add(wy5.v);
                arrayList.add(wy5.w);
                arrayList.add(wy5.x);
                arrayList.add(wy5.y);
                arrayList.add(wy5.z);
                c(ex5Var);
                ex5 ex5Var2 = new ex5((byte) 1);
                wy5 wy5Var2 = wy5.K;
                ArrayList arrayList2 = ex5Var2.a;
                arrayList2.add(wy5Var2);
                arrayList2.add(wy5.X);
                arrayList2.add(wy5.Y);
                arrayList2.add(wy5.Z);
                arrayList2.add(wy5.a0);
                arrayList2.add(wy5.c0);
                arrayList2.add(wy5.d0);
                arrayList2.add(wy5.i0);
                c(ex5Var2);
                ex5 ex5Var3 = new ex5((byte) 2);
                wy5 wy5Var3 = wy5.r;
                ArrayList arrayList3 = ex5Var3.a;
                arrayList3.add(wy5Var3);
                arrayList3.add(wy5.A);
                arrayList3.add(wy5.B);
                arrayList3.add(wy5.C);
                arrayList3.add(wy5.H);
                arrayList3.add(wy5.E);
                arrayList3.add(wy5.I);
                arrayList3.add(wy5.M);
                arrayList3.add(wy5.b0);
                arrayList3.add(wy5.n0);
                arrayList3.add(wy5.q0);
                arrayList3.add(wy5.t0);
                arrayList3.add(wy5.u0);
                c(ex5Var3);
                ex5 ex5Var4 = new ex5((byte) 3);
                wy5 wy5Var4 = wy5.q;
                ArrayList arrayList4 = ex5Var4.a;
                arrayList4.add(wy5Var4);
                arrayList4.add(wy5.h0);
                arrayList4.add(wy5.k0);
                c(ex5Var4);
                ex5 ex5Var5 = new ex5((byte) 4);
                wy5 wy5Var5 = wy5.N;
                ArrayList arrayList5 = ex5Var5.a;
                arrayList5.add(wy5Var5);
                arrayList5.add(wy5.O);
                arrayList5.add(wy5.P);
                arrayList5.add(wy5.Q);
                arrayList5.add(wy5.R);
                arrayList5.add(wy5.S);
                arrayList5.add(wy5.T);
                arrayList5.add(wy5.y0);
                c(ex5Var5);
                ex5 ex5Var6 = new ex5((byte) 5);
                wy5 wy5Var6 = wy5.p;
                ArrayList arrayList6 = ex5Var6.a;
                arrayList6.add(wy5Var6);
                arrayList6.add(wy5.J);
                arrayList6.add(wy5.e0);
                arrayList6.add(wy5.f0);
                arrayList6.add(wy5.g0);
                arrayList6.add(wy5.l0);
                arrayList6.add(wy5.m0);
                arrayList6.add(wy5.o0);
                arrayList6.add(wy5.p0);
                arrayList6.add(wy5.s0);
                c(ex5Var6);
                ex5 ex5Var7 = new ex5((byte) 7);
                wy5 wy5Var7 = wy5.s;
                ArrayList arrayList7 = ex5Var7.a;
                arrayList7.add(wy5Var7);
                arrayList7.add(wy5.D);
                arrayList7.add(wy5.F);
                arrayList7.add(wy5.G);
                arrayList7.add(wy5.L);
                arrayList7.add(wy5.U);
                arrayList7.add(wy5.V);
                arrayList7.add(wy5.W);
                arrayList7.add(wy5.j0);
                arrayList7.add(wy5.r0);
                arrayList7.add(wy5.v0);
                arrayList7.add(wy5.w0);
                arrayList7.add(wy5.x0);
                c(ex5Var7);
                break;
        }
    }

    @Override // defpackage.a41
    public /* bridge */ /* synthetic */ a41 a(Class cls, ec3 ec3Var) {
        ((HashMap) this.p).put(cls, ec3Var);
        ((HashMap) this.q).remove(cls);
        return this;
    }

    @Override // defpackage.ly5
    public m40 b(iw5 iw5Var) {
        m40 m = ((m40) this.p).m();
        m.t((String) this.q, iw5Var);
        return m;
    }

    public void c(ex5 ex5Var) {
        ArrayList arrayList = ex5Var.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((HashMap) this.p).put(Integer.valueOf(((wy5) obj).o).toString(), ex5Var);
        }
    }

    public iw5 d(m40 m40Var, iw5 iw5Var) {
        je6.k(m40Var);
        if (!(iw5Var instanceof mw5)) {
            return iw5Var;
        }
        mw5 mw5Var = (mw5) iw5Var;
        ArrayList arrayList = mw5Var.p;
        String str = mw5Var.o;
        HashMap hashMap = (HashMap) this.p;
        return (hashMap.containsKey(str) ? (ex5) hashMap.get(str) : (ex5) this.q).a(str, m40Var, arrayList);
    }

    @Override // defpackage.bq4
    public Object get() {
        switch (this.o) {
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((dx) ((au6) this.p).p).a(((ir5) this.q).p());
            default:
                Context context = (Context) this.p;
                Boolean bool = gw6.a;
                File filesDir = context.getFilesDir();
                if (filesDir == null) {
                    SystemClock.sleep(100L);
                    filesDir = context.getFilesDir();
                    if (filesDir == null) {
                        kp.w("getFilesDir returned null twice.");
                        return null;
                    }
                }
                String valueOf = String.valueOf(filesDir);
                String str = File.separator;
                int length = valueOf.length();
                int length2 = String.valueOf(str).length();
                int length3 = String.valueOf(str).length();
                int length4 = String.valueOf(str).length();
                String str2 = (String) this.q;
                StringBuilder sb = new StringBuilder(str2.length() + length + length2 + 22 + length3 + 6 + length4);
                ru3.y(sb, valueOf, str, "phenotype_storage_info", str);
                return yk2.f(sb, "shared", str, str2);
        }
    }

    @Override // defpackage.id3
    public void j(t67 t67Var) {
        o57 o57Var = (o57) this.p;
        ms4 ms4Var = (ms4) this.q;
        synchronized (o57Var.f) {
            o57Var.e.remove(ms4Var);
        }
    }

    public /* synthetic */ lx5(Object obj, Object obj2, boolean z, byte b) {
        this.o = b;
        this.q = obj;
        this.p = obj2;
    }

    public /* synthetic */ lx5(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    public lx5(ki0 ki0Var) {
        this.o = (byte) 5;
        this.q = new jq6();
        this.p = ki0Var;
        av6.s();
    }

    public lx5(AppMeasurementSdk appMeasurementSdk, c23 c23Var) {
        this.o = (byte) 3;
        this.q = c23Var;
        appMeasurementSdk.a(new y26(this, (byte) 0));
        this.p = new HashSet();
    }

    public lx5(ArrayList arrayList) {
        this.o = (byte) 11;
        List list = Collections.EMPTY_LIST;
        this.p = new HashMap();
        new HashMap();
        this.q = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            o67 o67Var = (o67) it.next();
            if (TextUtils.isEmpty(o67Var.a())) {
                Log.w("MobStore.FileStorage", "Cannot register backend, name empty");
            } else {
                o67 o67Var2 = (o67) ((HashMap) this.p).put(o67Var.a(), o67Var);
                if (o67Var2 != null) {
                    String canonicalName = o67Var2.getClass().getCanonicalName();
                    String canonicalName2 = o67Var.getClass().getCanonicalName();
                    kp.q(ge.j(new StringBuilder(String.valueOf(canonicalName).length() + 30 + String.valueOf(canonicalName2).length()), "Cannot override Backend ", canonicalName, " with ", canonicalName2));
                    throw null;
                }
            }
        }
        Iterator it2 = list.iterator();
        if (!it2.hasNext()) {
            ((ArrayList) this.q).addAll(list);
        } else {
            it2.next().getClass();
            kp.x();
            throw null;
        }
    }
}
