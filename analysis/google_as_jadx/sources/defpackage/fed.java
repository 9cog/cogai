package defpackage;
/* compiled from: PG */
/* renamed from: fed  reason: default package */
/* loaded from: classes.dex */
final class fed extends ogp implements oft {
    final /* synthetic */ fef a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fed(fef fefVar) {
        super(1);
        this.a = fefVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        Boolean bool = (Boolean) obj;
        this.a.a = bool.booleanValue();
        flv.a.l().v("Default work profile enabled: %b", bool);
        return ocn.a;
    }
}
