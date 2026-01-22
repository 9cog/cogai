package defpackage;

import android.content.Context;
/* compiled from: PG */
/* renamed from: dbw  reason: default package */
/* loaded from: classes.dex */
public final class dbw implements acg {
    private final Context a;
    private final mar b;
    private final clx c;
    private final dgk d;
    private final dgn e;
    private final nzn f;

    public dbw(Context context, mar marVar, clx clxVar, dgk dgkVar, bdy bdyVar, nzn nznVar) {
        this.a = context;
        this.b = marVar;
        this.c = clxVar;
        this.d = dgkVar;
        this.e = bdyVar.i(dgkVar);
        this.f = nznVar;
    }

    @Override // defpackage.acg
    public final ace a(Class cls) {
        ace aceVar;
        if (cls.isAssignableFrom(dbv.class) && (aceVar = (ace) cls.cast(new dbv(this.a, this.b, this.c, this.d, this.e, this.f))) != null) {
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
