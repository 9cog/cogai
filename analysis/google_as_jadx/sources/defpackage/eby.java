package defpackage;
/* compiled from: PG */
/* renamed from: eby  reason: default package */
/* loaded from: classes.dex */
public final class eby implements maa {
    final /* synthetic */ lph a;
    final /* synthetic */ String b;

    public eby(lph lphVar, String str) {
        this.a = lphVar;
        this.b = str;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        ogo.e(th, "t");
        lph lphVar = this.a;
        ogo.e(lphVar, "<this>");
        ogo.e(th, "error");
        ((lpe) lphVar.h()).G("%s data transported failed due to %s", this.b, th);
    }

    @Override // defpackage.maa
    public final void b(Object obj) {
        lph lphVar = this.a;
        ogo.e(lphVar, "<this>");
        lphVar.m().v("%s data transported successfully.", this.b);
    }
}
