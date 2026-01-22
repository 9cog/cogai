package defpackage;

import java.io.IOException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: hzs  reason: default package */
/* loaded from: classes.dex */
public final class hzs implements maa {
    final /* synthetic */ hvj a;
    final /* synthetic */ hzv b;

    public hzs(hzv hzvVar, hvj hvjVar) {
        this.a = hvjVar;
        this.b = hzvVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        int i = iey.a;
        try {
            hzv hzvVar = this.b;
            hjl.y(hzvVar.a, hzvVar.f, this.a, hzvVar.j);
        } catch (IOException unused) {
        }
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r1 = (Void) obj;
    }
}
