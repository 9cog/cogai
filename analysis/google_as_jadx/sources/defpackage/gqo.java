package defpackage;

import java.util.concurrent.atomic.AtomicReference;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gqo  reason: default package */
/* loaded from: classes.dex */
public final class gqo implements maa {
    final /* synthetic */ lgq a;
    final /* synthetic */ int b;
    final /* synthetic */ String c;
    final /* synthetic */ boolean d;
    final /* synthetic */ String e;
    final /* synthetic */ AtomicReference f;
    final /* synthetic */ int g;
    final /* synthetic */ String h;
    final /* synthetic */ gqh i;
    final /* synthetic */ gqp j;

    public gqo(gqp gqpVar, lgq lgqVar, int i, String str, boolean z, String str2, AtomicReference atomicReference, int i2, String str3, gqh gqhVar) {
        this.a = lgqVar;
        this.b = i;
        this.c = str;
        this.d = z;
        this.e = str2;
        this.f = atomicReference;
        this.g = i2;
        this.h = str3;
        this.i = gqhVar;
        this.j = gqpVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        loq h;
        int size = (this.a.size() - this.b) - 1;
        if (size > 0) {
            h = gqp.a.f();
        } else {
            h = gqp.a.h();
        }
        ((lpe) ((lpe) ((lpe) h).i(th)).j("com/google/android/apps/miphone/aiai/textclassifier/model/tclib/impl/TcLibModelManagerImpl$2", "onFailure", 355, "TcLibModelManagerImpl.java")).E("[TcLibModelManagerImpl]: downloadNewModelRecursively: Attempt to download PackSet failed from: %s. Has %s more attempts.", this.c, size);
        if (size == 0 && this.d) {
            this.j.d(this.e, this.f);
        } else {
            this.j.c(this.a, this.b + 1, this.g, this.h, this.f, this.e, this.d, this.i);
        }
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        Void r1 = (Void) obj;
    }
}
