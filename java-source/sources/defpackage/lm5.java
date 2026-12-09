package defpackage;

import android.os.SystemClock;
import com.google.android.gms.common.api.Status;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class lm5 implements id3 {
    public final mt1 o;
    public final short p;
    public final kh q;
    public final long r;
    public final long s;

    /* JADX WARN: Multi-variable type inference failed */
    public lm5(mt1 mt1Var, int i, kh khVar, long j, long j2) {
        this.o = mt1Var;
        this.p = i;
        this.q = khVar;
        this.r = j;
        this.s = j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static defpackage.fd0 a(defpackage.em5 r4, defpackage.ix r5, int r6) {
        /*
            ok6 r5 = r5.J
            r0 = 0
            if (r5 != 0) goto L7
            r5 = r0
            goto L9
        L7:
            fd0 r5 = r5.r
        L9:
            if (r5 == 0) goto L35
            boolean r1 = r5.p
            if (r1 == 0) goto L35
            int[] r1 = r5.r
            r2 = 0
            if (r1 != 0) goto L24
            int[] r1 = r5.t
            if (r1 != 0) goto L19
            goto L2b
        L19:
            int r3 = r1.length
            if (r2 >= r3) goto L2b
            r3 = r1[r2]
            if (r3 != r6) goto L21
            goto L35
        L21:
            int r2 = r2 + 1
            goto L19
        L24:
            int r3 = r1.length
            if (r2 >= r3) goto L35
            r3 = r1[r2]
            if (r3 != r6) goto L32
        L2b:
            int r4 = r4.o
            int r6 = r5.s
            if (r4 >= r6) goto L35
            return r5
        L32:
            int r2 = r2 + 1
            goto L24
        L35:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm5.a(em5, ix, int):fd0");
    }

    @Override // defpackage.id3
    public final void j(t67 t67Var) {
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        long j2;
        if (this.o.a()) {
            l44 l44Var = (l44) k44.k().o;
            if (l44Var == null || l44Var.p) {
                em5 em5Var = (em5) this.o.j.get(this.q);
                if (em5Var != null) {
                    Object obj = em5Var.e;
                    if (obj instanceof ix) {
                        ix ixVar = (ix) obj;
                        int i5 = 0;
                        boolean z = this.r > 0;
                        short s = ixVar.E;
                        int i6 = 100;
                        if (l44Var != null) {
                            z &= l44Var.q;
                            int i7 = l44Var.r;
                            int i8 = l44Var.s;
                            i = l44Var.o;
                            if (ixVar.J != null && !ixVar.e()) {
                                fd0 a = a(em5Var, ixVar, this.p);
                                if (a == null) {
                                    return;
                                }
                                boolean z2 = a.q && this.r > 0;
                                i8 = a.s;
                                z = z2;
                            }
                            i3 = i7;
                            i2 = i8;
                        } else {
                            i = 0;
                            i2 = 100;
                            i3 = 5000;
                        }
                        mt1 mt1Var = this.o;
                        int i9 = -1;
                        if (t67Var.j()) {
                            i4 = 0;
                        } else {
                            if (!t67Var.d) {
                                Exception g = t67Var.g();
                                if (g instanceof ih) {
                                    Status status = ((ih) g).o;
                                    i6 = status.o;
                                    ed0 ed0Var = status.r;
                                    if (ed0Var != null) {
                                        i5 = ed0Var.p;
                                        i4 = i6;
                                    }
                                } else {
                                    i4 = 101;
                                    i5 = -1;
                                }
                            }
                            i4 = i6;
                            i5 = -1;
                        }
                        if (z) {
                            long j3 = this.r;
                            long j4 = this.s;
                            long currentTimeMillis = System.currentTimeMillis();
                            i9 = (int) (SystemClock.elapsedRealtime() - j4);
                            j2 = currentTimeMillis;
                            j = j3;
                        } else {
                            j = 0;
                            j2 = 0;
                        }
                        mm5 mm5Var = new mm5(new p43(this.p, i4, i5, j, j2, null, null, s, i9), i, i3, i2);
                        jn5 jn5Var = mt1Var.m;
                        jn5Var.sendMessage(jn5Var.obtainMessage(18, mm5Var));
                    }
                }
            }
        }
    }
}
