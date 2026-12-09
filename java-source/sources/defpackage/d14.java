package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class d14 implements Runnable {
    public final /* synthetic */ byte o;
    public Object p;
    public Object q;
    public Object r;

    public d14(hv6 hv6Var, AtomicReference atomicReference, k57 k57Var) {
        this.o = (byte) 9;
        this.p = atomicReference;
        this.q = k57Var;
        Objects.requireNonNull(hv6Var);
        this.r = hv6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0024, code lost:
    
        if (r2.isEmpty() == false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a() {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d14.a():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x04f2  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d14.run():void");
    }

    public String toString() {
        switch (this.o) {
            case ho4.e /* 15 */:
                ge5 ge5Var = (ge5) this.r;
                StringBuilder sb = new StringBuilder(ge5Var.toString().length() + 14);
                sb.append("propagating=[");
                sb.append(ge5Var);
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ d14(byte b, Object obj, Object obj2, Object obj3, boolean z) {
        this.o = b;
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
    }

    public /* synthetic */ d14(Object obj, Object obj2, Object obj3, byte b) {
        this.o = b;
        this.r = obj;
        this.p = obj2;
        this.q = obj3;
    }

    public /* synthetic */ d14(ul6 ul6Var, kd6 kd6Var, String str) {
        this.o = (byte) 6;
        this.p = ul6Var;
        this.r = kd6Var;
        this.q = str;
    }

    public /* synthetic */ d14(bu6 bu6Var, lx5 lx5Var, String str) {
        this.o = (byte) 11;
        this.p = bu6Var;
        this.q = lx5Var;
        this.r = str;
    }

    public /* synthetic */ d14() {
        this.o = (byte) 1;
    }
}
