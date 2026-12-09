package defpackage;

import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class vf6 implements Runnable {
    public final /* synthetic */ byte o = 1;
    public final URL p;
    public final byte[] q;
    public final String r;
    public final Map s;
    public final Object t;
    public final /* synthetic */ ur5 u;

    public vf6(zf6 zf6Var, String str, URL url, byte[] bArr, Map map, of6 of6Var) {
        Objects.requireNonNull(zf6Var);
        this.u = zf6Var;
        o35.q(str);
        o35.t(url);
        this.p = url;
        this.q = bArr;
        this.t = of6Var;
        this.r = str;
        this.s = map;
    }

    public void a(int i, IOException iOException, byte[] bArr, Map map) {
        xb6 xb6Var = ((ui6) ((cs6) this.u).o).u;
        ui6.m(xb6Var);
        xb6Var.b0(new wr6(this, i, iOException, bArr, map));
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vf6.run():void");
    }

    public vf6(cs6 cs6Var, String str, URL url, byte[] bArr, HashMap hashMap, tr6 tr6Var) {
        Objects.requireNonNull(cs6Var);
        this.u = cs6Var;
        o35.q(str);
        this.p = url;
        this.q = bArr;
        this.t = tr6Var;
        this.r = str;
        this.s = hashMap;
    }
}
