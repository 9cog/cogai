package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
/* compiled from: PG */
/* renamed from: nlr  reason: default package */
/* loaded from: classes.dex */
public final class nlr implements maa {
    final /* synthetic */ String a;
    final /* synthetic */ man b;
    final /* synthetic */ nls c;

    public nlr(nls nlsVar, String str, man manVar) {
        this.a = str;
        this.b = manVar;
        this.c = nlsVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ((ConcurrentHashMap) this.c.b).remove(this.a, this.b);
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        nkf nkfVar = (nkf) obj;
    }
}
