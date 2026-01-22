package defpackage;

import java.io.InputStream;
/* compiled from: PG */
/* renamed from: gwi  reason: default package */
/* loaded from: classes.dex */
public final class gwi implements ned {
    public static ecw b(gwm gwmVar, ecy ecyVar) {
        return ecr.g("conversation", ecyVar, gwmVar, new eco() { // from class: gwh
            @Override // defpackage.eco
            public final Object a(InputStream inputStream) {
                mnl mnlVar = mnl.a;
                mpt mptVar = mpt.a;
                return (mfq) mnz.parseFrom(mfq.a, inputStream, mnl.a);
            }
        });
    }

    @Override // defpackage.obt, defpackage.obs
    public final /* bridge */ /* synthetic */ Object a() {
        throw null;
    }
}
