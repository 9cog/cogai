package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: ekr  reason: default package */
/* loaded from: classes.dex */
final class ekr implements maa {
    final /* synthetic */ mbc a;
    final /* synthetic */ ekt b;

    public ekr(ekt ektVar, mbc mbcVar) {
        this.a = mbcVar;
        this.b = ektVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        this.b.c(th);
        this.a.d(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001f  */
    @Override // defpackage.maa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        List<Boolean> list = (List) obj;
        if (list == null) {
            this.b.c(null);
            this.a.d(false);
            return;
        }
        for (Boolean bool : list) {
            if (bool == null || !bool.booleanValue()) {
                this.b.c(null);
                this.a.d(false);
                break;
            }
            while (r4.hasNext()) {
            }
        }
        this.a.d(true);
    }
}
