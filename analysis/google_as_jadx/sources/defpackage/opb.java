package defpackage;
/* compiled from: PG */
/* renamed from: opb  reason: default package */
/* loaded from: classes.dex */
public final class opb extends opm {
    public long a = -1;
    public oei b;

    @Override // defpackage.opm
    public final /* bridge */ /* synthetic */ boolean a(Object obj) {
        ooz oozVar = (ooz) obj;
        if (this.a >= 0) {
            return false;
        }
        long j = oozVar.b;
        if (j < oozVar.c) {
            oozVar.c = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.opm
    public final /* bridge */ /* synthetic */ oei[] b(Object obj) {
        boolean z = okk.a;
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((ooz) obj).g(j);
    }
}
