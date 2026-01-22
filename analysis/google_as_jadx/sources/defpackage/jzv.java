package defpackage;

import android.net.Uri;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: jzv  reason: default package */
/* loaded from: classes.dex */
public final class jzv extends kau {
    static final lab a = hgz.W(new jzu(0));
    public static final /* synthetic */ int b = 0;
    private final hfc c;

    public jzv(hfc hfcVar) {
        this.c = hfcVar;
    }

    @Override // defpackage.kau
    public final String a(jze jzeVar) {
        hgz.at(jzeVar);
        return "mmap";
    }

    @Override // defpackage.kau
    public final /* synthetic */ kat b(jzk jzkVar, String str, Executor executor, nzn nznVar, jze jzeVar) {
        mnl mnlVar;
        hgz.at(jzeVar);
        if (jzkVar.e) {
            mnlVar = mnl.a();
        } else {
            mnl mnlVar2 = mnl.a;
            mpt mptVar = mpt.a;
            mnlVar = mnl.a;
        }
        kax kaxVar = new kax(jzkVar.b, mnlVar);
        hgz.aa(false);
        Uri uri = jzkVar.a;
        return new jzx(str, mgb.I(uri), kaxVar, executor, nznVar, jzkVar.c, this.c);
    }
}
