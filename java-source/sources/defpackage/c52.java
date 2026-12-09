package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c52 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final b52 j;
    public boolean k;

    public c52(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        long j2 = (i2 & 32) != 0 ? b80.l : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        boolean z2 = (i2 & 128) != 0 ? false : z;
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = j2;
        this.g = i3;
        this.h = z2;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        b52 b52Var = new b52(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = b52Var;
        arrayList.add(b52Var);
    }

    public static void a(c52 c52Var, ArrayList arrayList, int i, ck4 ck4Var, ck4 ck4Var2, float f, int i2, int i3) {
        if (c52Var.k) {
            h72.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((b52) c52Var.i.get(r0.size() - 1)).j.add(new p65("", arrayList, i, ck4Var, 1.0f, ck4Var2, 1.0f, f, i2, i3, 4.0f, 0.0f, 1.0f, 0.0f));
    }

    public final d52 b() {
        if (this.k) {
            h72.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.size() <= 1) {
                b52 b52Var = this.j;
                d52 d52Var = new d52(this.a, this.b, this.c, this.d, this.e, new l65(b52Var.a, b52Var.b, b52Var.c, b52Var.d, b52Var.e, b52Var.f, b52Var.g, b52Var.h, b52Var.i, b52Var.j), this.f, this.g, this.h);
                this.k = true;
                return d52Var;
            }
            if (this.k) {
                h72.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            b52 b52Var2 = (b52) arrayList.remove(arrayList.size() - 1);
            ((b52) arrayList.get(arrayList.size() - 1)).j.add(new l65(b52Var2.a, b52Var2.b, b52Var2.c, b52Var2.d, b52Var2.e, b52Var2.f, b52Var2.g, b52Var2.h, b52Var2.i, b52Var2.j));
        }
    }
}
