package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: ovy  reason: default package */
/* loaded from: classes.dex */
public final class ovy extends oua {
    final /* synthetic */ owj d;
    final /* synthetic */ owq e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ovy(String str, owj owjVar, owq owqVar) {
        super(str);
        this.d = owjVar;
        this.e = owqVar;
    }

    @Override // defpackage.oua
    public final long a() {
        try {
            this.d.b.f(this.e);
            return -1L;
        } catch (IOException e) {
            oxc.b.l("Http2Connection.Listener failure for ".concat(String.valueOf(this.d.d)), 4, e);
            try {
                this.e.g(ovo.b, e);
                return -1L;
            } catch (IOException unused) {
                return -1L;
            }
        }
    }
}
