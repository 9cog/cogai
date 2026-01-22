package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: owi  reason: default package */
/* loaded from: classes.dex */
public final class owi extends oua {
    final /* synthetic */ owj d;
    final /* synthetic */ int e;
    final /* synthetic */ long f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owi(String str, owj owjVar, int i, long j) {
        super(str);
        this.d = owjVar;
        this.e = i;
        this.f = j;
    }

    @Override // defpackage.oua
    public final long a() {
        try {
            this.d.u.j(this.e, this.f);
            return -1L;
        } catch (IOException e) {
            this.d.d(e);
            return -1L;
        }
    }
}
