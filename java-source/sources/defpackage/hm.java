package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.util.LruCache;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class hm extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                ((hm) r((ne0) obj2, (ai0) obj)).t(t45Var);
                break;
            case 1:
                ((hm) r((ne0) obj2, (ai0) obj)).t(t45Var);
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ((hm) r((ne0) obj2, (ai0) obj)).t(t45Var);
                break;
            case 5:
                break;
            case 6:
                ((hm) r((ne0) obj2, (ai0) obj)).t(t45Var);
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ((hm) r((ne0) obj2, (ai0) obj)).t(t45Var);
                break;
            case 9:
                ((hm) r((ne0) obj2, (ai0) obj)).t(t45Var);
                break;
            case 10:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 11:
                break;
            case w17.c /* 12 */:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 13:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 14:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case ho4.e /* 15 */:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 16:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 17:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 18:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 19:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 20:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 21:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 22:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 23:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 24:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 25:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 26:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 27:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            case 28:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
            default:
                ((hm) r((ne0) obj2, (m83) obj)).t(t45Var);
                break;
        }
        return t45Var;
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.u;
        switch (b) {
            case u42.s /* 0 */:
                return new hm((gq2) this.t, (zf1) obj2, ne0Var, (byte) 0);
            case 1:
                return new hm((x10) this.t, (String) obj2, ne0Var, (byte) 1);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                hm hmVar = new hm((zk0) obj2, ne0Var, (byte) 2);
                hmVar.t = obj;
                return hmVar;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return new hm((d20) this.t, (Resources) obj2, ne0Var, (byte) 3);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new hm((w) this.t, (String) obj2, ne0Var, (byte) 4);
            case 5:
                return new hm((g11) this.t, (bk) obj2, ne0Var, (byte) 5);
            case 6:
                return new hm((or2) this.t, (el1) obj2, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return new hm((Context) this.t, (Uri) obj2, ne0Var, (byte) 7);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                hm hmVar2 = new hm((la) obj2, ne0Var, (byte) 8);
                hmVar2.t = obj;
                return hmVar2;
            case 9:
                return new hm((ob2) this.t, (w83) obj2, ne0Var, (byte) 9);
            case 10:
                hm hmVar3 = new hm((bg1) obj2, ne0Var, (byte) 10);
                hmVar3.t = obj;
                return hmVar3;
            case 11:
                return new hm((k5) this.t, (Uri) obj2, ne0Var, (byte) 11);
            case w17.c /* 12 */:
                hm hmVar4 = new hm((hi1) obj2, ne0Var, (byte) 12);
                hmVar4.t = obj;
                return hmVar4;
            case 13:
                hm hmVar5 = new hm((Set) obj2, ne0Var, (byte) 13);
                hmVar5.t = obj;
                return hmVar5;
            case 14:
                hm hmVar6 = new hm((xf2) obj2, ne0Var, (byte) 14);
                hmVar6.t = obj;
                return hmVar6;
            case ho4.e /* 15 */:
                hm hmVar7 = new hm((q1) obj2, ne0Var, (byte) 15);
                hmVar7.t = obj;
                return hmVar7;
            case 16:
                hm hmVar8 = new hm((o50) obj2, ne0Var, (byte) 16);
                hmVar8.t = obj;
                return hmVar8;
            case 17:
                hm hmVar9 = new hm((f70) obj2, ne0Var, (byte) 17);
                hmVar9.t = obj;
                return hmVar9;
            case 18:
                hm hmVar10 = new hm((qx0) obj2, ne0Var, (byte) 18);
                hmVar10.t = obj;
                return hmVar10;
            case 19:
                hm hmVar11 = new hm((t01) obj2, ne0Var, (byte) 19);
                hmVar11.t = obj;
                return hmVar11;
            case 20:
                hm hmVar12 = new hm((zm1) obj2, ne0Var, (byte) 20);
                hmVar12.t = obj;
                return hmVar12;
            case 21:
                hm hmVar13 = new hm((jp1) obj2, ne0Var, (byte) 21);
                hmVar13.t = obj;
                return hmVar13;
            case 22:
                hm hmVar14 = new hm((xu1) obj2, ne0Var, (byte) 22);
                hmVar14.t = obj;
                return hmVar14;
            case 23:
                hm hmVar15 = new hm((cz1) obj2, ne0Var, (byte) 23);
                hmVar15.t = obj;
                return hmVar15;
            case 24:
                hm hmVar16 = new hm((n32) obj2, ne0Var, (byte) 24);
                hmVar16.t = obj;
                return hmVar16;
            case 25:
                hm hmVar17 = new hm((m42) obj2, ne0Var, (byte) 25);
                hmVar17.t = obj;
                return hmVar17;
            case 26:
                hm hmVar18 = new hm((Integer) obj2, ne0Var, (byte) 26);
                hmVar18.t = obj;
                return hmVar18;
            case 27:
                hm hmVar19 = new hm((v42) obj2, ne0Var, (byte) 27);
                hmVar19.t = obj;
                return hmVar19;
            case 28:
                hm hmVar20 = new hm((fb2) obj2, ne0Var, (byte) 28);
                hmVar20.t = obj;
                return hmVar20;
            default:
                hm hmVar21 = new hm((cz2) obj2, ne0Var, (byte) 29);
                hmVar21.t = obj;
                return hmVar21;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    @Override // defpackage.ax
    public final Object t(Object obj) {
        boolean z;
        Unsafe unsafe;
        long j;
        int intVolatile;
        ?? r18;
        Object obj2;
        byte b;
        t45 t45Var;
        Object obj3;
        Object next;
        sa2 sa2Var;
        int read;
        byte b2 = this.s;
        byte b3 = 2;
        boolean z2 = true;
        byte b4 = 0;
        t45 t45Var2 = t45.a;
        Object obj4 = this.u;
        switch (b2) {
            case u42.s /* 0 */:
                u42.R(obj);
                if (((gq2) this.t) == null) {
                    ((zf1) obj4).a();
                }
                return t45Var2;
            case 1:
                u42.R(obj);
                ((x10) this.t).j((String) obj4);
                return t45Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                u42.R(obj);
                ai0 ai0Var = (ai0) this.t;
                zk0 zk0Var = (zk0) obj4;
                yb2 yb2Var = (yb2) zk0Var.b.getAndSet(null);
                AtomicReference atomicReference = zk0Var.b;
                zm4 M = kp0.M(ai0Var, null, new x7(yb2Var, zk0Var, null, b3), 3);
                while (true) {
                    if (atomicReference.compareAndSet(null, M)) {
                        z = true;
                    } else if (atomicReference.get() != null) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                u42.R(obj);
                LruCache lruCache = su0.a;
                d20 d20Var = (d20) this.t;
                Resources resources = (Resources) obj4;
                d20Var.getClass();
                resources.getClass();
                LruCache lruCache2 = su0.a;
                ru0 ru0Var = (ru0) lruCache2.get(d20Var);
                if (ru0Var != null) {
                    return ru0Var;
                }
                Bitmap b5 = d20Var.b((b33.W(1087.0647f) & 4294967295L) | 2147483648000L, resources);
                ru0 ru0Var2 = new ru0(new z8(b5), c53.g(b5, 1.2437811f, true));
                lruCache2.put(d20Var, ru0Var2);
                return ru0Var2;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                u42.R(obj);
                try {
                    ((w) this.t).k((String) obj4);
                } catch (SecurityException unused) {
                }
                return t45Var2;
            case 5:
                u42.R(obj);
                return ((g11) this.t).c.l(((bk) obj4).a);
            case 6:
                u42.R(obj);
                or2 or2Var = (or2) this.t;
                int i = el1.c;
                long j2 = el1.b;
                or2Var.a = j2;
                ((el1) obj4).a(j2);
                return t45Var2;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                u42.R(obj);
                Context context = (Context) this.t;
                Uri uri = (Uri) obj4;
                context.getClass();
                try {
                    Bitmap decodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(context.getContentResolver(), uri), new q95(b4));
                    decodeBitmap.getClass();
                    return new z8(decodeBitmap);
                } catch (IOException | SecurityException unused2) {
                    return null;
                }
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                ai0 ai0Var2 = (ai0) this.t;
                u42.R(obj);
                rh0 j3 = ai0Var2.j();
                la laVar = (la) obj4;
                try {
                    yx4 yx4Var = new yx4();
                    yx4Var.t = or4.F(or4.w(j3), yx4Var);
                    try {
                        do {
                            unsafe = cq.a;
                            j = yx4.u;
                            intVolatile = unsafe.getIntVolatile(yx4Var, j);
                            if (intVolatile != 0) {
                                if (intVolatile != 2 && intVolatile != 3) {
                                    yx4.p(intVolatile);
                                    throw null;
                                }
                            }
                            laVar.a();
                            return t45Var2;
                        } while (!unsafe.compareAndSwapInt(yx4Var, j, intVolatile, 0));
                        laVar.a();
                        return t45Var2;
                    } finally {
                        yx4Var.o();
                    }
                } catch (InterruptedException e) {
                    throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e);
                }
            case 9:
                u42.R(obj);
                w83 w83Var = (w83) obj4;
                WeakHashMap weakHashMap = nb2.a;
                sa2 sa2Var2 = (sa2) w83Var.getValue();
                ob2 ob2Var = (ob2) this.t;
                long currentTimeMillis = System.currentTimeMillis();
                sa2Var2.getClass();
                ob2 ob2Var2 = sa2Var2.a;
                ob2Var2.getClass();
                ArrayList a = ob2Var2.a();
                ArrayList arrayList = new ArrayList(w70.s(a, 10));
                int size = a.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj5 = a.get(i2);
                    i2++;
                    arrayList.add(k17.a((ra2) obj5));
                }
                Set Q0 = v70.Q0(arrayList);
                ArrayList a2 = ob2Var.a();
                int size2 = a2.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size2) {
                        obj2 = a2.get(i3);
                        i3++;
                        r18 = z2;
                        if (Q0.contains(k17.a((ra2) obj2))) {
                            z2 = r18 == true ? 1 : 0;
                        }
                    } else {
                        r18 = z2;
                        obj2 = null;
                    }
                }
                ra2 ra2Var = (ra2) obj2;
                List list = ob2Var.b;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj6 : list) {
                    if (obj6 instanceof lt2) {
                        arrayList2.add(obj6);
                    }
                }
                ArrayList arrayList3 = new ArrayList(w70.s(arrayList2, 10));
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj7 = arrayList2.get(i4);
                    i4++;
                    arrayList3.add(((lt2) obj7).a);
                }
                Set Q02 = v70.Q0(arrayList3);
                List list2 = ob2Var2.b;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj8 : list2) {
                    if (obj8 instanceof lt2) {
                        arrayList4.add(obj8);
                    }
                }
                int size4 = arrayList4.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size4) {
                        obj3 = arrayList4.get(i5);
                        i5++;
                        lt2 lt2Var = (lt2) obj3;
                        if (Q02.contains(lt2Var.a)) {
                            b = b4;
                            t45Var = t45Var2;
                        } else {
                            b = b4;
                            t45Var = t45Var2;
                            if (lt2Var.b <= currentTimeMillis + 2000) {
                            }
                        }
                        b4 = b;
                        t45Var2 = t45Var;
                    } else {
                        b = b4;
                        t45Var = t45Var2;
                        obj3 = null;
                    }
                }
                lt2 lt2Var2 = (lt2) obj3;
                qa2 qa2Var = lt2Var2 != null ? new qa2(lt2Var2.a, lt2Var2.b) : null;
                ra2[] ra2VarArr = new ra2[2];
                ra2VarArr[b] = ra2Var;
                ra2VarArr[r18] = qa2Var;
                Iterator it = aq.u0(ra2VarArr).iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int b6 = k17.b((ra2) next);
                        do {
                            Object next2 = it.next();
                            int b7 = k17.b((ra2) next2);
                            if (b6 > b7) {
                                next = next2;
                                b6 = b7;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                ra2 ra2Var2 = (ra2) next;
                if (ra2Var2 == null) {
                    sa2Var = sa2.a(sa2Var2, ob2Var, 0L, 14);
                } else {
                    ra2 ra2Var3 = sa2Var2.b;
                    ra2 ra2Var4 = (ra2Var3 == null || currentTimeMillis >= sa2Var2.d) ? null : ra2Var3;
                    sa2Var = (ra2Var4 == null || currentTimeMillis - sa2Var2.c >= 400 || k17.b(ra2Var4) >= k17.b(ra2Var2)) ? new sa2(ob2Var, ra2Var2, currentTimeMillis, currentTimeMillis + 1500) : sa2.a(sa2Var2, ob2Var, currentTimeMillis + 1500, 6);
                }
                w83Var.setValue(sa2Var);
                return t45Var;
            case 10:
                u42.R(obj);
                ((bg1) obj4).k((m83) this.t);
                return t45Var2;
            case 11:
                u42.R(obj);
                try {
                    InputStream openInputStream = ((Context) ((k5) this.t).d).getContentResolver().openInputStream((Uri) obj4);
                    if (openInputStream != null) {
                        try {
                            byte[] bArr = ww.a;
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr2 = new byte[8192];
                            while (byteArrayOutputStream.size() < 16777216 && (read = openInputStream.read(bArr2, 0, Math.min(8192, 16777216 - byteArrayOutputStream.size()))) >= 0) {
                                byteArrayOutputStream.write(bArr2, 0, read);
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            byteArray.getClass();
                            String b8 = ww.b(byteArray);
                            openInputStream.close();
                            return b8;
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                kp0.w(openInputStream, th);
                                throw th2;
                            }
                        }
                    }
                } catch (IOException | SecurityException unused3) {
                }
                return null;
            case w17.c /* 12 */:
                m83 m83Var = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var = gk2.P0;
                Integer num = (Integer) m83Var.c(iu3Var);
                m83Var.f(iu3Var, new Integer((1 << ((hi1) obj4).ordinal()) | (num != null ? num.intValue() : 0)));
                return t45Var2;
            case 13:
                m83 m83Var2 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var2 = gk2.g;
                m83Var2.e(gk2.K, (Set) obj4);
                return t45Var2;
            case 14:
                m83 m83Var3 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var3 = gk2.g;
                xf2 xf2Var = (xf2) obj4;
                m83Var3.e(gk2.g, Boolean.valueOf(xf2Var.a));
                m83Var3.e(gk2.h, xf2Var.b.name());
                m83Var3.e(gk2.i, xf2Var.c.name());
                m83Var3.e(gk2.k, Boolean.valueOf(xf2Var.e));
                m83Var3.e(gk2.l, Boolean.valueOf(xf2Var.f));
                m83Var3.e(gk2.m, Boolean.valueOf(xf2Var.g));
                m83Var3.e(gk2.n, Boolean.valueOf(xf2Var.h));
                m83Var3.e(gk2.o, Boolean.valueOf(xf2Var.i));
                m83Var3.e(gk2.p0, xf2Var.j.name());
                m83Var3.e(gk2.q0, new Integer(b33.y(xf2Var.k, 4, 5)));
                m83Var3.e(gk2.r0, Boolean.valueOf(xf2Var.l));
                m83Var3.e(gk2.q, new Long(xf2Var.m));
                m83Var3.e(gk2.p, Boolean.valueOf(xf2Var.n));
                m83Var3.e(gk2.r, xf2Var.o.name());
                m83Var3.e(gk2.s, xf2Var.p.name());
                m83Var3.e(gk2.t, xf2Var.q.name());
                m83Var3.e(gk2.u, xf2Var.r.name());
                m83Var3.e(gk2.D, Boolean.valueOf(xf2Var.x));
                iu3 iu3Var4 = gk2.E;
                String str = xf2Var.y;
                if (str == null) {
                    str = "";
                }
                m83Var3.e(iu3Var4, str);
                m83Var3.e(gk2.F, xf2Var.z.name());
                m83Var3.e(gk2.G, Boolean.valueOf(xf2Var.A));
                m83Var3.e(gk2.H, Boolean.valueOf(xf2Var.B));
                m83Var3.e(gk2.L, xf2Var.D.name());
                m83Var3.e(gk2.M, xf2Var.E.name());
                iu3 iu3Var5 = gk2.N;
                Integer num2 = xf2Var.F;
                m83Var3.e(iu3Var5, new Integer(num2 != null ? num2.intValue() : 0));
                m83Var3.e(gk2.O, xf2Var.G.name());
                m83Var3.e(gk2.P, xf2Var.H.name());
                m83Var3.e(gk2.Q, new Float(xf2Var.I));
                m83Var3.e(gk2.R, Boolean.valueOf(xf2Var.J));
                m83Var3.e(gk2.S, Boolean.valueOf(xf2Var.K));
                m83Var3.e(gk2.T, xf2Var.L.a());
                m83Var3.e(gk2.U, Boolean.valueOf(xf2Var.M));
                m83Var3.e(gk2.V, xf2Var.N.name());
                m83Var3.e(gk2.h0, Boolean.valueOf(xf2Var.O));
                m83Var3.e(gk2.i0, Boolean.valueOf(xf2Var.P));
                m83Var3.e(gk2.W, xf2Var.Q.name());
                m83Var3.e(gk2.X, xf2Var.R.name());
                m83Var3.e(gk2.Y, xf2Var.B0.name());
                m83Var3.e(gk2.Z, xf2Var.C0.name());
                m83Var3.e(gk2.a0, Boolean.valueOf(xf2Var.S));
                m83Var3.e(gk2.b0, Boolean.valueOf(xf2Var.T));
                m83Var3.e(gk2.c0, Boolean.valueOf(xf2Var.U));
                m83Var3.e(gk2.d0, Boolean.valueOf(xf2Var.V));
                m83Var3.e(gk2.e0, Boolean.valueOf(xf2Var.W));
                m83Var3.e(gk2.f0, Boolean.valueOf(xf2Var.X));
                m83Var3.e(gk2.j0, xf2Var.Z.name());
                m83Var3.e(gk2.k0, Boolean.valueOf(xf2Var.a0));
                m83Var3.e(gk2.l0, Boolean.valueOf(xf2Var.b0));
                m83Var3.e(gk2.m0, xf2Var.c0.name());
                m83Var3.e(gk2.n0, Boolean.valueOf(xf2Var.d0));
                m83Var3.e(gk2.o0, Boolean.valueOf(xf2Var.e0));
                m83Var3.e(gk2.s0, Boolean.valueOf(xf2Var.f0));
                m83Var3.e(gk2.t0, Boolean.valueOf(xf2Var.g0));
                m83Var3.e(gk2.u0, Boolean.valueOf(xf2Var.h0));
                m83Var3.e(gk2.L0, xf2Var.y0.name());
                m83Var3.e(gk2.y0, xf2Var.l0.b());
                m83Var3.e(gk2.z0, Boolean.valueOf(xf2Var.m0));
                m83Var3.e(gk2.A0, Boolean.valueOf(xf2Var.n0));
                return t45Var2;
            case ho4.e /* 15 */:
                m83 m83Var4 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var6 = gk2.g;
                m83Var4.e(gk2.P, ((q1) obj4).name());
                return t45Var2;
            case 16:
                m83 m83Var5 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var7 = gk2.g;
                o50 o50Var = (o50) obj4;
                m83Var5.e(gk2.X, o50Var.name());
                if (o50Var == o50.q) {
                    m83Var5.e(gk2.f0, Boolean.FALSE);
                }
                return t45Var2;
            case 17:
                m83 m83Var6 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var8 = gk2.g;
                m83Var6.e(gk2.Y, ((f70) obj4).name());
                return t45Var2;
            case 18:
                m83 m83Var7 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var9 = gk2.g;
                m83Var7.e(gk2.p0, ((qx0) obj4).name());
                return t45Var2;
            case 19:
                m83 m83Var8 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var10 = gk2.g;
                m83Var8.e(gk2.m0, ((t01) obj4).name());
                return t45Var2;
            case 20:
                m83 m83Var9 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var11 = gk2.g;
                m83Var9.e(gk2.h, ((zm1) obj4).name());
                return t45Var2;
            case 21:
                m83 m83Var10 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var12 = gk2.g;
                m83Var10.e(gk2.T, ((jp1) obj4).a());
                return t45Var2;
            case 22:
                m83 m83Var11 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var13 = gk2.g;
                m83Var11.e(gk2.V, ((xu1) obj4).name());
                return t45Var2;
            case 23:
                m83 m83Var12 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var14 = gk2.g;
                m83Var12.e(gk2.j0, ((cz1) obj4).name());
                return t45Var2;
            case 24:
                m83 m83Var13 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var15 = gk2.g;
                m83Var13.e(gk2.L, ((n32) obj4).name());
                return t45Var2;
            case 25:
                m83 m83Var14 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var16 = gk2.g;
                m83Var14.e(gk2.F, ((m42) obj4).name());
                return t45Var2;
            case 26:
                m83 m83Var15 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var17 = gk2.g;
                Integer num3 = (Integer) obj4;
                m83Var15.e(gk2.N, new Integer(num3 != null ? num3.intValue() : 0));
                return t45Var2;
            case 27:
                m83 m83Var16 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var18 = gk2.g;
                m83Var16.e(gk2.M, ((v42) obj4).name());
                return t45Var2;
            case 28:
                m83 m83Var17 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var19 = gk2.g;
                fb2 fb2Var = (fb2) obj4;
                m83Var17.e(gk2.W, fb2Var.name());
                if (fb2Var == fb2.q) {
                    m83Var17.e(gk2.d0, Boolean.FALSE);
                }
                return t45Var2;
            default:
                m83 m83Var18 = (m83) this.t;
                u42.R(obj);
                iu3 iu3Var20 = gk2.g;
                m83Var18.e(gk2.y0, ((cz2) obj4).b());
                return t45Var2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
    }
}
