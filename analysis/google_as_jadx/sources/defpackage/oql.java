package defpackage;
/* compiled from: PG */
/* renamed from: oql  reason: default package */
/* loaded from: classes.dex */
public final class oql implements maa {
    final /* synthetic */ ojt a;

    public oql(ojt ojtVar) {
        this.a = ojtVar;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        Object j;
        try {
            j = Boolean.valueOf(this.a.c(th));
        } catch (Throwable th2) {
            j = obr.j(th2);
        }
        Throwable a = ocd.a(j);
        if (a != null) {
            ogy.Y(oep.a, a);
        }
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        Object j;
        try {
            j = Boolean.valueOf(this.a.O(obj));
        } catch (Throwable th) {
            j = obr.j(th);
        }
        Throwable a = ocd.a(j);
        if (a != null) {
            ogy.Y(oep.a, a);
        }
    }
}
