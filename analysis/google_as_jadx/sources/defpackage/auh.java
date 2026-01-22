package defpackage;
/* compiled from: PG */
/* renamed from: auh  reason: default package */
/* loaded from: classes.dex */
public final class auh extends ofb implements ofy {
    int a;
    public /* synthetic */ Object b;
    public /* synthetic */ Object c;

    public auh(oei oeiVar) {
        super(3, oeiVar);
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [oob, java.lang.Object] */
    @Override // defpackage.oev
    public final Object b(Object obj) {
        wn wnVar;
        oeq oeqVar = oeq.a;
        int i = this.a;
        obr.k(obj);
        if (i == 0) {
            ?? r7 = this.b;
            wn[] wnVarArr = (wn[]) this.c;
            int length = wnVarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    wnVar = wnVarArr[i2];
                    if (!ogo.i(wnVar, atw.a)) {
                        break;
                    }
                    i2++;
                } else {
                    wnVar = null;
                    break;
                }
            }
            if (wnVar == null) {
                wnVar = atw.a;
            }
            this.a = 1;
            if (r7.a(wnVar, this) == oeqVar) {
                return oeqVar;
            }
        }
        return ocn.a;
    }
}
