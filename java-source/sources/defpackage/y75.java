package defpackage;

import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class y75 extends zd {
    public final View P;
    public final da3 Q;
    public v54 R;
    public bg1 S;
    public bg1 T;
    public bg1 U;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public y75(android.content.Context r8, defpackage.bg1 r9, defpackage.gh1 r10, defpackage.w54 r11, int r12, defpackage.wj3 r13) {
        /*
            r7 = this;
            java.lang.Object r9 = r9.k(r8)
            r5 = r9
            android.view.View r5 = (android.view.View) r5
            da3 r4 = new da3
            r4.<init>()
            r0 = r7
            r1 = r8
            r2 = r10
            r3 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.P = r5
            r0.Q = r4
            r7 = 0
            r0.setClipChildren(r7)
            java.lang.String r7 = java.lang.String.valueOf(r3)
            r8 = 0
            if (r11 == 0) goto L28
            java.lang.Object r9 = r11.f(r7)
            goto L29
        L28:
            r9 = r8
        L29:
            boolean r10 = r9 instanceof android.util.SparseArray
            if (r10 == 0) goto L30
            r8 = r9
            android.util.SparseArray r8 = (android.util.SparseArray) r8
        L30:
            if (r8 == 0) goto L35
            r5.restoreHierarchyState(r8)
        L35:
            if (r11 == 0) goto L44
            ud r8 = new ud
            r9 = 2
            r8.<init>(r0, r9)
            v54 r7 = r11.a(r7, r8)
            r0.setSavableRegistryEntry(r7)
        L44:
            w5 r7 = defpackage.b60.a
            r0.S = r7
            r0.T = r7
            r0.U = r7
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y75.<init>(android.content.Context, bg1, gh1, w54, int, wj3):void");
    }

    public static final void j(y75 y75Var) {
        y75Var.U.k(y75Var.P);
        y75Var.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(v54 v54Var) {
        v54 v54Var2 = this.R;
        if (v54Var2 != null) {
            ((sk) v54Var2).F();
        }
        this.R = v54Var;
    }

    public final da3 getDispatcher() {
        return this.Q;
    }

    public final bg1 getReleaseBlock() {
        return this.U;
    }

    public final bg1 getResetBlock() {
        return this.T;
    }

    public /* bridge */ /* synthetic */ a0 getSubCompositionView() {
        return null;
    }

    public final bg1 getUpdateBlock() {
        return this.S;
    }

    public final void setReleaseBlock(bg1 bg1Var) {
        this.U = bg1Var;
        setRelease(new ud(this, (byte) 3));
    }

    public final void setResetBlock(bg1 bg1Var) {
        this.T = bg1Var;
        setReset(new ud(this, (byte) 4));
    }

    public final void setUpdateBlock(bg1 bg1Var) {
        this.S = bg1Var;
        setUpdate(new ud(this, (byte) 5));
    }

    public View getViewRoot() {
        return this;
    }
}
