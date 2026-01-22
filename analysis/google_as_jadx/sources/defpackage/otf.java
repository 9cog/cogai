package defpackage;

import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: otf  reason: default package */
/* loaded from: classes.dex */
public final class otf extends ogp implements ofi {
    final /* synthetic */ ofi a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public otf(ofi ofiVar) {
        super(0);
        this.a = ofiVar;
    }

    @Override // defpackage.ofi
    /* renamed from: b */
    public final List a() {
        try {
            return (List) this.a.a();
        } catch (SSLPeerUnverifiedException unused) {
            return odc.a;
        }
    }
}
