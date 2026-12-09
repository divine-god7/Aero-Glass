package defpackage;

import android.content.ComponentCallbacks;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.util.Log;
import android.view.ContextMenu;
import android.view.View;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public class gw0 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener, ComponentCallbacks, View.OnCreateContextMenuListener, br2, i85, yu1, i64 {
    public static final Object A = null;
    public final int o = -1;
    public final String p = UUID.randomUUID().toString();
    public final ki0 q = new ki0((byte) 10);
    public final rq2 r = rq2.s;
    public er2 s;
    public f44 t;
    public final ArrayList u;
    public final k44 v;
    public final fw0 w;
    public int x;
    public boolean y;
    public boolean z;

    public gw0() {
        new w73();
        new AtomicInteger();
        this.u = new ArrayList();
        this.v = new k44(this);
        this.s = new er2(this, true);
        this.t = new f44(new h64(this, new e9(this, (byte) 26)));
        ArrayList arrayList = this.u;
        k44 k44Var = this.v;
        if (!arrayList.contains(k44Var)) {
            if (this.o >= 0) {
                gw0 gw0Var = (gw0) k44Var.o;
                ((h64) gw0Var.t.p).a();
                or4.p(gw0Var);
            } else {
                arrayList.add(k44Var);
            }
        }
        new dw0((Object) this, (byte) 0);
        new ew0(this);
        this.w = new fw0(this);
        this.x = -1;
        new y57(this);
    }

    public final ki0 a() {
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    @Override // defpackage.i64
    public final f44 c() {
        return (f44) this.t.q;
    }

    @Override // defpackage.yu1
    public final f85 e() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // defpackage.yu1
    public final nk0 f() {
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Override // defpackage.i85
    public final h85 g() {
        throw new IllegalStateException("Can't access ViewModels from detached fragment");
    }

    @Override // defpackage.br2
    public final er2 h() {
        return this.s;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        String str;
        if (this.y) {
            return;
        }
        if (ki0.r(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.z) {
            return;
        }
        this.z = true;
        this.y = true;
        if (this.x >= 0) {
            ki0 a = a();
            int i = this.x;
            if (i < 0) {
                kp.q(ru3.j(i, "Bad id: "));
                return;
            }
            synchronized (((ArrayList) a.p)) {
            }
            this.x = -1;
            return;
        }
        lw lwVar = new lw(a());
        ff1 ff1Var = new ff1();
        ff1Var.a = 3;
        ff1Var.b = this;
        lwVar.a.add(ff1Var);
        ff1Var.c = 0;
        ff1Var.d = 0;
        ff1Var.e = 0;
        ff1Var.f = 0;
        ki0 ki0Var = lwVar.b;
        if (lwVar.c) {
            kp.w("commit already called");
            return;
        }
        if (ki0.r(2)) {
            Log.v("FragmentManager", "Commit: " + lwVar);
            PrintWriter printWriter = new PrintWriter(new a03());
            ArrayList arrayList = lwVar.a;
            printWriter.print("  ");
            printWriter.print("mName=");
            printWriter.print((String) null);
            printWriter.print(" mIndex=");
            printWriter.print(lwVar.d);
            printWriter.print(" mCommitted=");
            printWriter.println(lwVar.c);
            if (!arrayList.isEmpty()) {
                printWriter.print("  ");
                printWriter.println("Operations:");
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ff1 ff1Var2 = (ff1) arrayList.get(i2);
                    switch (ff1Var2.a) {
                        case u42.s /* 0 */:
                            str = "NULL";
                            break;
                        case 1:
                            str = "ADD";
                            break;
                        case su3.FLOAT_FIELD_NUMBER /* 2 */:
                            str = "REPLACE";
                            break;
                        case su3.INTEGER_FIELD_NUMBER /* 3 */:
                            str = "REMOVE";
                            break;
                        case su3.LONG_FIELD_NUMBER /* 4 */:
                            str = "HIDE";
                            break;
                        case 5:
                            str = "SHOW";
                            break;
                        case 6:
                            str = "DETACH";
                            break;
                        case su3.DOUBLE_FIELD_NUMBER /* 7 */:
                            str = "ATTACH";
                            break;
                        case su3.BYTES_FIELD_NUMBER /* 8 */:
                            str = "SET_PRIMARY_NAV";
                            break;
                        case 9:
                            str = "UNSET_PRIMARY_NAV";
                            break;
                        case 10:
                            str = "OP_SET_MAX_LIFECYCLE";
                            break;
                        default:
                            str = "cmd=" + ff1Var2.a;
                            break;
                    }
                    printWriter.print("  ");
                    printWriter.print("  Op #");
                    printWriter.print(i2);
                    printWriter.print(": ");
                    printWriter.print(str);
                    printWriter.print(" ");
                    printWriter.println(ff1Var2.b);
                    if (ff1Var2.c != 0 || ff1Var2.d != 0) {
                        printWriter.print("  ");
                        printWriter.print("enterAnim=#");
                        printWriter.print(Integer.toHexString(ff1Var2.c));
                        printWriter.print(" exitAnim=#");
                        printWriter.println(Integer.toHexString(ff1Var2.d));
                    }
                    if (ff1Var2.e != 0 || ff1Var2.f != 0) {
                        printWriter.print("  ");
                        printWriter.print("popEnterAnim=#");
                        printWriter.print(Integer.toHexString(ff1Var2.e));
                        printWriter.print(" popExitAnim=#");
                        printWriter.println(Integer.toHexString(ff1Var2.f));
                    }
                }
            }
            printWriter.close();
        }
        lwVar.c = true;
        lwVar.d = -1;
        synchronized (((ArrayList) ki0Var.p)) {
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.p);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
