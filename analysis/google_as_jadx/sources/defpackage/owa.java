package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: owa  reason: default package */
/* loaded from: classes.dex */
public final class owa extends oua {
    final /* synthetic */ owb d;
    final /* synthetic */ owv e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owa(String str, owb owbVar, owv owvVar) {
        super(str);
        this.d = owbVar;
        this.e = owvVar;
    }

    @Override // defpackage.oua
    public final long a() {
        long c;
        int i;
        owq[] owqVarArr;
        ogw ogwVar = new ogw();
        owv owvVar = this.e;
        owj owjVar = this.d.a;
        synchronized (owjVar.u) {
            synchronized (owjVar) {
                owv owvVar2 = owjVar.r;
                owv owvVar3 = new owv();
                owvVar3.e(owvVar2);
                owvVar3.e(owvVar);
                ogwVar.a = owvVar3;
                c = ((owv) ogwVar.a).c() - owvVar2.c();
                owqVarArr = null;
                if (c != 0) {
                    if (!owjVar.c.isEmpty()) {
                        owqVarArr = (owq[]) owjVar.c.values().toArray(new owq[0]);
                    }
                } else {
                    c = 0;
                }
                owv owvVar4 = (owv) ogwVar.a;
                ogo.e(owvVar4, "<set-?>");
                owjVar.r = owvVar4;
                owjVar.k.e(new ovx(owjVar.d + " onSettings", owjVar, ogwVar));
            }
            try {
                owjVar.u.a((owv) ogwVar.a);
            } catch (IOException e) {
                owjVar.d(e);
            }
        }
        if (owqVarArr != null) {
            for (owq owqVar : owqVarArr) {
                synchronized (owqVar) {
                    owqVar.d(c);
                }
            }
            return -1L;
        }
        return -1L;
    }
}
