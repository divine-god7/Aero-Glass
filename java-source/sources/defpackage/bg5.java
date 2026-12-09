package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class bg5 extends rq4 implements pg1 {
    public d10 s;
    public byte t;
    public /* synthetic */ Object u;
    public final /* synthetic */ ContentResolver v;
    public final /* synthetic */ Uri w;
    public final /* synthetic */ uk0 x;
    public final /* synthetic */ i10 y;
    public final /* synthetic */ Context z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg5(ContentResolver contentResolver, Uri uri, uk0 uk0Var, i10 i10Var, Context context, ne0 ne0Var) {
        super(2, ne0Var);
        this.v = contentResolver;
        this.w = uri;
        this.x = uk0Var;
        this.y = i10Var;
        this.z = context;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((bg5) r((ne0) obj2, (ia1) obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        bg5 bg5Var = new bg5(this.v, this.w, this.x, this.y, this.z, ne0Var);
        bg5Var.u = obj;
        return bg5Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007e, code lost:
    
        if (r6.m(r7, r10) == r5) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005c A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:9:0x0043, B:15:0x0054, B:17:0x005c, B:25:0x002b, B:27:0x003c), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x007e -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.t
            r1 = 2
            r2 = 1
            uk0 r3 = r10.x
            android.content.ContentResolver r4 = r10.v
            bi0 r5 = defpackage.bi0.o
            if (r0 == 0) goto L2f
            if (r0 == r2) goto L25
            if (r0 != r1) goto L1e
            d10 r0 = r10.s
            java.lang.Object r6 = r10.u
            ia1 r6 = (defpackage.ia1) r6
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r0
            goto L43
        L1c:
            r10 = move-exception
            goto L87
        L1e:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r10)
            r10 = 0
            return r10
        L25:
            d10 r0 = r10.s
            java.lang.Object r6 = r10.u
            ia1 r6 = (defpackage.ia1) r6
            defpackage.u42.R(r11)     // Catch: java.lang.Throwable -> L1c
            goto L54
        L2f:
            defpackage.u42.R(r11)
            java.lang.Object r11 = r10.u
            ia1 r11 = (defpackage.ia1) r11
            android.net.Uri r0 = r10.w
            r6 = 0
            r4.registerContentObserver(r0, r6, r3)
            i10 r0 = r10.y     // Catch: java.lang.Throwable -> L1c
            d10 r6 = new d10     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L1c
        L43:
            r10.u = r11     // Catch: java.lang.Throwable -> L1c
            r10.s = r6     // Catch: java.lang.Throwable -> L1c
            r10.t = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r0 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r0 != r5) goto L50
            goto L80
        L50:
            r9 = r6
            r6 = r11
            r11 = r0
            r0 = r9
        L54:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L81
            r0.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.z     // Catch: java.lang.Throwable -> L1c
            q83 r7 = defpackage.cg5.a     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.u = r6     // Catch: java.lang.Throwable -> L1c
            r10.s = r0     // Catch: java.lang.Throwable -> L1c
            r10.t = r1     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.m(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r5) goto L19
        L80:
            return r5
        L81:
            r4.unregisterContentObserver(r3)
            t45 r10 = defpackage.t45.a
            return r10
        L87:
            r4.unregisterContentObserver(r3)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bg5.t(java.lang.Object):java.lang.Object");
    }
}
