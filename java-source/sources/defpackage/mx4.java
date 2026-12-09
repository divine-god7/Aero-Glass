package defpackage;

import java.io.File;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class mx4 {
    public final t55 a;
    public final bo0 b;
    public final gr4 c;
    public final gr4 d;
    public final gr4 e;
    public final gr4 f;

    public mx4(bo0 bo0Var, t55 t55Var, bo0 bo0Var2) {
        this.a = t55Var;
        this.b = bo0Var2;
        this.c = new gr4(bo0Var);
        final byte b = 0;
        this.d = new gr4(new zf1(this) { // from class: jx4
            public final /* synthetic */ mx4 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b2 = b;
                mx4 mx4Var = this.p;
                switch (b2) {
                    case u42.s /* 0 */:
                        return new File(mx4Var.d(), ".staging");
                    case 1:
                        return new File(mx4Var.d(), "previews");
                    default:
                        return new File(mx4Var.d(), "catalog.json");
                }
            }
        });
        final byte b2 = 1;
        this.e = new gr4(new zf1(this) { // from class: jx4
            public final /* synthetic */ mx4 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b2;
                mx4 mx4Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return new File(mx4Var.d(), ".staging");
                    case 1:
                        return new File(mx4Var.d(), "previews");
                    default:
                        return new File(mx4Var.d(), "catalog.json");
                }
            }
        });
        final byte b3 = 2;
        this.f = new gr4(new zf1(this) { // from class: jx4
            public final /* synthetic */ mx4 p;

            {
                this.p = this;
            }

            @Override // defpackage.zf1
            public final Object a() {
                byte b22 = b3;
                mx4 mx4Var = this.p;
                switch (b22) {
                    case u42.s /* 0 */:
                        return new File(mx4Var.d(), ".staging");
                    case 1:
                        return new File(mx4Var.d(), "previews");
                    default:
                        return new File(mx4Var.d(), "catalog.json");
                }
            }
        });
    }

    public static rw4 a(mx4 mx4Var, l40 l40Var) {
        rw4 rw4Var = rw4.q;
        long longValue = ((Number) mx4Var.b.a()).longValue();
        mx4Var.getClass();
        ArrayList arrayList = l40Var.g;
        String str = l40Var.a;
        long a = l40Var.a() + 20971520;
        rw4 rw4Var2 = rw4.r;
        if (longValue < a) {
            return rw4Var2;
        }
        File file = new File((File) mx4Var.d.getValue(), str);
        a81.O(file);
        try {
            try {
                try {
                    int size = arrayList.size();
                    int i = 0;
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        sw4 sw4Var = (sw4) obj;
                        try {
                            byte[] b = mx4Var.b(l40Var, sw4Var);
                            File file2 = new File(file, sw4Var.a);
                            File parentFile = file2.getParentFile();
                            if (parentFile != null) {
                                parentFile.mkdirs();
                            }
                            a81.T(file2, b);
                        } catch (kx4 e) {
                            throw e;
                        } catch (w05 e2) {
                            throw e2;
                        } catch (IOException unused) {
                            rw4 rw4Var3 = rw4.p;
                            a81.O(file);
                            return rw4Var3;
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(w70.s(arrayList, 10));
                    int size2 = arrayList.size();
                    while (i < size2) {
                        Object obj2 = arrayList.get(i);
                        i++;
                        arrayList2.add(((sw4) obj2).a);
                    }
                    if (pw4.f(a81.R(new File(file, "theme.json")), v70.Q0(arrayList2)) == null) {
                        a81.O(file);
                        return rw4Var;
                    }
                    a81.U(new File(file, ".version"), String.valueOf(l40Var.b));
                    File c = mx4Var.c(str);
                    File parentFile2 = c.getParentFile();
                    if (parentFile2 != null) {
                        parentFile2.mkdirs();
                    }
                    a81.O(c);
                    if (file.renameTo(c)) {
                        a81.O(file);
                        return null;
                    }
                    throw new IOException("couldn't move " + str + " into place");
                } catch (Throwable th) {
                    a81.O(file);
                    throw th;
                }
            } catch (kx4 | w05 unused2) {
                a81.O(file);
                return rw4Var;
            }
        } catch (IOException unused3) {
            a81.O(file);
            rw4Var = rw4Var2;
            return rw4Var;
        }
    }

    public static void h(File file, byte[] bArr) {
        File file2 = new File(file.getParentFile(), file.getName() + ".part");
        a81.T(file2, bArr);
        if (file2.renameTo(file)) {
            return;
        }
        file2.delete();
        throw new IOException(nt4.c("couldn't keep ", file.getName()));
    }

    public final byte[] b(l40 l40Var, sw4 sw4Var) {
        String o = ru3.o("https://liquidos27.web.app/themes/", l40Var.c, sw4Var.a);
        long j = sw4Var.c;
        byte[] a = t55.a(o, j);
        if (a.length == j) {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(a);
            digest.getClass();
            if (aq.y0(digest, "", new gv4((byte) 4), 30).equals(sw4Var.b)) {
                return a;
            }
        }
        throw new kx4();
    }

    public final File c(String str) {
        str.getClass();
        return new File(d(), "installed/".concat(str));
    }

    public final File d() {
        return (File) this.c.getValue();
    }

    public final Map e() {
        File[] listFiles = new File(d(), "installed").listFiles();
        if (listFiles == null) {
            listFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : listFiles) {
            String name = file.getName();
            name.getClass();
            Integer f = f(name);
            dm3 dm3Var = f != null ? new dm3(file.getName(), Integer.valueOf(f.intValue())) : null;
            if (dm3Var != null) {
                arrayList.add(dm3Var);
            }
        }
        return v23.b0(arrayList);
    }

    public final Integer f(String str) {
        Object k24Var;
        str.getClass();
        try {
            k24Var = Integer.valueOf(Integer.parseInt(ko4.S(a81.R(new File(c(str), ".version"))).toString()));
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (k24Var instanceof k24) {
            k24Var = null;
        }
        return (Integer) k24Var;
    }

    public final vw4 g(String str) {
        Set set;
        Object k24Var;
        File c = c(str);
        g81 g81Var = new g81(new ox0(c, x71.o), true, lx4.v);
        fa4 fa4Var = new fa4((Object) c, (byte) 11);
        Iterator it = g81Var.iterator();
        if (it.hasNext()) {
            Object k = fa4Var.k(it.next());
            if (it.hasNext()) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add(k);
                while (it.hasNext()) {
                    linkedHashSet.add(fa4Var.k(it.next()));
                }
                set = linkedHashSet;
            } else {
                set = ux5.I(k);
            }
        } else {
            set = x31.o;
        }
        try {
            k24Var = pw4.f(a81.R(new File(c, "theme.json")), set);
        } catch (Throwable th) {
            k24Var = new k24(th);
        }
        if (k24Var instanceof k24) {
            k24Var = null;
        }
        return (vw4) k24Var;
    }
}
