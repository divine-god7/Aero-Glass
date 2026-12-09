package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class pg implements Appendable {
    public final StringBuilder o = new StringBuilder(16);
    public final ArrayList p;

    public pg(rg rgVar) {
        new ArrayList();
        this.p = new ArrayList();
        new ArrayList();
        a(rgVar);
    }

    public final void a(rg rgVar) {
        StringBuilder sb = this.o;
        int length = sb.length();
        sb.append(rgVar.p);
        List list = rgVar.o;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                qg qgVar = (qg) list.get(i);
                this.p.add(new og(qgVar.b + length, qgVar.c + length, qgVar.a, qgVar.d));
            }
        }
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) {
        boolean z = charSequence instanceof rg;
        StringBuilder sb = this.o;
        if (!z) {
            sb.append(charSequence, i, i2);
            return this;
        }
        rg rgVar = (rg) charSequence;
        int length = sb.length();
        sb.append((CharSequence) rgVar.p, i, i2);
        List b = sg.b(rgVar, i, i2, null);
        if (b != null) {
            int size = b.size();
            for (int i3 = 0; i3 < size; i3++) {
                qg qgVar = (qg) b.get(i3);
                this.p.add(new og(qgVar.b + length, qgVar.c + length, qgVar.a, qgVar.d));
            }
        }
        return this;
    }

    public final void b(bg1 bg1Var) {
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            qg qgVar = (qg) bg1Var.k(((og) arrayList.get(i)).a(Integer.MIN_VALUE));
            arrayList.set(i, new og(qgVar.b, qgVar.c, qgVar.a, qgVar.d));
        }
    }

    public final rg c() {
        StringBuilder sb = this.o;
        String sb2 = sb.toString();
        ArrayList arrayList = this.p;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add(((og) arrayList.get(i)).a(sb.length()));
        }
        return new rg(sb2, arrayList2);
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        if (charSequence instanceof rg) {
            a((rg) charSequence);
            return this;
        }
        this.o.append(charSequence);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) {
        this.o.append(c);
        return this;
    }
}
