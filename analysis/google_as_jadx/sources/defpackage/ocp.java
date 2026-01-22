package defpackage;
/* compiled from: PG */
/* renamed from: ocp  reason: default package */
/* loaded from: classes.dex */
final class ocp extends ogp implements oft {
    final /* synthetic */ ocq a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ocp(ocq ocqVar) {
        super(1);
        this.a = ocqVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        if (obj == this.a) {
            return "(this Collection)";
        }
        return String.valueOf(obj);
    }
}
