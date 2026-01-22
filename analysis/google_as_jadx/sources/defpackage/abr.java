package defpackage;
/* compiled from: PG */
/* renamed from: abr  reason: default package */
/* loaded from: classes.dex */
public final class abr extends abl {
    private final String j;
    private final abs k;

    public abr(abs absVar, String str) {
        this.j = str;
        this.k = absVar;
    }

    @Override // defpackage.abl, defpackage.abk
    public final void h(Object obj) {
        abs absVar = this.k;
        if (absVar != null) {
            ((osh) absVar.b).n(this.j, obj);
        }
        super.h(obj);
    }

    public abr(abs absVar, String str, Object obj) {
        super(obj);
        this.j = str;
        this.k = absVar;
    }
}
