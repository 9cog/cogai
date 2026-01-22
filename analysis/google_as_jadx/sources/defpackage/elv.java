package defpackage;

import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: elv  reason: default package */
/* loaded from: classes.dex */
public final class elv extends elw {
    private final Set c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public elv(int i, String str, Set set) {
        super(i, str);
        ogo.e(str, "key");
        this.c = set;
    }

    @Override // defpackage.elw
    public final /* synthetic */ Object b() {
        return this.c;
    }

    @Override // defpackage.elw
    public final void c(eln elnVar) {
        List list;
        ogo.e(elnVar, "callback");
        Set set = this.c;
        if (set != null) {
            list = obr.as(set);
        } else {
            list = null;
        }
        elnVar.j(this.a, this.b, list);
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.elw
    public final elw d(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        String str = this.b;
        ogo.e(str, "key");
        int i = this.a;
        ekh ekhVar = (ekh) ftcVar.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekj)) {
                ekhVar = null;
            }
            ekj ekjVar = (ekj) ekhVar;
            if (ekjVar != null) {
                Set j = ekjVar.j(str, this.c);
                return new elv(this.a, this.b, j);
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekj.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map, java.lang.Object] */
    @Override // defpackage.elw
    public final void e(ftc ftcVar) {
        ogo.e(ftcVar, "manager");
        String str = this.b;
        ogo.e(str, "key");
        int i = this.a;
        ekh ekhVar = (ekh) ftcVar.a.get(Integer.valueOf(i));
        if (ekhVar != null) {
            if (true != (ekhVar instanceof ekj)) {
                ekhVar = null;
            }
            ekj ekjVar = (ekj) ekhVar;
            if (ekjVar != null) {
                ekjVar.l(str, this.c);
                return;
            }
            int i2 = ogx.a;
            ogj ogjVar = new ogj(ekj.class);
            throw new IllegalArgumentException("Delegate registered with id: " + i + " is does not implement " + ogjVar);
        }
        throw new IllegalArgumentException(a.ak(i, "No delegate registered with id: "));
    }
}
