package defpackage;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: qr  reason: default package */
/* loaded from: classes.dex */
public final class qr extends qn {
    final /* synthetic */ qs d;

    public qr(qs qsVar) {
        this.d = qsVar;
    }

    @Override // defpackage.qn
    protected final String b() {
        qo qoVar = (qo) this.d.a.get();
        if (qoVar == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + qoVar.a + "]";
    }
}
