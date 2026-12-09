package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class ww5 implements Iterable, iw5 {
    public final String o;

    public ww5(String str) {
        if (str != null) {
            this.o = str;
        } else {
            kp.q("StringValue cannot be null.");
            throw null;
        }
    }

    @Override // defpackage.iw5
    public final String a() {
        return this.o;
    }

    @Override // defpackage.iw5
    public final Boolean d() {
        return Boolean.valueOf(!this.o.isEmpty());
    }

    @Override // defpackage.iw5
    public final Iterator e() {
        return new pw5(this, (byte) 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ww5) {
            return this.o.equals(((ww5) obj).o);
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x02e2, code lost:
    
        if (r4[r1].isEmpty() == false) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.iw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.iw5 f(java.lang.String r29, defpackage.m40 r30, java.util.ArrayList r31) {
        /*
            Method dump skipped, instructions count: 1606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ww5.f(java.lang.String, m40, java.util.ArrayList):iw5");
    }

    public final int hashCode() {
        return this.o.hashCode();
    }

    @Override // defpackage.iw5
    public final Double i() {
        String str = this.o;
        if (str.isEmpty()) {
            return Double.valueOf(0.0d);
        }
        try {
            return Double.valueOf(str);
        } catch (NumberFormatException unused) {
            return Double.valueOf(Double.NaN);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new pw5(this, (byte) 1);
    }

    @Override // defpackage.iw5
    public final iw5 o() {
        return new ww5(this.o);
    }

    public final String toString() {
        String str = this.o;
        StringBuilder sb = new StringBuilder(str.length() + 2);
        sb.append('\"');
        sb.append(str);
        sb.append('\"');
        return sb.toString();
    }
}
