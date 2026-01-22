package defpackage;
/* compiled from: PG */
/* renamed from: avn  reason: default package */
/* loaded from: classes.dex */
public final class avn implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ avp b;

    public avn(avp avpVar, String str) {
        this.b = avpVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        arh arhVar = this.b.b.f;
        Object obj2 = arhVar.f;
        String str = this.a;
        synchronized (obj2) {
            icw e = arhVar.e(str);
            if (e != null) {
                obj = e.g;
            } else {
                obj = null;
            }
        }
        if (obj != null && ((awp) obj).c()) {
            synchronized (this.b.c) {
                this.b.f.put(wn.P((awp) obj), obj);
                avp avpVar = this.b;
                this.b.g.put(wn.P((awp) obj), aul.a(avpVar.j, (awp) obj, (okd) avpVar.i.c, avpVar));
            }
        }
    }
}
