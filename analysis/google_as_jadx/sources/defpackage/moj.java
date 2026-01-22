package defpackage;
/* compiled from: PG */
/* renamed from: moj  reason: default package */
/* loaded from: classes.dex */
public final class moj {
    final /* synthetic */ moc a;
    final /* synthetic */ mob b;

    public moj(moc mocVar, mob mobVar) {
        this.a = mocVar;
        this.b = mobVar;
    }

    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        mob a = this.a.a(((Integer) obj).intValue());
        if (a == null) {
            return this.b;
        }
        return a;
    }
}
