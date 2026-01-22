package defpackage;

import java.io.IOException;
import java.util.List;
/* compiled from: PG */
/* renamed from: owe  reason: default package */
/* loaded from: classes.dex */
public final class owe extends oua {
    final /* synthetic */ owj d;
    final /* synthetic */ int e;
    final /* synthetic */ List f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owe(String str, owj owjVar, int i, List list) {
        super(str);
        this.d = owjVar;
        this.e = i;
        this.f = list;
    }

    @Override // defpackage.oua
    public final long a() {
        ogo.e(this.f, "requestHeaders");
        try {
            this.d.u.h(this.e, ovo.i);
            synchronized (this.d) {
                this.d.w.remove(Integer.valueOf(this.e));
            }
            return -1L;
        } catch (IOException unused) {
            return -1L;
        }
    }
}
