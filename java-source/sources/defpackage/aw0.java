package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes2.dex */
public final class aw0 extends RuntimeException {
    public final qb0 o;

    public aw0(qb0 qb0Var) {
        this.o = qb0Var;
        if (qb0Var.b) {
            return;
        }
        int[] iArr = {201, 202, 204, 206, 207, 125, -127, 126665345, 200};
        List list = qb0Var.a;
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            rb0 rb0Var = (rb0) list.get(i);
            if (!aq.l0(iArr, rb0Var.a)) {
                if (rb0Var.a == 100) {
                    int i3 = i + 2;
                    if (i3 < size && ((rb0) list.get(i3)).a == 1000) {
                        break;
                    } else {
                        a80.n0(arrayList);
                    }
                } else {
                    arrayList.add(rb0Var);
                }
            }
            i = i2;
        }
        int size2 = arrayList.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size2];
        for (int i4 = 0; i4 < size2; i4++) {
            stackTraceElementArr[i4] = new StackTraceElement("$$compose", ru3.j(((rb0) arrayList.get(i4)).a, "m$"), "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        qb0 qb0Var = this.o;
        if (!qb0Var.b) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb = new StringBuilder("Composition stack when thrown:\n");
        ws2 x = w70.x();
        List list = qb0Var.a;
        list.getClass();
        w23 w23Var = new w23(list);
        int b = w23Var.b();
        for (int i = 0; i < b; i++) {
            ((rb0) w23Var.get(i)).getClass();
        }
        ws2 q = w70.q(x);
        q.getClass();
        w23 w23Var2 = new w23(q);
        int b2 = w23Var2.b();
        for (int i2 = 0; i2 < b2; i2++) {
            String str = (String) w23Var2.get(i2);
            sb.append("\tat ");
            sb.append(str);
            sb.append('\n');
        }
        return sb.toString();
    }
}
