package defpackage;

import android.text.Layout;
import android.text.TextPaint;
import java.text.BreakIterator;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;

/* compiled from: r8-map-id-0dc27fee50b6c8e89c4f1a6296fd4f60fdcf4dbab7e199c98ac382540e50f958 */
/* loaded from: /sdcard/MIUI/ShareMe/classes.dex */
public final class ga implements jm3 {
    public final String a;
    public final iw4 b;
    public final List c;
    public final List d;
    public final od1 e;
    public final tu0 f;
    public final wc g;
    public final CharSequence h;
    public final tk2 i;
    public ki0 j;
    public final boolean k;
    public final int l;
    public final int m;

    /* JADX WARN: Code restructure failed: missing block: B:112:0x039b, code lost:
    
        if ((r6.b.c & 1095216660480L) != 0) goto L192;
     */
    /* JADX WARN: Code restructure failed: missing block: B:445:0x009d, code lost:
    
        if (r7 == 1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x07d9  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x084e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0878 A[LOOP:5: B:278:0x0876->B:279:0x0878, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x015e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:423:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x029f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00ae  */
    /* JADX WARN: Type inference failed for: r0v0, types: [ga, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v11, types: [android.text.Spannable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ga(java.lang.String r41, defpackage.iw4 r42, java.util.List r43, java.util.List r44, defpackage.od1 r45, defpackage.tu0 r46, boolean r47) {
        /*
            Method dump skipped, instructions count: 2267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ga.<init>(java.lang.String, iw4, java.util.List, java.util.List, od1, tu0, boolean):void");
    }

    @Override // defpackage.jm3
    public final float a() {
        tk2 tk2Var = this.i;
        float f = tk2Var.e;
        TextPaint textPaint = tk2Var.b;
        if (!Float.isNaN(f)) {
            return tk2Var.e;
        }
        BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint.getTextLocale());
        CharSequence charSequence = tk2Var.a;
        lineInstance.setText(new n50(charSequence, charSequence.length()));
        PriorityQueue priorityQueue = new PriorityQueue(10, kp0.d);
        int i = 0;
        for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
            if (priorityQueue.size() < 10) {
                priorityQueue.add(new w82(i, next, 1));
            } else {
                w82 w82Var = (w82) priorityQueue.peek();
                if (w82Var != null && w82Var.p - w82Var.o < next - i) {
                    priorityQueue.poll();
                    priorityQueue.add(new w82(i, next, 1));
                }
            }
            i = next;
        }
        float f2 = 0.0f;
        if (!priorityQueue.isEmpty()) {
            Iterator it = priorityQueue.iterator();
            if (!it.hasNext()) {
                kp.u();
                return 0.0f;
            }
            w82 w82Var2 = (w82) it.next();
            f2 = Layout.getDesiredWidth(tk2Var.b(), w82Var2.o, w82Var2.p, textPaint);
            while (it.hasNext()) {
                w82 w82Var3 = (w82) it.next();
                f2 = Math.max(f2, Layout.getDesiredWidth(tk2Var.b(), w82Var3.o, w82Var3.p, textPaint));
            }
        }
        tk2Var.e = f2;
        return f2;
    }

    @Override // defpackage.jm3
    public final boolean b() {
        ki0 ki0Var = this.j;
        if (ki0Var != null ? ki0Var.t() : false) {
            return true;
        }
        if (!this.k && w70.E(this.b)) {
            n13 n13Var = b31.a;
            n13 n13Var2 = b31.a;
            hn4 hn4Var = (hn4) n13Var2.o;
            if (hn4Var == null) {
                if (w21.d()) {
                    hn4Var = n13Var2.i();
                    n13Var2.o = hn4Var;
                } else {
                    hn4Var = pz5.a;
                }
            }
            if (((Boolean) hn4Var.getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jm3
    public final float c() {
        return this.i.c();
    }
}
