package defpackage;

import android.net.Uri;
import java.io.OutputStream;
import java.util.List;
/* compiled from: PG */
/* renamed from: jyw  reason: default package */
/* loaded from: classes.dex */
public final class jyw implements jxh {
    public nfq[] a;

    /* JADX WARN: Type inference failed for: r1v0, types: [jyx, java.lang.Object] */
    @Override // defpackage.jxh
    public final /* bridge */ /* synthetic */ Object a(mby mbyVar) {
        List a = mbyVar.a(mbyVar.e.h((Uri) mbyVar.f));
        nfq[] nfqVarArr = this.a;
        if (nfqVarArr != null) {
            nfqVarArr[0].i(a);
        }
        return (OutputStream) a.get(0);
    }
}
