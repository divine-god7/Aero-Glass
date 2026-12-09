package defpackage;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.AtomicFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class la5 {
    public final f44 a;
    public final n13 b;
    public final f44 c;
    public final i6 d;
    public final th0 e;
    public final Resources f;
    public final zd2 g;
    public final f44 h;
    public final m93 i;
    public final kn4 j;
    public final ay3 k;
    public final kn4 l;
    public final ha1 m;
    public final LinkedHashMap n;
    public final ha1 o;
    public final ha1 p;

    public la5(Context context) {
        lq0 lq0Var = vw0.a;
        bq0 bq0Var = bq0.q;
        bq0Var.getClass();
        f44 f44Var = new f44(context);
        File file = new File(context.getFilesDir(), "wallpaper");
        f44 f44Var2 = new f44(file, "wallpaper.properties");
        n13 n13Var = new n13(new File(context.getCacheDir(), "wallpaper-textures"));
        i6 i6Var = new i6(0, context, or4.class, "naturalDisplaySize", "naturalDisplaySize(Landroid/content/Context;)J", 1, (byte) 3);
        Resources resources = context.getResources();
        zd2 zd2Var = new zd2(f44Var2, n13Var, resources);
        f44 f44Var3 = new f44(file, "lock.properties");
        this.a = f44Var2;
        this.b = n13Var;
        this.c = f44Var;
        this.d = i6Var;
        this.e = bq0Var;
        this.f = resources;
        this.g = zd2Var;
        this.h = f44Var3;
        this.i = new m93();
        kn4 f = o35.f(eb5.a);
        this.j = f;
        ay3 e = or4.e(f);
        this.k = e;
        kn4 f2 = o35.f(null);
        this.l = f2;
        ha1 z = w70.z(new nb1(f, f2, new dm4(), (byte) 0));
        this.m = z;
        this.n = new LinkedHashMap();
        byte b = 4;
        this.o = w70.z(new va1(e, this, b));
        this.p = w70.z(new va1(z, this, b));
    }

    public static Object c(la5 la5Var, z52 z52Var, kb5 kb5Var, pe0 pe0Var) {
        o95 o95Var = new o95();
        la5Var.getClass();
        return la5Var.g(new ha5(la5Var, z52Var, o95Var, kb5Var, false), pe0Var);
    }

    public static Object n(la5 la5Var, d20 d20Var, kb5 kb5Var, pe0 pe0Var) {
        la5Var.getClass();
        return la5Var.g(new hx2(la5Var, d20Var, kb5Var, false), pe0Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.vj3 r6, defpackage.pe0 r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof defpackage.ka5
            if (r0 == 0) goto L13
            r0 = r7
            ka5 r0 = (defpackage.ka5) r0
            int r1 = r0.u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.u = r1
            goto L18
        L13:
            ka5 r0 = new ka5
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.s
            int r1 = r0.u
            r2 = 0
            java.util.LinkedHashMap r3 = r5.n
            r4 = 1
            if (r1 == 0) goto L30
            if (r1 != r4) goto L2a
            vj3 r6 = r0.r
            defpackage.u42.R(r7)
            goto L51
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            return r2
        L30:
            defpackage.u42.R(r7)
            java.lang.String r7 = r6.a
            java.lang.Object r7 = r3.get(r7)
            if (r7 != 0) goto L58
            fj2 r7 = new fj2
            r1 = 15
            r7.<init>(r5, r6, r2, r1)
            r0.r = r6
            r0.u = r4
            th0 r5 = r5.e
            java.lang.Object r7 = defpackage.kp0.Z(r5, r7, r0)
            bi0 r5 = defpackage.bi0.o
            if (r7 != r5) goto L51
            return r5
        L51:
            b80 r7 = (defpackage.b80) r7
            java.lang.String r5 = r6.a
            r3.put(r5, r7)
        L58:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la5.a(vj3, pe0):java.lang.Object");
    }

    public final i95 b(vj3 vj3Var) {
        bb5 bb5Var = vj3Var.b;
        if (bb5Var instanceof za5) {
            return new g95(((za5) bb5Var).a);
        }
        if (bb5Var.equals(ab5.a)) {
            try {
                return new h95(a81.Q(this.a.v(vj3Var.a)));
            } catch (IOException unused) {
                return null;
            }
        }
        kp.r();
        return null;
    }

    public final void d(String str) {
        vj3 vj3Var;
        kn4 kn4Var = this.l;
        if (kn4Var.getValue() != null) {
            return;
        }
        fb5 k = k(this.a.A());
        cb5 cb5Var = k instanceof cb5 ? (cb5) k : null;
        if (cb5Var == null || (vj3Var = cb5Var.a) == null) {
            return;
        }
        String str2 = vj3Var.a;
        if (str2.equals(str)) {
            return;
        }
        try {
            Bitmap i = i(vj3Var);
            try {
                if (f(str2, vj3Var.b, i, false) instanceof ma5) {
                    vj3 a = vj3.a(vj3Var, 0);
                    try {
                        this.h.H(a);
                        kn4Var.k(null, a);
                    } catch (IOException unused) {
                    }
                }
            } finally {
                i.recycle();
            }
        } catch (IOException unused2) {
        }
    }

    public final void e(vj3 vj3Var, vj3 vj3Var2) {
        ArrayList u0 = aq.u0(new vj3[]{vj3Var, vj3Var2});
        ArrayList arrayList = new ArrayList();
        int size = u0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = u0.get(i2);
            i2++;
            if (((vj3) obj).b instanceof ab5) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList2.add(((vj3) obj2).a);
        }
        Set Q0 = v70.Q0(arrayList2);
        f44 f44Var = this.a;
        f44Var.getClass();
        Set set = Q0;
        ArrayList arrayList3 = new ArrayList(w70.s(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList3.add(f44Var.v((String) it.next()));
        }
        File[] listFiles = ((File) f44Var.p).listFiles(new ix4(v70.Q0(arrayList3), (byte) 1));
        if (listFiles != null) {
            for (File file : listFiles) {
                file.delete();
            }
        }
        ArrayList arrayList4 = new ArrayList(w70.s(u0, 10));
        int size3 = u0.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = u0.get(i4);
            i4++;
            arrayList4.add(((vj3) obj3).a);
        }
        Set Q02 = v70.Q0(arrayList4);
        n13 n13Var = this.b;
        n13Var.getClass();
        File[] listFiles2 = ((File) n13Var.o).listFiles();
        if (listFiles2 != null) {
            ArrayList arrayList5 = new ArrayList();
            for (File file2 : listFiles2) {
                if (!Q02.contains(file2.getName())) {
                    arrayList5.add(file2);
                }
            }
            int size4 = arrayList5.size();
            while (i < size4) {
                Object obj4 = arrayList5.get(i);
                i++;
                a81.O((File) obj4);
            }
        }
    }

    public final pa5 f(String str, bb5 bb5Var, Bitmap bitmap, boolean z) {
        z95 z95Var = z95.q;
        z95 z95Var2 = z95.o;
        kn4 kn4Var = this.l;
        f44 f44Var = this.c;
        f44 f44Var2 = this.h;
        vj3 A = f44Var2.A();
        vj3 vj3Var = new vj3(str, bb5Var, (bitmap.getWidth() << 32) | (bitmap.getHeight() & 4294967295L), 0);
        try {
            f44Var2.H(vj3Var);
            try {
                try {
                    f44Var.getClass();
                    int bitmap2 = ((WallpaperManager) f44Var.p).setBitmap(bitmap, null, true, 2);
                    int wallpaperId = ((WallpaperManager) f44Var.p).getWallpaperId(2);
                    Integer valueOf = Integer.valueOf(wallpaperId);
                    if (wallpaperId <= 0) {
                        valueOf = null;
                    }
                    if (valueOf != null) {
                        bitmap2 = valueOf.intValue();
                    }
                    vj3 a = vj3.a(vj3Var, bitmap2);
                    try {
                        f44Var2.H(a);
                    } catch (IOException unused) {
                    }
                    kn4Var.getClass();
                    kn4Var.k(null, a);
                    z95Var = null;
                } catch (IOException unused2) {
                }
            } catch (IllegalArgumentException | SecurityException unused3) {
                z95Var = z95Var2;
            }
            f44 f44Var3 = this.a;
            if (z95Var == null) {
                if (z) {
                    e(f44Var3.A(), (vj3) kn4Var.getValue());
                }
                return na5.a;
            }
            try {
                if (A == null) {
                    ((AtomicFile) f44Var2.q).delete();
                } else {
                    f44Var2.H(A);
                }
            } catch (IOException unused4) {
            }
            if (z) {
                e(f44Var3.A(), A);
            }
            return new ma5(z95Var);
        } catch (IOException unused5) {
            return new ma5(z95Var);
        }
    }

    public final Object g(zf1 zf1Var, ne0 ne0Var) {
        return kp0.Z(this.e, new o9((Object) this, (Object) zf1Var, (ne0) null, (byte) 16), ne0Var);
    }

    public final pa5 h(String str, bb5 bb5Var, Bitmap bitmap, kb5 kb5Var) {
        z95 z95Var = z95.q;
        z95 z95Var2 = z95.o;
        f44 f44Var = this.a;
        vj3 A = f44Var.A();
        vj3 vj3Var = new vj3(str, bb5Var, (bitmap.getWidth() << 32) | (bitmap.getHeight() & 4294967295L), 0);
        try {
            f44Var.H(vj3Var);
            kn4 kn4Var = this.j;
            fb5 fb5Var = (fb5) kn4Var.getValue();
            kn4Var.k(null, new cb5(vj3Var));
            try {
                try {
                    try {
                        try {
                            f44 f44Var2 = this.c;
                            f44Var2.getClass();
                            kb5Var.getClass();
                            vj3 a = vj3.a(vj3Var, ((WallpaperManager) f44Var2.p).setBitmap(bitmap, null, true, kb5Var.o));
                            try {
                                f44Var.H(a);
                            } catch (IOException unused) {
                            }
                            kb5 kb5Var2 = kb5.q;
                            kn4 kn4Var2 = this.l;
                            if (kb5Var == kb5Var2) {
                                ((AtomicFile) this.h.q).delete();
                                kn4Var2.j(null);
                            }
                            kn4Var.k(null, new cb5(a));
                            e(a, (vj3) kn4Var2.getValue());
                            return new oa5(a);
                        } catch (IOException unused2) {
                            kn4Var.j(fb5Var);
                            return new ma5(z95Var2);
                        }
                    } catch (IOException unused3) {
                        kn4Var.j(fb5Var);
                        return new ma5(z95Var);
                    }
                } catch (IOException unused4) {
                    kn4Var.j(fb5Var);
                    return new ma5(z95Var2);
                }
            } catch (IOException unused5) {
                if (A == null) {
                    ((AtomicFile) f44Var.q).delete();
                } else {
                    f44Var.H(A);
                }
                kn4Var.j(fb5Var);
                return new ma5(z95Var);
            } catch (IllegalArgumentException unused6) {
                if (A == null) {
                    ((AtomicFile) f44Var.q).delete();
                } else {
                    f44Var.H(A);
                }
                kn4Var.j(fb5Var);
                return new ma5(z95Var2);
            } catch (SecurityException unused7) {
                if (A == null) {
                    ((AtomicFile) f44Var.q).delete();
                } else {
                    f44Var.H(A);
                }
                kn4Var.j(fb5Var);
                return new ma5(z95Var2);
            }
        } catch (IOException unused8) {
            return new ma5(z95Var);
        }
    }

    public final Bitmap i(vj3 vj3Var) {
        bb5 bb5Var = vj3Var.b;
        if (bb5Var instanceof za5) {
            return ((za5) bb5Var).a.b(vj3Var.c, this.f);
        }
        if (!bb5Var.equals(ab5.a)) {
            kp.r();
            return null;
        }
        ImageDecoder.Source createSource = ImageDecoder.createSource(this.a.v(vj3Var.a));
        createSource.getClass();
        return av6.l(createSource, vj3Var.c, false, null, 12);
    }

    public final Object j(ne0 ne0Var) {
        Object g = g(new cp4(this, (byte) 5), ne0Var);
        return g == bi0.o ? g : t45.a;
    }

    public final fb5 k(vj3 vj3Var) {
        mr4 mr4Var;
        f44 f44Var = this.c;
        if (vj3Var == null) {
            return new db5(mr4.o, f44Var.l(), null);
        }
        int wallpaperId = ((WallpaperManager) f44Var.p).getWallpaperId(1);
        int i = vj3Var.d;
        if (i <= 0 && wallpaperId > 0) {
            vj3 a = vj3.a(vj3Var, wallpaperId);
            try {
                this.a.H(a);
                return new cb5(a);
            } catch (IOException unused) {
                return new cb5(vj3Var);
            }
        }
        if (i <= 0 || wallpaperId < 0 || wallpaperId == i) {
            return new cb5(vj3Var);
        }
        f44Var.getClass();
        if (((WallpaperManager) f44Var.p).getWallpaperInfo() != null) {
            mr4Var = mr4.q;
            return new db5(mr4Var, f44Var.l(), vj3Var);
        }
        mr4Var = mr4.p;
        return new db5(mr4Var, f44Var.l(), vj3Var);
    }

    public final vj3 l(vj3 vj3Var) {
        if (vj3Var == null) {
            return null;
        }
        int wallpaperId = ((WallpaperManager) this.c.p).getWallpaperId(2);
        int i = vj3Var.d;
        f44 f44Var = this.h;
        if (i <= 0 && wallpaperId > 0) {
            vj3 a = vj3.a(vj3Var, wallpaperId);
            try {
                f44Var.H(a);
                return a;
            } catch (IOException unused) {
                return vj3Var;
            }
        }
        if (i <= 0 || wallpaperId <= 0 || wallpaperId == i) {
            return vj3Var;
        }
        ((AtomicFile) f44Var.q).delete();
        return null;
    }

    public final Object m(i95 i95Var, kb5 kb5Var, pe0 pe0Var) {
        if (kb5Var == kb5.r) {
            kb5Var = kb5.p;
        }
        if (i95Var instanceof g95) {
            return n(this, ((g95) i95Var).a(), kb5Var, pe0Var);
        }
        if (i95Var instanceof h95) {
            return c(this, new yc(i95Var, (byte) 12), kb5Var, pe0Var);
        }
        kp.r();
        return null;
    }
}
