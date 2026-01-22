package defpackage;

import android.net.Uri;
import java.util.concurrent.Executor;
/* compiled from: PG */
/* renamed from: kaj  reason: default package */
/* loaded from: classes.dex */
public final class kaj extends kau {
    public static final kau a = new kaj();

    private kaj() {
    }

    @Override // defpackage.kau
    public final String a(jze jzeVar) {
        hgz.at(jzeVar);
        return "singleproc";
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
        Uri uri = jzkVar.a;
        return new kal(str, mgb.I(uri), kaxVar, executor, nznVar, jzkVar.c);
    }
}
