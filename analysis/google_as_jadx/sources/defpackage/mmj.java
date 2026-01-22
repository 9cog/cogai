package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: mmj  reason: default package */
/* loaded from: classes.dex */
public abstract class mmj implements mpr {
    private static final mnl a;

    static {
        mnl mnlVar = mnl.a;
        mpt mptVar = mpt.a;
        a = mnl.a;
    }

    private static final void k(mpk mpkVar) {
        if (mpkVar != null && !mpkVar.isInitialized()) {
            throw ((mmh) mpkVar).newUninitializedMessageException().a();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [mpk, java.lang.Object] */
    @Override // defpackage.mpr
    /* renamed from: a */
    public final mpk g(InputStream inputStream, mnl mnlVar) {
        mnc H = mnc.H(inputStream);
        ?? j = j(H, mnlVar);
        H.z(0);
        k(j);
        return j;
    }

    @Override // defpackage.mpr
    /* renamed from: b */
    public final mpk i(byte[] bArr, int i, int i2, mnl mnlVar) {
        mpk c = c(bArr, i, i2, mnlVar);
        k(c);
        return c;
    }

    public mpk c(byte[] bArr, int i, int i2, mnl mnlVar) {
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [mpk, java.lang.Object] */
    @Override // defpackage.mpr
    public final /* bridge */ /* synthetic */ Object d(mmy mmyVar) {
        mnl mnlVar = a;
        mnc k = mmyVar.k();
        ?? j = j(k, mnlVar);
        k.z(0);
        k(j);
        return j;
    }

    @Override // defpackage.mpr
    public final /* bridge */ /* synthetic */ Object e(InputStream inputStream) {
        return g(inputStream, a);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [mpk, java.lang.Object] */
    @Override // defpackage.mpr
    public final /* bridge */ /* synthetic */ Object f(mnc mncVar, mnl mnlVar) {
        ?? j = j(mncVar, mnlVar);
        k(j);
        return j;
    }

    @Override // defpackage.mpr
    public final /* bridge */ /* synthetic */ Object h(byte[] bArr, mnl mnlVar) {
        return i(bArr, 0, bArr.length, mnlVar);
    }
}
