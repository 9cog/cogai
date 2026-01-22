package defpackage;
/* compiled from: PG */
/* renamed from: ool  reason: default package */
/* loaded from: classes.dex */
public final class ool implements oob {
    final /* synthetic */ oob a;
    final /* synthetic */ ogw b;

    public ool(oob oobVar, ogw ogwVar) {
        this.a = oobVar;
        this.b = ogwVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object, ocn] */
    @Override // defpackage.oob
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, oei oeiVar) {
        ook ookVar;
        int i;
        try {
            if (oeiVar instanceof ook) {
                ookVar = (ook) oeiVar;
                int i2 = ookVar.c;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    ookVar.c = i2 - Integer.MIN_VALUE;
                    Object obj2 = ookVar.a;
                    oeq oeqVar = oeq.a;
                    i = ookVar.c;
                    if (i == 0) {
                        if (i == 1) {
                            ool oolVar = ookVar.d;
                            obr.k(obj2);
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } else {
                        obr.k(obj2);
                        oob oobVar = this.a;
                        ookVar.d = this;
                        ookVar.c = 1;
                        if (oobVar.a(obj, ookVar) == oeqVar) {
                            return oeqVar;
                        }
                    }
                    this = ocn.a;
                    return this;
                }
            }
            if (i == 0) {
            }
            this = ocn.a;
            return this;
        } catch (Throwable th) {
            this.b.a = th;
            throw th;
        }
        ookVar = new ook(this, oeiVar);
        Object obj22 = ookVar.a;
        oeq oeqVar2 = oeq.a;
        i = ookVar.c;
    }
}
