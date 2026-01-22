package defpackage;
/* compiled from: PG */
/* renamed from: hxb  reason: default package */
/* loaded from: classes.dex */
final class hxb implements maa {
    final /* synthetic */ boolean a;
    final /* synthetic */ String b;
    final /* synthetic */ hxj c;

    public hxb(hxj hxjVar, boolean z, String str) {
        this.a = z;
        this.b = str;
        this.c = hxjVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        if (this.a) {
            hxj hxjVar = this.c;
            ((igx) hxjVar.f.b()).i(this.b);
        }
    }

    @Override // defpackage.maa
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        hug hugVar = (hug) obj;
    }
}
