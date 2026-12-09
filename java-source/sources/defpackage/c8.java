package defpackage;

import android.view.DragEvent;
import android.view.View;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class c8 implements View.OnDragListener, ky0 {
    public final ny0 a;
    public final zp b;
    public final b8 c;

    public c8() {
        ny0 ny0Var = new ny0();
        ny0Var.E = 0L;
        this.a = ny0Var;
        this.b = new zp(0);
        this.c = new b8(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        k44 k44Var = new k44(dragEvent);
        int action = dragEvent.getAction();
        zp zpVar = this.b;
        ny0 ny0Var = this.a;
        switch (action) {
            case 1:
                az3 az3Var = new az3();
                ku6.c(ny0Var, new ly0(k44Var, ny0Var, az3Var));
                boolean z = az3Var.o;
                tp tpVar = new tp(zpVar);
                while (tpVar.hasNext()) {
                    ((ny0) tpVar.next()).i1();
                }
                break;
            case su3.FLOAT_FIELD_NUMBER /* 2 */:
                ny0Var.h1(k44Var);
                break;
            case su3.LONG_FIELD_NUMBER /* 4 */:
                ku6.c(ny0Var, new w((Object) k44Var, (byte) 22));
                zpVar.clear();
                break;
            case 5:
                ny0Var.f1();
                break;
            case 6:
                ny0Var.g1();
                break;
        }
        return false;
    }
}
