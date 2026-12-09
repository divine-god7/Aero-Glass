package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.telephony.TelephonyManager;
import java.io.File;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class nd extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public Object u;
    public /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nd(Object obj, Object obj2, Object obj3, int i, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = i;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((nd) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 1:
                return ((nd) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ((nd) r((ne0) obj2, (w83) obj)).t(t45Var);
                return bi0.o;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                return ((nd) r((ne0) obj2, (zv3) obj)).t(t45Var);
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((nd) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((nd) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((nd) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.w;
        switch (b) {
            case u42.s /* 0 */:
                return new nd((k8) this.u, (Instant) this.v, (Duration) obj2, this.t, ne0Var, (byte) 0);
            case 1:
                return new nd((ArrayList) this.u, (hv1) this.v, (f92) obj2, ne0Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                nd ndVar = new nd((TelephonyManager) obj2, ne0Var, (byte) 2);
                ndVar.v = obj;
                return ndVar;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                nd ndVar2 = new nd((File) obj2, ne0Var, (byte) 3);
                ndVar2.v = obj;
                return ndVar2;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new nd((Context) this.u, (z7) this.v, (IntentFilter) obj2, this.t, ne0Var, (byte) 4);
            case 5:
                nd ndVar3 = new nd(this.v, obj2, ne0Var, (byte) 5);
                ndVar3.u = obj;
                return ndVar3;
            default:
                return new nd(this.v, obj2, ne0Var, (byte) 6);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x01fe, code lost:
    
        if (r0.e(r21, r1) == r9) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:?, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0227, code lost:
    
        if (defpackage.re.a(r0, r2, r1, null, null, r21, 12) == r9) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0235, code lost:
    
        if (r0.e(r21, r1) == r9) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r1 == r9) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0059, code lost:
    
        if (r0.a(r2, r21) == r9) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b8, code lost:
    
        if (r2.f(r1, r21) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00a9, code lost:
    
        if (r2.D(r21) == r0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x016f, code lost:
    
        if (defpackage.w70.l(r2, r3, r21) == r0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01c3, code lost:
    
        if (defpackage.w70.y(5000, r21) != r3) goto L94;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:91:0x01c3 -> B:92:0x019b). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 792
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nd.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nd(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.w = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nd(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nd(ArrayList arrayList, hv1 hv1Var, f92 f92Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 1;
        this.u = arrayList;
        this.v = hv1Var;
        this.w = f92Var;
    }
}
