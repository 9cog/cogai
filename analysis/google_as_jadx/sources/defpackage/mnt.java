package defpackage;
/* compiled from: PG */
/* renamed from: mnt  reason: default package */
/* loaded from: classes.dex */
public final class mnt extends mmj {
    private final mnz a;

    public mnt(mnz mnzVar) {
        this.a = mnzVar;
    }

    @Override // defpackage.mmj
    public final /* bridge */ /* synthetic */ mpk c(byte[] bArr, int i, int i2, mnl mnlVar) {
        mnz parsePartialFrom;
        parsePartialFrom = mnz.parsePartialFrom(this.a, bArr, i, i2, mnlVar);
        return parsePartialFrom;
    }

    @Override // defpackage.mpr
    public final /* bridge */ /* synthetic */ Object j(mnc mncVar, mnl mnlVar) {
        return mnz.parsePartialFrom(this.a, mncVar, mnlVar);
    }
}
