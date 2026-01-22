package defpackage;

import java.util.concurrent.Callable;
/* compiled from: PG */
/* renamed from: afm  reason: default package */
/* loaded from: classes.dex */
public final class afm extends ogp implements oft {
    final /* synthetic */ Callable a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afm(Callable callable) {
        super(1);
        this.a = callable;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ogo.e((bdx) obj, "it");
        return ((axb) this.a).call();
    }
}
