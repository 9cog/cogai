package defpackage;

import java.util.Calendar;
import java.util.Date;
/* compiled from: PG */
/* renamed from: lro  reason: default package */
/* loaded from: classes.dex */
public final class lro extends lrp {
    private final lrn c;

    public lro(lpl lplVar, int i, lrn lrnVar) {
        super(lplVar, i);
        char c;
        this.c = lrnVar;
        StringBuilder sb = new StringBuilder("%");
        lplVar.f(sb);
        if (true != lplVar.d()) {
            c = 't';
        } else {
            c = 'T';
        }
        sb.append(c);
        sb.append(lrnVar.G);
    }

    @Override // defpackage.lrp
    public final void a(lrt lrtVar, Object obj) {
        char c;
        lrn lrnVar = this.c;
        if (!(obj instanceof Date) && !(obj instanceof Calendar) && !(obj instanceof Long)) {
            StringBuilder sb = lrtVar.d;
            char c2 = lrnVar.G;
            lrt.c(sb, obj, "%t" + c2);
            return;
        }
        lpl lplVar = this.b;
        StringBuilder sb2 = new StringBuilder("%");
        lplVar.f(sb2);
        if (true != lplVar.d()) {
            c = 't';
        } else {
            c = 'T';
        }
        sb2.append(c);
        sb2.append(lrnVar.G);
        lrtVar.d.append(String.format(lpr.a, sb2.toString(), obj));
    }
}
