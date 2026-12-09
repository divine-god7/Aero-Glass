package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ao0 extends rq4 implements pg1 {
    public Iterator s;
    public gg4 t;
    public Object u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ List x;
    public final /* synthetic */ ArrayList y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao0(List list, ArrayList arrayList, ne0 ne0Var) {
        super(2, ne0Var);
        this.x = list;
        this.y = arrayList;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        return ((ao0) r((ne0) obj2, obj)).t(t45.a);
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        ao0 ao0Var = new ao0(this.x, this.y, ne0Var);
        ao0Var.w = obj;
        return ao0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0096 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.v
            r1 = 2
            r2 = 1
            r3 = 0
            bi0 r4 = defpackage.bi0.o
            if (r0 == 0) goto L2e
            if (r0 == r2) goto L1d
            if (r0 != r1) goto L17
            java.util.Iterator r0 = r11.s
            java.lang.Object r5 = r11.w
            java.util.List r5 = (java.util.List) r5
            defpackage.u42.R(r12)
            goto L3d
        L17:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r11)
            return r3
        L1d:
            java.lang.Object r0 = r11.u
            gg4 r5 = r11.t
            java.util.Iterator r6 = r11.s
            java.lang.Object r7 = r11.w
            java.util.List r7 = (java.util.List) r7
            defpackage.u42.R(r12)
            r10 = r7
            r7 = r5
            r5 = r10
            goto L5f
        L2e:
            defpackage.u42.R(r12)
            java.lang.Object r12 = r11.w
            java.util.List r0 = r11.x
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
            java.util.ArrayList r5 = r11.y
        L3d:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L96
            java.lang.Object r6 = r0.next()
            gg4 r6 = (defpackage.gg4) r6
            r11.w = r5
            r11.s = r0
            r11.t = r6
            r11.u = r12
            r11.v = r2
            java.lang.Object r7 = r6.a(r12, r11)
            if (r7 != r4) goto L5a
            goto L91
        L5a:
            r10 = r0
            r0 = r12
            r12 = r7
            r7 = r6
            r6 = r10
        L5f:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L94
            zn0 r12 = new zn0
            r8 = 0
            r12.<init>(r7, r3, r8)
            r5.add(r12)
            r11.w = r5
            r11.s = r6
            r11.t = r3
            r11.u = r3
            r11.v = r1
            dp r12 = r7.b
            jg4 r8 = new jg4
            gr4 r9 = r7.e
            java.lang.Object r9 = r9.getValue()
            android.content.SharedPreferences r9 = (android.content.SharedPreferences) r9
            java.util.Set r7 = r7.f
            r8.<init>(r9, r7)
            java.lang.Object r12 = r12.e(r8, r0, r11)
            if (r12 != r4) goto L92
        L91:
            return r4
        L92:
            r0 = r6
            goto L3d
        L94:
            r12 = r0
            goto L92
        L96:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ao0.t(java.lang.Object):java.lang.Object");
    }
}
