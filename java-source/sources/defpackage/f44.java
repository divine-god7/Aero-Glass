package defpackage;

import android.app.WallpaperManager;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Spannable;
import android.text.SpannableString;
import android.util.AtomicFile;
import android.util.Log;
import android.view.View;
import android.view.autofill.AutofillManager;
import com.google.firebase.components.ComponentRegistrar;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.InvocationTargetException;
import java.security.DigestOutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class f44 implements c70, g31, ep4, jp4, m64, id3, rr5 {
    public final /* synthetic */ byte o;
    public Object p;
    public Object q;

    public f44(byte b) {
        this.o = b;
        switch (b) {
            case 10:
                this.p = new z83(new gl2[16]);
                break;
            case 18:
                this.p = new o63((byte) 22);
                this.q = new b13(16);
                break;
            case 20:
                this.p = new z83(new Reference[16]);
                this.q = new ReferenceQueue();
                break;
            default:
                this.p = new q83();
                this.q = new q83();
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [f53] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z83] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static void p(gl2 gl2Var) {
        if (gl2Var.d0 > 0) {
            if (gl2Var.U.d == cl2.s && !gl2Var.p() && !gl2Var.q() && !gl2Var.e0 && gl2Var.J()) {
                f53 f53Var = gl2Var.T.f;
                if ((f53Var.r & 256) != 0) {
                    while (f53Var != null) {
                        if ((f53Var.q & 256) != 0) {
                            gr0 gr0Var = f53Var;
                            ?? r5 = 0;
                            while (gr0Var != 0) {
                                if (gr0Var instanceof ss1) {
                                    ss1 ss1Var = (ss1) gr0Var;
                                    ss1Var.x(x92.U(ss1Var, 256));
                                } else if ((gr0Var.q & 256) != 0 && (gr0Var instanceof gr0)) {
                                    f53 f53Var2 = gr0Var.D;
                                    int i = 0;
                                    gr0Var = gr0Var;
                                    r5 = r5;
                                    while (f53Var2 != null) {
                                        if ((f53Var2.q & 256) != 0) {
                                            i++;
                                            r5 = r5;
                                            if (i == 1) {
                                                gr0Var = f53Var2;
                                            } else {
                                                if (r5 == 0) {
                                                    r5 = new z83(new f53[16]);
                                                }
                                                if (gr0Var != 0) {
                                                    r5.b(gr0Var);
                                                    gr0Var = 0;
                                                }
                                                r5.b(f53Var2);
                                            }
                                        }
                                        f53Var2 = f53Var2.t;
                                        gr0Var = gr0Var;
                                        r5 = r5;
                                    }
                                    if (i == 1) {
                                    }
                                }
                                gr0Var = x92.O(r5);
                            }
                        }
                        if ((f53Var.r & 256) == 0) {
                            break;
                        } else {
                            f53Var = f53Var.t;
                        }
                    }
                }
            }
            gl2Var.c0 = false;
            z83 z = gl2Var.z();
            Object[] objArr = z.o;
            int i2 = z.q;
            for (int i3 = 0; i3 < i2; i3++) {
                p((gl2) objArr[i3]);
            }
        }
    }

    public vj3 A() {
        Properties properties;
        String property;
        vj3 vj3Var;
        Integer r;
        String property2;
        Integer r2;
        Integer r3;
        Integer r4;
        Object obj;
        try {
            FileInputStream openRead = ((AtomicFile) this.q).openRead();
            try {
                properties = new Properties();
                properties.load(openRead);
                kp0.w(openRead, null);
                property = properties.getProperty("version");
            } finally {
            }
        } catch (IOException unused) {
        }
        if (property != null && (r = so4.r(property)) != null && r.intValue() == 1 && (property2 = properties.getProperty("contentId")) != null) {
            String property3 = properties.getProperty("source");
            boolean j = x92.j(property3, "imported");
            bb5 bb5Var = ab5.a;
            if (!j) {
                if (x92.j(property3, "bundled")) {
                    Iterator it = d20.M.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        }
                        obj = it.next();
                        if (x92.j(((d20) obj).name(), properties.getProperty("bundled"))) {
                            break;
                        }
                    }
                    d20 d20Var = (d20) obj;
                    if (d20Var != null) {
                        bb5Var = new za5(d20Var);
                    }
                }
            }
            String property4 = properties.getProperty("width");
            if (property4 != null && (r2 = so4.r(property4)) != null) {
                if (r2.intValue() <= 0) {
                    r2 = null;
                }
                if (r2 != null) {
                    int intValue = r2.intValue();
                    String property5 = properties.getProperty("height");
                    if (property5 != null && (r3 = so4.r(property5)) != null) {
                        if (r3.intValue() <= 0) {
                            r3 = null;
                        }
                        if (r3 != null) {
                            int intValue2 = r3.intValue();
                            String property6 = properties.getProperty("systemId");
                            if (property6 != null && (r4 = so4.r(property6)) != null) {
                                vj3Var = new vj3(property2, bb5Var, (intValue << 32) | (intValue2 & 4294967295L), r4.intValue());
                                if (vj3Var != null || ((vj3Var.b instanceof ab5) && !v(vj3Var.a).isFile())) {
                                    return null;
                                }
                                return vj3Var;
                            }
                        }
                    }
                }
            }
        }
        vj3Var = null;
        if (vj3Var != null) {
        }
        return null;
    }

    public void B(String str, g64 g64Var) {
        h64 h64Var = (h64) this.p;
        synchronized (h64Var.c) {
            if (h64Var.d.containsKey(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            h64Var.d.put(str, g64Var);
        }
    }

    public void C(Bundle bundle) {
        String[] stringArray;
        int[] intArray;
        int[] intArray2;
        if (bundle == null || (stringArray = bundle.getStringArray("widgetAdder.widget")) == null || (intArray = bundle.getIntArray("widgetAdder.size")) == null || (intArray2 = bundle.getIntArray("widgetAdder.place")) == null) {
            return;
        }
        String str = stringArray[0];
        String str2 = stringArray[1];
        String str3 = stringArray[2];
        str.getClass();
        str2.getClass();
        fd5 fd5Var = new fd5(bundle.getLong("widgetAdder.profile"), str, str2);
        str3.getClass();
        ld5 ld5Var = new ld5(intArray[0], intArray[1], intArray[2], intArray[3], intArray[4], intArray[5], intArray[6], intArray[7], intArray[8] == 1, intArray[9] == 1);
        String string = bundle.getString("widgetAdder.setup");
        if (string == null) {
            string = "NONE";
        }
        this.q = new cc5(new ic5(fd5Var, str3, ld5Var, id5.valueOf(string)), bundle.getInt("widgetAdder.id"), new jk4(intArray2[0], intArray2[1]), intArray2[2], bundle.containsKey("widgetAdder.replacing") ? Long.valueOf(bundle.getLong("widgetAdder.replacing")) : null);
    }

    public void D() {
        if (!((h64) this.p).h) {
            kp.w("Can not perform this action after onSaveInstanceState");
            return;
        }
        ty3 ty3Var = (ty3) this.q;
        if (ty3Var == null) {
            ty3Var = new ty3(this);
        }
        this.q = ty3Var;
        try {
            tp2.class.getDeclaredConstructor(null);
            ty3 ty3Var2 = (ty3) this.q;
            if (ty3Var2 != null) {
                ty3Var2.b(tp2.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + tp2.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public void E(Bundle bundle) {
        cc5 cc5Var = (cc5) this.q;
        if (cc5Var == null) {
            return;
        }
        bundle.putInt("widgetAdder.id", cc5Var.a());
        bundle.putStringArray("widgetAdder.widget", new String[]{cc5Var.e().b().b(), cc5Var.e().b().a(), cc5Var.e().a()});
        bundle.putLong("widgetAdder.profile", cc5Var.e().b().c());
        ld5 d = cc5Var.e().d();
        d.getClass();
        bundle.putIntArray("widgetAdder.size", new int[]{d.f(), d.c(), d.e(), d.d(), d.b(), d.a(), d.i(), d.j(), d.g(), d.h()});
        bundle.putString("widgetAdder.setup", cc5Var.e().c().name());
        bundle.putIntArray("widgetAdder.place", new int[]{cc5Var.d().a, cc5Var.d().b, cc5Var.b()});
        Long c = cc5Var.c();
        if (c != null) {
            bundle.putLong("widgetAdder.replacing", c.longValue());
        }
    }

    public void F(k63 k63Var) {
        q83 q83Var = (q83) this.p;
        Object g = ((q83) this.q).g(k63Var);
        if (g != null) {
            byte b = 20;
            if (!(g instanceof h83)) {
                g73.c(q83Var, (i63) g, new iz1(k63Var, b));
                return;
            }
            h83 h83Var = (h83) g;
            Object[] objArr = h83Var.a;
            int i = h83Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                obj.getClass();
                g73.c(q83Var, (i63) obj, new iz1(k63Var, b));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
    
        if (r1 == r9) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00e2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object G(defpackage.uk r23, defpackage.bg1 r24, defpackage.pe0 r25) {
        /*
            Method dump skipped, instructions count: 227
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f44.G(uk, bg1, pe0):java.lang.Object");
    }

    public void H(vj3 vj3Var) {
        AtomicFile atomicFile = (AtomicFile) this.q;
        vj3Var.getClass();
        long j = vj3Var.c;
        ((File) this.p).mkdirs();
        Properties properties = new Properties();
        properties.setProperty("version", "1");
        properties.setProperty("contentId", vj3Var.a);
        bb5 bb5Var = vj3Var.b;
        if (bb5Var instanceof za5) {
            properties.setProperty("source", "bundled");
            properties.setProperty("bundled", ((za5) bb5Var).a.name());
        } else {
            if (!bb5Var.equals(ab5.a)) {
                kp.r();
                return;
            }
            properties.setProperty("source", "imported");
        }
        properties.setProperty("width", String.valueOf((int) (j >> 32)));
        properties.setProperty("height", String.valueOf((int) (j & 4294967295L)));
        properties.setProperty("systemId", String.valueOf(vj3Var.d));
        FileOutputStream startWrite = atomicFile.startWrite();
        try {
            properties.store(startWrite, (String) null);
            atomicFile.finishWrite(startWrite);
        } catch (IOException e) {
            atomicFile.failWrite(startWrite);
            throw e;
        }
    }

    public String I(Bitmap bitmap) {
        File file = (File) this.p;
        file.mkdirs();
        File createTempFile = File.createTempFile("import", ".tmp", file);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            createTempFile.getClass();
            DigestOutputStream digestOutputStream = new DigestOutputStream(new BufferedOutputStream(new FileOutputStream(createTempFile), 8192), messageDigest);
            try {
                if (!bitmap.compress(Bitmap.CompressFormat.JPEG, 95, digestOutputStream)) {
                    throw new IOException("the picture could not be encoded");
                }
                digestOutputStream.close();
                byte[] digest = messageDigest.digest();
                digest.getClass();
                String concat = "imported-".concat(ko4.Q(16, aq.y0(digest, "", new gv4((byte) 24), 30)));
                File v = v(concat);
                if (createTempFile.renameTo(v)) {
                    return concat;
                }
                throw new IOException("could not store the picture at " + v);
            } finally {
            }
        } finally {
            createTempFile.delete();
        }
    }

    @Override // defpackage.g31
    public Object a() {
        return (b55) this.p;
    }

    @Override // defpackage.ep4
    public fp4 apply() {
        ul2 ul2Var = (ul2) this.p;
        ml2 s = s();
        if (s != null) {
            ul2Var.b(s, false);
        }
        return ul2Var.e(this.q);
    }

    @Override // defpackage.m64
    public Object b(Object obj) {
        return ((bg1) this.q).k(obj);
    }

    @Override // defpackage.g31
    public boolean c(CharSequence charSequence, int i, int i2, v35 v35Var) {
        if ((v35Var.c & 4) > 0) {
            return true;
        }
        if (((b55) this.p) == null) {
            this.p = new b55(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((c53) this.q).getClass();
        ((b55) this.p).setSpan(new w35(v35Var), i, i2, 33);
        return true;
    }

    @Override // defpackage.ep4
    public void cancel() {
        switch (this.o) {
            case 6:
                ml2 s = s();
                if ((s != null ? s.f : null) != null) {
                    ((ul2) this.p).g(this.q);
                    break;
                }
                break;
            default:
                cc5 cc5Var = (cc5) this.q;
                if (cc5Var != null) {
                    ((gc5) this.p).l(cc5Var.a());
                }
                this.q = null;
                break;
        }
    }

    @Override // defpackage.m64
    public Object d(s54 s54Var, Object obj) {
        return ((pg1) this.p).f(s54Var, obj);
    }

    @Override // defpackage.ep4
    public boolean e() {
        fo3 fo3Var;
        ml2 s = s();
        if (s == null || (fo3Var = s.f) == null) {
            return true;
        }
        return fo3Var.c();
    }

    @Override // defpackage.ep4
    public boolean f(tu3 tu3Var) {
        ml2 s = s();
        fo3 fo3Var = s != null ? s.f : null;
        if (fo3Var == null || fo3Var.c()) {
            return true;
        }
        xi4 x = x92.x();
        bg1 e = x != null ? x.e() : null;
        xi4 I = x92.I(x);
        try {
            return fo3Var.e(tu3Var);
        } catch (Throwable th) {
            try {
                s.getClass();
                throw th;
            } finally {
                x92.Z(x, I, e);
            }
        }
    }

    @Override // defpackage.jp4
    public void g(ip4 ip4Var) {
        d83 d83Var = (d83) this.q;
        d83Var.a();
        i83 i83Var = ip4Var.o;
        Object[] objArr = i83Var.b;
        long[] jArr = i83Var.c;
        int i = i83Var.e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object b = ((mn2) this.p).b(obj);
            int d = d83Var.d(b);
            int i3 = d >= 0 ? d83Var.c[d] : 0;
            if (i3 == 7) {
                ip4Var.remove(obj);
            } else {
                d83Var.h(i3 + 1, b);
            }
            i = i2;
        }
    }

    public ud5 h(ic5 ic5Var, jk4 jk4Var, int i, Long l) {
        gc5 gc5Var = (gc5) this.p;
        jk4Var.getClass();
        cc5 cc5Var = (cc5) this.q;
        if (cc5Var != null) {
            gc5Var.l(cc5Var.a());
        }
        int k = gc5Var.k();
        this.q = new cc5(ic5Var, k, jk4Var, i, l);
        return gc5Var.h(k, ic5Var.b()) ? k() : new qd5(gc5Var.d(k, ic5Var.b()));
    }

    @Override // defpackage.jp4
    public boolean i(Object obj, Object obj2) {
        mn2 mn2Var = (mn2) this.p;
        return x92.j(mn2Var.b(obj), mn2Var.b(obj2));
    }

    @Override // defpackage.id3
    public void j(t67 t67Var) {
        y67 y67Var = (y67) this.p;
        ms4 ms4Var = (ms4) this.q;
        synchronized (y67Var.f) {
            y67Var.e.remove(ms4Var);
        }
    }

    public ud5 k() {
        cc5 cc5Var = (cc5) this.q;
        return cc5Var == null ? rd5.a : cc5Var.e().c() == id5.q ? new td5(cc5Var.a()) : z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (defpackage.x92.H(r1) > 0.5f) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0023, code lost:
    
        if ((r6 & 1) != 0) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0026, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0037, code lost:
    
        return new defpackage.hr4(r0, r1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public defpackage.hr4 l() {
        /*
            r6 = this;
            java.lang.Object r6 = r6.p
            android.app.WallpaperManager r6 = (android.app.WallpaperManager) r6
            r0 = 1
            android.app.WallpaperColors r6 = r6.getWallpaperColors(r0)
            if (r6 == 0) goto L38
            android.graphics.Color r1 = r6.getPrimaryColor()
            int r1 = r1.toArgb()
            long r1 = defpackage.x92.b(r1)
            int r3 = android.os.Build.VERSION.SDK_INT
            r4 = 31
            r5 = 0
            if (r3 < r4) goto L28
            int r6 = defpackage.t04.a(r6)
            r6 = r6 & r0
            if (r6 == 0) goto L26
            goto L32
        L26:
            r0 = r5
            goto L32
        L28:
            float r6 = defpackage.x92.H(r1)
            r3 = 1056964608(0x3f000000, float:0.5)
            int r6 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
            if (r6 <= 0) goto L26
        L32:
            hr4 r6 = new hr4
            r6.<init>(r0, r1)
            return r6
        L38:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f44.l():hr4");
    }

    public Bundle m(String str) {
        Bundle bundle;
        h64 h64Var = (h64) this.p;
        if (!h64Var.g) {
            kp.w("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle2 = h64Var.f;
        if (bundle2 == null) {
            return null;
        }
        if (bundle2.containsKey(str)) {
            bundle = bundle2.getBundle(str);
            if (bundle == null) {
                p36.a(str);
                throw null;
            }
        } else {
            bundle = null;
        }
        bundle2.remove(str);
        if (bundle2.isEmpty()) {
            h64Var.f = null;
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.util.List] */
    public ArrayList n() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        n13 n13Var = (n13) this.q;
        Context context = (Context) this.p;
        Class cls = (Class) n13Var.o;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        for (final String str2 : arrayList) {
            arrayList2.add(new zw3() { // from class: oa0
                @Override // defpackage.zw3
                public final Object get() {
                    String str3 = str2;
                    try {
                        Class<?> cls2 = Class.forName(str3);
                        if (ComponentRegistrar.class.isAssignableFrom(cls2)) {
                            return (ComponentRegistrar) cls2.getDeclaredConstructor(null).newInstance(null);
                        }
                        throw new ga2("Class " + str3 + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                    } catch (ClassNotFoundException unused2) {
                        Log.w("ComponentDiscovery", "Class " + str3 + " was not found.");
                        return null;
                    } catch (IllegalAccessException e) {
                        throw new ga2(ru3.o("Could not instantiate ", str3, "."), e);
                    } catch (InstantiationException e2) {
                        throw new ga2(ru3.o("Could not instantiate ", str3, "."), e2);
                    } catch (NoSuchMethodException e3) {
                        throw new ga2(nt4.c("Could not instantiate ", str3), e3);
                    } catch (InvocationTargetException e4) {
                        throw new ga2(nt4.c("Could not instantiate ", str3), e4);
                    }
                }
            });
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
    
        if (r4 < r1) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void o() {
        /*
            r6 = this;
            java.lang.Object r0 = r6.p
            z83 r0 = (defpackage.z83) r0
            java.lang.Object[] r1 = r0.o
            int r2 = r0.q
            r3 = 0
            qd3 r4 = defpackage.qd3.p
            java.util.Arrays.sort(r1, r3, r2, r4)
            int r1 = r0.q
            java.lang.Object r2 = r6.q
            gl2[] r2 = (defpackage.gl2[]) r2
            if (r2 == 0) goto L19
            int r4 = r2.length
            if (r4 >= r1) goto L21
        L19:
            r2 = 16
            int r2 = java.lang.Math.max(r2, r1)
            gl2[] r2 = new defpackage.gl2[r2]
        L21:
            r4 = 0
            r6.q = r4
        L24:
            if (r3 >= r1) goto L2f
            java.lang.Object[] r5 = r0.o
            r5 = r5[r3]
            r2[r3] = r5
            int r3 = r3 + 1
            goto L24
        L2f:
            r0.g()
            int r1 = r1 + (-1)
        L34:
            r0 = -1
            if (r0 >= r1) goto L48
            r0 = r2[r1]
            r0.getClass()
            boolean r3 = r0.c0
            if (r3 == 0) goto L43
            p(r0)
        L43:
            r2[r1] = r4
            int r1 = r1 + (-1)
            goto L34
        L48:
            r6.q = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f44.o():void");
    }

    public boolean q() {
        WallpaperManager wallpaperManager = (WallpaperManager) this.p;
        return wallpaperManager.isWallpaperSupported() && wallpaperManager.isSetWallpaperAllowed();
    }

    public ClipboardManager r() {
        ClipboardManager clipboardManager = (ClipboardManager) this.q;
        if (clipboardManager != null) {
            return clipboardManager;
        }
        Object systemService = ((Context) this.p).getSystemService("clipboard");
        systemService.getClass();
        ClipboardManager clipboardManager2 = (ClipboardManager) systemService;
        this.q = clipboardManager2;
        return clipboardManager2;
    }

    public ml2 s() {
        ul2 ul2Var = (ul2) this.p;
        gl2 gl2Var = (gl2) ul2Var.x.g(this.q);
        if (gl2Var != null) {
            return (ml2) ul2Var.t.g(gl2Var);
        }
        return null;
    }

    public AutofillManager t() {
        AutofillManager autofillManager = (AutofillManager) this.q;
        if (autofillManager != null) {
            return autofillManager;
        }
        AutofillManager autofillManager2 = (AutofillManager) ((Context) this.p).getSystemService(AutofillManager.class);
        if (autofillManager2 != null) {
            this.q = autofillManager2;
            return autofillManager2;
        }
        kp.w("Could not locate AutofillManager from context");
        return null;
    }

    public g64 u(String str) {
        g64 g64Var;
        h64 h64Var = (h64) this.p;
        synchronized (h64Var.c) {
            Iterator it = h64Var.d.entrySet().iterator();
            do {
                g64Var = null;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str2 = (String) entry.getKey();
                g64 g64Var2 = (g64) entry.getValue();
                if (x92.j(str2, str)) {
                    g64Var = g64Var2;
                }
            } while (g64Var == null);
        }
        return g64Var;
    }

    public File v(String str) {
        str.getClass();
        return new File((File) this.p, str.concat(".jpg"));
    }

    public void w(View view, int i, boolean z) {
        eo6.b(view, t(), i, z);
    }

    public void x(Bundle bundle) {
        h64 h64Var = (h64) this.p;
        i64 i64Var = h64Var.a;
        if (!h64Var.e) {
            h64Var.a();
        }
        if (i64Var.h().i.compareTo(rq2.r) >= 0) {
            kp.v(i64Var.h().i, "performRestore cannot be called when owner is ");
            return;
        }
        if (h64Var.g) {
            kp.w("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            Bundle bundle3 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle3 == null) {
                p36.a("androidx.lifecycle.BundlableSavedStateRegistry.key");
                throw null;
            }
            bundle2 = bundle3;
        }
        h64Var.f = bundle2;
        h64Var.g = true;
    }

    public void y(Bundle bundle) {
        h64 h64Var = (h64) this.p;
        Bundle m = x92.m((dm3[]) Arrays.copyOf(new dm3[0], 0));
        Bundle bundle2 = h64Var.f;
        if (bundle2 != null) {
            m.putAll(bundle2);
        }
        synchronized (h64Var.c) {
            for (Map.Entry entry : h64Var.d.entrySet()) {
                String str = (String) entry.getKey();
                Bundle a = ((g64) entry.getValue()).a();
                str.getClass();
                a.getClass();
                m.putBundle(str, a);
            }
        }
        if (m.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", m);
    }

    public ud5 z() {
        cc5 cc5Var = (cc5) this.q;
        if (cc5Var == null) {
            return rd5.a;
        }
        this.q = null;
        return new sd5(cc5Var.e(), cc5Var.a(), cc5Var.d(), cc5Var.b(), cc5Var.c());
    }

    @Override // defpackage.rr5
    public Object zza() {
        return new u27(((o8) ((m04) this.p).p).a, (m57) ((rr5) this.q).zza());
    }

    public /* synthetic */ f44(Object obj, Object obj2, byte b) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
    }

    public f44(File file, String str) {
        this.o = (byte) 19;
        this.p = file;
        this.q = new AtomicFile(new File(file, str));
    }

    public f44(h64 h64Var) {
        this.o = (byte) 14;
        this.p = h64Var;
        this.q = new f44((Object) h64Var, (byte) 13);
    }

    public f44(wy1 wy1Var) {
        this.o = (byte) 0;
        this.p = wy1Var;
        c44 c44Var = wy1Var.a;
        this.q = new nb1(o35.E(c44Var, new String[]{"home_pages"}, new j1((byte) 25)), o35.E(c44Var, new String[]{"home_items"}, new j1((byte) 24)), new dp(3, null, (byte) 1), (byte) 0);
    }

    public f44(kn knVar) {
        this.o = (byte) 12;
        this.p = knVar;
        this.q = new ie2(o35.E(knVar.a, new String[]{"app_overrides"}, new j1((byte) 4)), (byte) 1);
    }

    public f44(Context context) {
        this.o = (byte) 2;
        this.p = WallpaperManager.getInstance(context);
        this.q = new l30(new h9(this, null, (byte) 1), p31.o, -2, b10.o);
    }

    public f44(x33 x33Var, ay3 ay3Var) {
        this.o = (byte) 5;
        x33Var.getClass();
        this.p = x33Var;
        this.q = ay3Var;
    }

    public f44(mn2 mn2Var) {
        this.o = (byte) 7;
        this.p = mn2Var;
        d83 d83Var = gc3.a;
        this.q = new d83();
    }

    public f44(i10 i10Var, c10 c10Var) {
        this.o = (byte) 16;
        e10 e10Var = e10.v;
        f10 f10Var = f10.v;
        this.p = i10Var;
        this.q = c10Var;
    }

    public /* synthetic */ f44(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }
}
