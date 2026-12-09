package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class en0 extends rq4 implements pg1 {
    public final /* synthetic */ byte s;
    public byte t;
    public Object u;
    public Object v;
    public Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en0(Object obj, Object obj2, Object obj3, Object obj4, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.v = obj;
        this.u = obj2;
        this.w = obj3;
        this.x = obj4;
    }

    @Override // defpackage.pg1
    public final Object f(Object obj, Object obj2) {
        byte b = this.s;
        t45 t45Var = t45.a;
        switch (b) {
            case u42.s /* 0 */:
                return ((en0) r((ne0) obj2, (l15) obj)).t(t45Var);
            case 1:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
                return bi0.o;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 5:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 6:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 9:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            case 10:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
            default:
                return ((en0) r((ne0) obj2, (ai0) obj)).t(t45Var);
        }
    }

    @Override // defpackage.ax
    public final ne0 r(ne0 ne0Var, Object obj) {
        byte b = this.s;
        Object obj2 = this.x;
        switch (b) {
            case u42.s /* 0 */:
                en0 en0Var = new en0(ne0Var, (bg1) obj2, (c44) this.w);
                en0Var.u = obj;
                return en0Var;
            case 1:
                en0 en0Var2 = new en0(obj2, ne0Var, (byte) 1);
                en0Var2.u = obj;
                return en0Var2;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                return new en0((sg3) this.u, (w83) this.w, (w83) obj2, ne0Var, (byte) 2);
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                en0 en0Var3 = new en0(this.w, obj2, ne0Var, (byte) 3);
                en0Var3.u = obj;
                return en0Var3;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                return new en0(this.w, obj2, ne0Var, (byte) 4);
            case 5:
                return new en0(this.w, obj2, ne0Var, (byte) 5);
            case 6:
                return new en0((p04) this.v, (Map) this.u, (gy1) this.w, (cy1) obj2, ne0Var, (byte) 6);
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                en0 en0Var4 = new en0((bg1) obj2, (AtomicReference) this.v, (pg1) this.w, ne0Var);
                en0Var4.u = obj;
                return en0Var4;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                return new en0(obj2, ne0Var, (byte) 8);
            case 9:
                en0 en0Var5 = new en0(obj2, ne0Var, (byte) 9);
                en0Var5.u = obj;
                return en0Var5;
            case 10:
                return new en0((String) this.v, (z8) this.u, (fv0) this.w, (m95) obj2, ne0Var, (byte) 10);
            default:
                return new en0((p12) this.u, (jk5) this.w, (vy3) obj2, ne0Var, (byte) 11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x008f, code lost:
    
        if (r1 == r12) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0421, code lost:
    
        if (r3.isDestroyed() != false) goto L227;
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x0416, code lost:
    
        if (r3 == r12) goto L233;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:333:0x0615, code lost:
    
        if (r0 == r12) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:335:?, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0067, code lost:
    
        if (r3 == r12) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x05fa, code lost:
    
        if (defpackage.w70.y(350, r23) == r12) goto L310;
     */
    /* JADX WARN: Code restructure failed: missing block: B:368:0x06e9, code lost:
    
        if (r6 != r12) goto L326;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0714, code lost:
    
        if (r10.m1(r23) == r12) goto L367;
     */
    /* JADX WARN: Code restructure failed: missing block: B:383:0x0721, code lost:
    
        if (r10.m1(r23) != r12) goto L323;
     */
    /* JADX WARN: Code restructure failed: missing block: B:425:0x07d0, code lost:
    
        if (r1 == r12) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:430:0x07c5, code lost:
    
        if (r3 != r12) goto L397;
     */
    /* JADX WARN: Code restructure failed: missing block: B:435:0x07ad, code lost:
    
        if (r5.b(r23) == r12) goto L399;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0131, code lost:
    
        if (defpackage.ig6.c(0.0f, 1.0f, r2, r3, r23, 4) == r12) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        return r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f6, code lost:
    
        if (r0 == r12) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x058d  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0598  */
    /* JADX WARN: Removed duplicated region for block: B:317:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06e8  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:390:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ad  */
    /* JADX WARN: Type inference failed for: r0v168 */
    /* JADX WARN: Type inference failed for: r0v169 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v39, types: [ai0] */
    /* JADX WARN: Type inference failed for: r0v4, types: [byte] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v28, types: [k93] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v35, types: [k93] */
    /* JADX WARN: Type inference failed for: r2v48, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v60, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v87 */
    /* JADX WARN: Type inference failed for: r2v88 */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v90 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:272:0x0596 -> B:267:0x05b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:274:0x05b0 -> B:267:0x05b3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:328:0x06fe -> B:305:0x0701). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:331:0x0708 -> B:305:0x0701). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:333:0x0714 -> B:305:0x0701). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:337:0x0721 -> B:304:0x064c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:340:0x0725 -> B:306:0x0689). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x01ad -> B:68:0x017a). Please report as a decompilation issue!!! */
    @Override // defpackage.ax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 2064
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.en0.t(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en0(bg1 bg1Var, AtomicReference atomicReference, pg1 pg1Var, ne0 ne0Var) {
        super(2, ne0Var);
        this.s = (byte) 7;
        this.x = bg1Var;
        this.v = atomicReference;
        this.w = pg1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en0(Object obj, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.x = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en0(Object obj, Object obj2, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.w = obj;
        this.x = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ en0(Object obj, Object obj2, Object obj3, ne0 ne0Var, byte b) {
        super(2, ne0Var);
        this.s = b;
        this.u = obj;
        this.w = obj2;
        this.x = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en0(ne0 ne0Var, bg1 bg1Var, c44 c44Var) {
        super(2, ne0Var);
        this.s = (byte) 0;
        this.w = c44Var;
        this.x = bg1Var;
    }
}
