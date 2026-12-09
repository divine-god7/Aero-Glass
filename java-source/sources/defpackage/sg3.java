package defpackage;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class sg3 {
    public final u55 a;
    public final th0 b;
    public final zf1 c;
    public final gr4 d;
    public final ConcurrentHashMap e;

    public sg3(Context context, u55 u55Var) {
        g42 g42Var = new g42(context, (byte) 2);
        qg3 qg3Var = qg3.v;
        lq0 lq0Var = vw0.a;
        bq0 bq0Var = bq0.q;
        pg3 pg3Var = pg3.v;
        bq0Var.getClass();
        this.a = u55Var;
        this.b = bq0Var;
        this.c = pg3Var;
        this.d = new gr4(g42Var);
        this.e = new ConcurrentHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.pb5 r18, boolean r19, long r20, defpackage.pe0 r22) {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            r2 = r19
            r3 = r22
            boolean r4 = r3 instanceof defpackage.rg3
            if (r4 == 0) goto L1c
            r4 = r3
            rg3 r4 = (defpackage.rg3) r4
            int r5 = r4.w
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1c
            int r5 = r5 - r6
            r4.w = r5
        L1a:
            r6 = r4
            goto L22
        L1c:
            rg3 r4 = new rg3
            r4.<init>(r1, r3)
            goto L1a
        L22:
            java.lang.Object r3 = r6.u
            int r4 = r6.w
            th0 r7 = r1.b
            r8 = 0
            r9 = 2
            r5 = 1
            bi0 r10 = defpackage.bi0.o
            if (r4 == 0) goto L4b
            if (r4 == r5) goto L3d
            if (r4 != r9) goto L37
            defpackage.u42.R(r3)
            return r3
        L37:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r0)
            return r8
        L3d:
            int r0 = r6.t
            long r4 = (long) r0
            boolean r0 = r6.s
            pb5 r2 = r6.r
            defpackage.u42.R(r3)
            r11 = r4
            r5 = r3
            r3 = r0
            goto L68
        L4b:
            defpackage.u42.R(r3)
            r6.r = r0
            r6.s = r2
            r3 = r20
            int r11 = (int) r3
            r6.t = r11
            r6.w = r5
            gy1 r5 = new gy1
            r5.<init>(r0, r2, r1, r8)
            java.lang.Object r5 = defpackage.kp0.Z(r7, r5, r6)
            if (r5 != r10) goto L65
            goto L9e
        L65:
            r11 = r3
            r3 = r2
            r2 = r0
        L68:
            r4 = r5
            ve1 r4 = (defpackage.ve1) r4
            if (r4 == 0) goto L89
            qg3 r0 = defpackage.qg3.v
            java.lang.Object r0 = r0.a()
            java.lang.Number r0 = (java.lang.Number) r0
            long r13 = r0.longValue()
            long r15 = r4.a()
            long r13 = r13 - r15
            r15 = 0
            int r0 = (r15 > r13 ? 1 : (r15 == r13 ? 0 : -1))
            if (r0 > 0) goto L89
            int r0 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r0 >= 0) goto L89
            return r4
        L89:
            p r0 = new p
            r5 = 0
            r0.<init>(r1, r2, r3, r4, r5)
            r6.r = r8
            r6.s = r3
            int r1 = (int) r11
            r6.t = r1
            r6.w = r9
            java.lang.Object r0 = defpackage.kp0.Z(r7, r0, r6)
            if (r0 != r10) goto L9f
        L9e:
            return r10
        L9f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sg3.a(pb5, boolean, long, pe0):java.lang.Object");
    }

    public final void b(long j, String str, String str2) {
        gr4 gr4Var = this.d;
        try {
            ((File) gr4Var.getValue()).mkdirs();
            a81.U(new File((File) gr4Var.getValue(), str.concat(".json")), j + "\n" + str2);
        } catch (IOException unused) {
        }
    }
}
