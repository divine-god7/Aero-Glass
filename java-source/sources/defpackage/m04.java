package defpackage;

import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import androidx.profileinstaller.ProfileInstallReceiver;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public class m04 implements kd3, aa3, r24, cw3, c54, rr5 {
    public static final m04 q = new m04((Object) new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, (byte) 1);
    public final /* synthetic */ byte o;
    public Object p;

    public m04(byte b) {
        this.o = b;
        switch (b) {
            case 5:
                this.p = new AtomicReference(null);
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                this.p = o35.f(k45.b);
                break;
            case 9:
                this.p = new ek4(n63.b);
                break;
            case 13:
                l13 l13Var = new l13();
                this.p = l13Var;
                if (!l13Var.p) {
                    if (l13Var.q) {
                        du3.a("ManagedValuesStore tried to enter composition twice. Did you attempt to install the same store multiple times or into two compositions?");
                    }
                    l13Var.a();
                    l13Var.q = true;
                    break;
                }
                break;
            case 18:
                this.p = new LinkedHashMap();
                break;
            case 19:
                this.p = new Region();
                break;
            case 24:
                break;
            default:
                this.p = new n2(this);
                break;
        }
    }

    @Override // defpackage.aa3
    public long F0(int i, long j) {
        o01 o01Var = (o01) this.p;
        pm3 pm3Var = o01Var.a;
        if (i != 1 || pm3Var.h() >= 1.0f) {
            return 0L;
        }
        int i2 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i2) >= 0.0f) {
            return 0L;
        }
        float intBitsToFloat = Float.intBitsToFloat(i2);
        float h = pm3Var.h();
        o01Var.a(intBitsToFloat);
        float h2 = (h - pm3Var.h()) * o01Var.d;
        return (Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(h2) & 4294967295L);
    }

    @Override // defpackage.aa3
    public long X(int i, long j, long j2) {
        if (i != 1) {
            return 0L;
        }
        int i2 = (int) (j2 & 4294967295L);
        if (Float.intBitsToFloat(i2) <= 0.0f) {
            return 0L;
        }
        o01 o01Var = (o01) this.p;
        float intBitsToFloat = Float.intBitsToFloat(i2);
        pm3 pm3Var = o01Var.a;
        float h = pm3Var.h();
        o01Var.a(intBitsToFloat);
        float h2 = (h - pm3Var.h()) * o01Var.d;
        return (Float.floatToRawIntBits(h2) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    @Override // defpackage.c54
    public b54 a(String str) {
        str.getClass();
        hq4 hq4Var = (hq4) this.p;
        String databaseName = hq4Var.getDatabaseName();
        if (databaseName == null) {
            if (!str.equals(":memory:")) {
                k64.a(ru3.o("This driver is configured to open an in-memory database but a file-based named '", str, "' was requested."));
                return null;
            }
        } else if (!databaseName.equals(str) && !ko4.N(databaseName, '/').equals(ko4.N(str, '/'))) {
            kp.n("This driver is configured to open a database named '", hq4Var.getDatabaseName(), "' but '", str, "' was requested.");
            return null;
        }
        return new gq4(hq4Var.C());
    }

    @Override // defpackage.c54
    public boolean b() {
        return true;
    }

    public void c(gl2 gl2Var) {
        if (!gl2Var.I()) {
            h72.b("DepthSortedSet.add called on an unattached node");
        }
        ((ek4) this.p).add(gl2Var);
    }

    public void e(float f, float f2, float f3, float f4, int i) {
        ((sk) this.p).i().g(f, f2, f3, f4, i);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(2:3|(4:5|6|7|(1:(1:(1:(5:12|13|14|(3:18|19|(1:22)(1:21))|16)(2:36|37))(4:38|33|(5:35|13|14|(0)|16)|22))(4:39|40|41|42))(3:45|(0)|16)))|47|6|7|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0094, code lost:
    
        if (r0.c(r1) == r6) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00ad -> B:13:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(android.graphics.Bitmap r12, defpackage.pe0 r13) {
        /*
            Method dump skipped, instructions count: 180
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m04.f(android.graphics.Bitmap, pe0):java.lang.Object");
    }

    public m2 g(int i) {
        return null;
    }

    @Override // defpackage.cw3
    public void h() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    public void i() {
        ((fc0) this.p).getClass();
    }

    @Override // defpackage.cw3
    public void j(int i, Object obj) {
        String str;
        switch (i) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case su3.INTEGER_FIELD_NUMBER /* 3 */:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                str = "RESULT_IO_EXCEPTION";
                break;
            case su3.BYTES_FIELD_NUMBER /* 8 */:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i == 6 || i == 7 || i == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.p).setResultCode(i);
    }

    public m2 k(int i) {
        return null;
    }

    public gn4 l() {
        return (gn4) ((kn4) this.p).getValue();
    }

    public void m(float f, float f2, float f3, float f4) {
        sk skVar = (sk) this.p;
        b40 i = skVar.i();
        float intBitsToFloat = Float.intBitsToFloat((int) (skVar.t() >> 32)) - (f3 + f);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (skVar.t() & 4294967295L)) - (f4 + f2);
        long floatToRawIntBits = (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
        if (Float.intBitsToFloat((int) (floatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (floatToRawIntBits & 4294967295L)) < 0.0f) {
            g72.a("Width and height must be greater than or equal to zero");
        }
        skVar.D(floatToRawIntBits);
        i.h(f, f2);
    }

    public boolean n(int i, int i2, Bundle bundle) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // defpackage.aa3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object n0(long r6, defpackage.ne0 r8) {
        /*
            r5 = this;
            java.lang.Object r0 = r5.p
            o01 r0 = (defpackage.o01) r0
            boolean r1 = r8 instanceof defpackage.n01
            if (r1 == 0) goto L17
            r1 = r8
            n01 r1 = (defpackage.n01) r1
            int r2 = r1.u
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.u = r2
            goto L1e
        L17:
            n01 r1 = new n01
            pe0 r8 = (defpackage.pe0) r8
            r1.<init>(r5, r8)
        L1e:
            java.lang.Object r5 = r1.s
            int r8 = r1.u
            r2 = 1
            if (r8 == 0) goto L34
            if (r8 != r2) goto L2d
            long r6 = r1.r
            defpackage.u42.R(r5)
            goto L5d
        L2d:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.kp.w(r5)
            r5 = 0
            return r5
        L34:
            defpackage.u42.R(r5)
            tm3 r5 = r0.b
            java.lang.Object r5 = r5.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 != 0) goto L4c
            r5 = 0
            z65 r5 = defpackage.z65.a(r5)
            return r5
        L4c:
            float r5 = defpackage.z65.e(r6)
            r1.r = r6
            r1.u = r2
            java.lang.Object r5 = r0.b(r5, r1)
            bi0 r8 = defpackage.bi0.o
            if (r5 != r8) goto L5d
            return r8
        L5d:
            z65 r5 = defpackage.z65.a(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m04.n0(long, ne0):java.lang.Object");
    }

    public boolean o(gl2 gl2Var) {
        if (!gl2Var.I()) {
            h72.b("DepthSortedSet.remove called on an unattached node");
        }
        return ((ek4) this.p).remove(gl2Var);
    }

    public void p(float f, long j) {
        b40 i = ((sk) this.p).i();
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        i.h(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        i.c(f);
        i.h(-Float.intBitsToFloat(i2), -Float.intBitsToFloat(i3));
    }

    public void q(float f, float f2, long j) {
        b40 i = ((sk) this.p).i();
        int i2 = (int) (j >> 32);
        int i3 = (int) (j & 4294967295L);
        i.h(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
        i.b(f, f2);
        i.h(-Float.intBitsToFloat(i2), -Float.intBitsToFloat(i3));
    }

    public void r(x82 x82Var) {
        ((Region) this.p).set(x82Var.a, x82Var.b, x82Var.c, x82Var.d);
    }

    public void s(float f, float f2) {
        ((sk) this.p).i().h(f, f2);
    }

    @Override // defpackage.kd3
    public void t(Exception exc) {
        ((x30) this.p).h(new k24(exc));
    }

    public String toString() {
        switch (this.o) {
            case 1:
                return "Bradford";
            case 9:
                return ((ek4) this.p).toString();
            case 23:
                return "<" + ((String) this.p) + '>';
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
    
        if (r5.a > ((defpackage.sn0) r1).a) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void u(defpackage.gn4 r5) {
        /*
            r4 = this;
            r5.getClass()
            java.lang.Object r4 = r4.p
            kn4 r4 = (defpackage.kn4) r4
        L7:
            java.lang.Object r0 = r4.getValue()
            r1 = r0
            gn4 r1 = (defpackage.gn4) r1
            boolean r2 = r1 instanceof defpackage.wx3
            if (r2 != 0) goto L3c
            k45 r2 = defpackage.k45.b
            boolean r2 = defpackage.x92.j(r1, r2)
            if (r2 == 0) goto L1b
            goto L3c
        L1b:
            boolean r2 = r1 instanceof defpackage.sn0
            if (r2 == 0) goto L29
            int r2 = r5.a
            r3 = r1
            sn0 r3 = (defpackage.sn0) r3
            int r3 = r3.a
            if (r2 <= r3) goto L3d
            goto L3c
        L29:
            boolean r2 = r1 instanceof defpackage.h81
            if (r2 == 0) goto L2e
            goto L3d
        L2e:
            boolean r4 = r1 instanceof defpackage.qa3
            if (r4 == 0) goto L38
            java.lang.String r4 = "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"
            defpackage.kp.w(r4)
            return
        L38:
            defpackage.kp.r()
            return
        L3c:
            r1 = r5
        L3d:
            boolean r0 = r4.i(r0, r1)
            if (r0 == 0) goto L7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m04.u(gn4):void");
    }

    @Override // defpackage.rr5
    public Object zza() {
        switch (this.o) {
            case 26:
                return ((o8) this.p).a;
            default:
                return new m57(((o8) ((m04) this.p).p).a);
        }
    }

    public m04(Set set) {
        this.o = (byte) 0;
        this.p = new HashMap();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            l04 l04Var = (l04) it.next();
            HashMap hashMap = (HashMap) this.p;
            l04Var.getClass();
            hashMap.put(dl0.class, l04Var.a);
        }
    }

    public m04(jn jnVar, o63 o63Var) {
        this.o = (byte) 11;
        this.p = jnVar;
    }

    public m04(hq4 hq4Var) {
        this.o = (byte) 22;
        hq4Var.getClass();
        this.p = hq4Var;
    }

    public m04(boolean z) {
        this.o = (byte) 4;
        this.p = new AtomicBoolean(z);
    }

    public m04(View view) {
        this.o = (byte) 21;
        if (Build.VERSION.SDK_INT >= 30) {
            bk4 bk4Var = new bk4(view);
            bk4Var.q = view;
            this.p = bk4Var;
            return;
        }
        this.p = new n13(view);
    }

    public m04(aa0 aa0Var) {
        this.o = (byte) 14;
        this.p = new CopyOnWriteArrayList();
        new HashMap();
    }

    public /* synthetic */ m04(Object obj, byte b) {
        this.o = b;
        this.p = obj;
    }

    public m04(Window window, View view) {
        this.o = (byte) 25;
        m04 m04Var = new m04(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.p = new kf5(window, m04Var);
        } else if (i >= 30) {
            this.p = new jf5(window, m04Var);
        } else {
            this.p = new gf5(window, m04Var);
        }
    }

    public m04(long[] jArr) {
        x73 x73Var;
        this.o = (byte) 20;
        if (jArr != null) {
            long[] copyOf = Arrays.copyOf(jArr, jArr.length);
            x73Var = new x73(copyOf.length);
            int i = x73Var.b;
            if (i >= 0) {
                if (copyOf.length != 0) {
                    int length = copyOf.length + i;
                    long[] jArr2 = x73Var.a;
                    if (jArr2.length < length) {
                        jArr2 = Arrays.copyOf(jArr2, Math.max(length, (jArr2.length * 3) / 2));
                        x73Var.a = jArr2;
                    }
                    int i2 = x73Var.b;
                    if (i != i2) {
                        aq.o0(jArr2, jArr2, copyOf.length + i, i, i2);
                    }
                    aq.o0(copyOf, jArr2, i, 0, copyOf.length);
                    x73Var.b += copyOf.length;
                }
            } else {
                u26.e("");
                throw null;
            }
        } else {
            x73Var = new x73();
        }
        this.p = x73Var;
    }

    public void d(int i, m2 m2Var, String str, Bundle bundle) {
    }
}
