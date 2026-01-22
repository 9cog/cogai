package defpackage;

import android.os.Trace;
/* compiled from: PG */
/* renamed from: asx  reason: default package */
/* loaded from: classes.dex */
public final class asx extends ogp implements oft {
    final /* synthetic */ aps a;
    final /* synthetic */ boolean b;
    final /* synthetic */ String c;
    final /* synthetic */ icw d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asx(aps apsVar, boolean z, String str, icw icwVar) {
        super(1);
        this.a = apsVar;
        this.b = z;
        this.c = str;
        this.d = icwVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        String str;
        Throwable th = (Throwable) obj;
        if (th instanceof asm) {
            this.a.e(((asm) th).a);
        }
        if (this.b && (str = this.c) != null) {
            int hashCode = ((awp) this.d.g).hashCode();
            String n = wr.n(str);
            ogo.e(n, "methodName");
            Trace.endAsyncSection(n, hashCode);
        }
        return ocn.a;
    }
}
