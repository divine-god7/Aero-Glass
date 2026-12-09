package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class fi {
    public final Object a;
    public final Object b;
    public Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;

    public fi(byte b) {
        switch (b) {
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                Boolean bool = Boolean.FALSE;
                this.b = ux5.x(bool);
                this.c = new pm3(1.0f);
                this.d = ux5.x(bool);
                this.e = new pm3(1.0f);
                this.f = ux5.x(bool);
                this.g = ux5.x(new o15(o15.b));
                this.a = ux5.x(bool);
                this.h = ux5.x(new b80(b80.k));
                break;
            default:
                long[] jArr = u64.a;
                this.b = new q83();
                r83 r83Var = v64.a;
                this.d = new r83();
                this.a = new ArrayList();
                this.e = new ArrayList();
                this.f = new ArrayList();
                this.g = new ArrayList();
                this.h = new ArrayList();
                break;
        }
    }

    public static void e(JSONObject jSONObject, String str) {
        String str2 = str + jSONObject.toString();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str2, null);
        }
    }

    public static int h(int[] iArr, tn2 tn2Var) {
        int d = tn2Var.d();
        int a = tn2Var.a() + d;
        int i = 0;
        while (d < a) {
            int h = tn2Var.h() + tn2Var.e() + iArr[d];
            iArr[d] = h;
            i = Math.max(i, h);
            d++;
        }
        return i;
    }

    public void a(int i, Object obj) {
        ge.q(((q83) this.b).g(obj));
    }

    public qd4 b(int i) {
        qd4 qd4Var = null;
        try {
            if (!ru3.a(2, i)) {
                JSONObject m = ((qs1) this.e).m();
                if (m != null) {
                    qd4 p = ((k44) this.d).p(m);
                    e(m, "Loaded cached settings: ");
                    long currentTimeMillis = System.currentTimeMillis();
                    if (ru3.a(3, i) || p.c >= currentTimeMillis) {
                        try {
                            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                                Log.v("FirebaseCrashlytics", "Returning cached settings.", null);
                            }
                            return p;
                        } catch (Exception e) {
                            qd4Var = p;
                            e = e;
                            Log.e("FirebaseCrashlytics", "Failed to get cached settings", e);
                            return qd4Var;
                        }
                    }
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Cached settings have expired.", null);
                        return null;
                    }
                } else if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "No cached settings data found.", null);
                }
            }
            return null;
        } catch (Exception e2) {
            e = e2;
        }
    }

    public long c() {
        ArrayList arrayList = (ArrayList) this.h;
        if (arrayList.size() <= 0) {
            return 0L;
        }
        ge.q(arrayList.get(0));
        throw null;
    }

    public qd4 d() {
        return (qd4) ((AtomicReference) this.a).get();
    }

    public void f(int i, int i2, ArrayList arrayList, v73 v73Var, ur5 ur5Var, boolean z, int i3, boolean z2, int i4, int i5) {
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Throwable th;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        byte b;
        int i6;
        ArrayList arrayList8 = (ArrayList) this.e;
        ArrayList arrayList9 = (ArrayList) this.a;
        r83 r83Var = (r83) this.d;
        Object obj = this.b;
        q83 q83Var = (q83) obj;
        ArrayList arrayList10 = (ArrayList) this.g;
        ArrayList arrayList11 = (ArrayList) this.f;
        v73 v73Var2 = (v73) this.c;
        this.c = v73Var;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            tn2 tn2Var = (tn2) arrayList.get(i7);
            int size2 = tn2Var.g().size();
            int i8 = 0;
            while (i8 < size2) {
                ((ar3) tn2Var.g().get(i8)).k();
                i8++;
                obj = obj;
            }
        }
        Object obj2 = obj;
        if (q83Var.i()) {
            g();
            return;
        }
        boolean z3 = z || !z2;
        Object[] objArr = q83Var.b;
        long[] jArr = q83Var.a;
        int length = jArr.length - 2;
        int i9 = 8;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j = jArr[i10];
                arrayList2 = arrayList10;
                arrayList3 = arrayList11;
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j & 255) < 128) {
                            i6 = i9;
                            r83Var.a(objArr[(i10 << 3) + i12]);
                        } else {
                            i6 = i9;
                        }
                        j >>= i6;
                        i12++;
                        i9 = i6;
                    }
                    if (i11 != i9) {
                        break;
                    }
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                arrayList10 = arrayList2;
                arrayList11 = arrayList3;
                i9 = 8;
            }
        } else {
            arrayList2 = arrayList10;
            arrayList3 = arrayList11;
        }
        int size3 = arrayList.size();
        for (int i13 = 0; i13 < size3; i13++) {
            tn2 tn2Var2 = (tn2) arrayList.get(i13);
            r83Var.l(tn2Var2.getKey());
            int size4 = tn2Var2.g().size();
            for (int i14 = 0; i14 < size4; i14++) {
                ((ar3) tn2Var2.g().get(i14)).k();
            }
            ge.q(((q83) obj2).k(tn2Var2.getKey()));
        }
        int[] iArr = new int[i3];
        Throwable th2 = null;
        if (z3 && v73Var2 != null) {
            if (arrayList9.isEmpty()) {
                b = 0;
            } else {
                if (arrayList9.size() > 1) {
                    z70.j0(arrayList9, new kn2(v73Var2, (byte) 2));
                }
                if (arrayList9.size() > 0) {
                    tn2 tn2Var3 = (tn2) arrayList9.get(0);
                    h(iArr, tn2Var3);
                    Object g = q83Var.g(tn2Var3.getKey());
                    g.getClass();
                    ge.q(g);
                    tn2Var3.c(0);
                    throw null;
                }
                b = 0;
                Arrays.fill(iArr, 0, i3, 0);
            }
            if (!arrayList8.isEmpty()) {
                if (arrayList8.size() > 1) {
                    z70.j0(arrayList8, new kn2(v73Var2, b));
                }
                if (arrayList8.size() > 0) {
                    tn2 tn2Var4 = (tn2) arrayList8.get(b);
                    h(iArr, tn2Var4);
                    Object g2 = q83Var.g(tn2Var4.getKey());
                    g2.getClass();
                    ge.q(g2);
                    tn2Var4.c(b);
                    throw null;
                }
                Arrays.fill(iArr, (int) b, i3, (int) b);
            }
        }
        Object[] objArr2 = r83Var.b;
        long[] jArr2 = r83Var.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i15 = 0;
            while (true) {
                long j2 = jArr2[i15];
                th = th2;
                long[] jArr3 = jArr2;
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    int i17 = 0;
                    while (i17 < i16) {
                        if ((j2 & 255) < 128) {
                            arrayList7 = arrayList8;
                            ge.q(q83Var.g(objArr2[(i15 << 3) + i17]));
                        } else {
                            arrayList7 = arrayList8;
                        }
                        j2 >>= 8;
                        i17++;
                        arrayList8 = arrayList7;
                    }
                    arrayList4 = arrayList8;
                    if (i16 != 8) {
                        break;
                    }
                } else {
                    arrayList4 = arrayList8;
                }
                if (i15 == length2) {
                    break;
                }
                i15++;
                th2 = th;
                arrayList8 = arrayList4;
                jArr2 = jArr3;
            }
        } else {
            arrayList4 = arrayList8;
            th = null;
        }
        if (arrayList3.isEmpty()) {
            arrayList5 = arrayList3;
        } else {
            if (arrayList3.size() > 1) {
                arrayList5 = arrayList3;
                z70.j0(arrayList5, new kn2(v73Var, (byte) 3));
            } else {
                arrayList5 = arrayList3;
            }
            if (arrayList5.size() > 0) {
                tn2 tn2Var5 = (tn2) arrayList5.get(0);
                Object g3 = q83Var.g(tn2Var5.getKey());
                g3.getClass();
                ge.q(g3);
                h(iArr, tn2Var5);
                if (!z) {
                    throw th;
                }
                ((tn2) v70.v0(arrayList)).c(0);
                throw th;
            }
            Arrays.fill(iArr, 0, i3, 0);
        }
        if (arrayList2.isEmpty()) {
            arrayList6 = arrayList2;
        } else {
            byte b2 = 1;
            if (arrayList2.size() > 1) {
                arrayList6 = arrayList2;
                z70.j0(arrayList6, new kn2(v73Var, b2));
            } else {
                arrayList6 = arrayList2;
            }
            if (arrayList6.size() > 0) {
                tn2 tn2Var6 = (tn2) arrayList6.get(0);
                Object g4 = q83Var.g(tn2Var6.getKey());
                g4.getClass();
                ge.q(g4);
                h(iArr, tn2Var6);
                throw th;
            }
        }
        Collections.reverse(arrayList5);
        arrayList.addAll(0, arrayList5);
        arrayList.addAll(arrayList6);
        arrayList9.clear();
        arrayList4.clear();
        arrayList5.clear();
        arrayList6.clear();
        r83Var.b();
    }

    public void g() {
        q83 q83Var = (q83) this.b;
        if (q83Var.j()) {
            Object[] objArr = q83Var.c;
            long[] jArr = q83Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                ge.q(objArr[(i << 3) + i3]);
                                throw null;
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        }
                    }
                    if (i == length) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
            q83Var.a();
        }
    }

    public fi(Context context, zd4 zd4Var, av6 av6Var, k44 k44Var, qs1 qs1Var, p37 p37Var, tn0 tn0Var) {
        AtomicReference atomicReference = new AtomicReference();
        this.a = atomicReference;
        this.h = new AtomicReference(new ms4());
        this.b = context;
        this.c = zd4Var;
        this.d = k44Var;
        this.e = qs1Var;
        this.f = p37Var;
        this.g = tn0Var;
        atomicReference.set(y57.t(av6Var));
    }

    public fi(String str, String str2, ArrayList arrayList, String str3, String str4, String str5, String str6, q72 q72Var) {
        this.b = str;
        this.c = str2;
        this.a = arrayList;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = q72Var;
    }
}
