package defpackage;

import java.io.IOException;
/* compiled from: PG */
/* renamed from: owc  reason: default package */
/* loaded from: classes.dex */
public final class owc extends oua {
    final /* synthetic */ owj d;
    final /* synthetic */ int e;
    final /* synthetic */ oyj f;
    final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public owc(String str, owj owjVar, int i, oyj oyjVar, int i2) {
        super(str);
        this.d = owjVar;
        this.e = i;
        this.f = oyjVar;
        this.g = i2;
    }

    @Override // defpackage.oua
    public final long a() {
        try {
            this.f.y(this.g);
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
