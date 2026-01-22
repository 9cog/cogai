package defpackage;

import android.net.Uri;
import java.io.IOException;
/* compiled from: PG */
/* renamed from: kae  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class kae implements lzc {
    public final /* synthetic */ kal a;
    private final /* synthetic */ int b;

    public /* synthetic */ kae(kal kalVar, int i) {
        this.b = i;
        this.a = kalVar;
    }

    @Override // defpackage.lzc
    public final man a(Object obj) {
        man manVar;
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    kal kalVar = this.a;
                    synchronized (kalVar.d) {
                        manVar = kalVar.e;
                    }
                    return manVar;
                }
                Uri uri = (Uri) obj;
                Uri y = hfc.y(uri, ".bak");
                kal kalVar2 = this.a;
                try {
                    if (kalVar2.f.o(y)) {
                        kalVar2.f.n(y, uri);
                    }
                    return mai.a;
                } catch (IOException e) {
                    return mgb.H(e);
                }
            }
            kal kalVar3 = this.a;
            kalVar3.c((Uri) mgb.P(kalVar3.a), obj);
            return mai.a;
        }
        Void r3 = (Void) obj;
        kal kalVar4 = this.a;
        return mgb.I(kalVar4.b((Uri) mgb.P(kalVar4.a)));
    }
}
