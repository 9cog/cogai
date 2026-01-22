package defpackage;
/* compiled from: PG */
/* renamed from: glu  reason: default package */
/* loaded from: classes.dex */
public final class glu implements acg {
    private final mar a;
    private final oan b;

    public glu(oan oanVar, mar marVar) {
        this.b = oanVar;
        this.a = marVar;
    }

    @Override // defpackage.acg
    public final ace a(Class cls) {
        ace aceVar;
        if (cls.isAssignableFrom(glx.class) && (aceVar = (ace) cls.cast(new glx(this.b, this.a))) != null) {
            return aceVar;
        }
        throw new IllegalArgumentException("Unknown model class: ".concat(String.valueOf(String.valueOf(cls))));
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace b(Class cls, aco acoVar) {
        return wo.g(this, cls);
    }

    @Override // defpackage.acg
    public final /* synthetic */ ace c(ohn ohnVar, aco acoVar) {
        return wo.e(this, ohnVar, acoVar);
    }
}
