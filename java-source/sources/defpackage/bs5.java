package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public abstract class bs5 implements Cloneable {
    public final ds5 o;
    public ds5 p;

    public bs5(ds5 ds5Var) {
        this.o = ds5Var;
        if (ds5Var.g()) {
            kp.q("Default instance must be immutable.");
            throw null;
        }
        this.p = ds5Var.i();
    }

    public static void a(int i, List list) {
        int size = list.size() - i;
        StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 26);
        sb.append("Element at index ");
        sb.append(size);
        sb.append(" is null.");
        String sb2 = sb.toString();
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i) {
                throw new NullPointerException(sb2);
            }
            list.remove(size2);
        }
    }

    public static void b(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof ts5) {
            List zza = ((ts5) iterable).zza();
            ts5 ts5Var = (ts5) list;
            int size = list.size();
            for (Object obj : zza) {
                if (obj == null) {
                    int size2 = ts5Var.size() - size;
                    StringBuilder sb = new StringBuilder(String.valueOf(size2).length() + 26);
                    sb.append("Element at index ");
                    sb.append(size2);
                    sb.append(" is null.");
                    String sb2 = sb.toString();
                    int size3 = ts5Var.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            kp.t(sb2);
                            return;
                        }
                        ts5Var.remove(size3);
                    }
                } else if (obj instanceof ir5) {
                    ts5Var.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    ir5.l(bArr, 0, bArr.length);
                    ts5Var.zzb();
                } else {
                    ts5Var.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof ft5) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof ht5) {
                ht5 ht5Var = (ht5) list;
                int i = ht5Var.q + size4;
                int length = ht5Var.p.length;
                if (i > length) {
                    if (length != 0) {
                        while (length < i) {
                            length = ((length * 3) / 2) + 1;
                        }
                        ht5Var.p = Arrays.copyOf(ht5Var.p, length);
                    } else {
                        ht5Var.p = new Object[Math.max(i, 10)];
                    }
                }
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    a(size5, list);
                    throw null;
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i2 = 0; i2 < size6; i2++) {
            Object obj3 = list2.get(i2);
            if (obj3 == null) {
                a(size5, list);
                throw null;
            }
            list.add(obj3);
        }
    }

    public final void c() {
        if (this.p.g()) {
            return;
        }
        ds5 i = this.o.i();
        gt5.b.a(i.getClass()).c(i, this.p);
        this.p = i;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final bs5 clone() {
        bs5 bs5Var = (bs5) this.o.s(5);
        boolean g = this.p.g();
        ds5 ds5Var = this.p;
        if (g) {
            ds5Var.getClass();
            gt5.b.a(ds5Var.getClass()).h(ds5Var);
            ds5Var.h();
            ds5Var = this.p;
        }
        bs5Var.p = ds5Var;
        return bs5Var;
    }

    public final ds5 e() {
        boolean g = this.p.g();
        ds5 ds5Var = this.p;
        if (g) {
            ds5Var.getClass();
            gt5.b.a(ds5Var.getClass()).h(ds5Var);
            ds5Var.h();
            ds5Var = this.p;
        }
        ds5Var.getClass();
        if (ds5.q(ds5Var, true)) {
            return ds5Var;
        }
        throw new nt5();
    }

    public final void f(ds5 ds5Var) {
        ds5 ds5Var2 = this.o;
        if (ds5Var != null && !ds5Var2.getClass().isInstance(ds5Var)) {
            kp.q("mergeFrom(MessageLite) can only merge messages of the same type.");
        } else {
            if (ds5Var2.equals(ds5Var)) {
                return;
            }
            c();
            ds5 ds5Var3 = this.p;
            gt5.b.a(ds5Var3.getClass()).c(ds5Var3, ds5Var);
        }
    }

    public final void g(byte[] bArr, int i, wr5 wr5Var) {
        c();
        try {
            gt5.b.a(this.p.getClass()).a(this.p, bArr, 0, i, new xm0(wr5Var));
        } catch (IOException e) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e);
        } catch (IndexOutOfBoundsException unused) {
            g24.f("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (rs5 e2) {
            throw e2;
        }
    }
}
