package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: owh  reason: default package */
/* loaded from: classes.dex */
public final class owh extends oua {
    final /* synthetic */ owj d;
    final /* synthetic */ int e;
    final /* synthetic */ ovo f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owh(String str, owj owjVar, int i, ovo ovoVar) {
        super(str);
        this.d = owjVar;
        this.e = i;
        this.f = ovoVar;
    }

    @Override // defpackage.oua
    public final long a() {
        try {
            this.d.j(this.e, this.f);
            return -1L;
        } catch (IOException e) {
            this.d.d(e);
            return -1L;
        }
    }
}
