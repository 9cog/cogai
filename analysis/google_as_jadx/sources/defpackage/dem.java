package defpackage;

import java.util.List;
/* compiled from: PG */
/* renamed from: dem  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class dem implements kza {
    public final /* synthetic */ deo a;
    private final /* synthetic */ int b;

    public /* synthetic */ dem(deo deoVar, int i) {
        this.b = i;
        this.a = deoVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        if (this.b != 0) {
            List list = (List) obj;
            this.a.b.d();
            return null;
        }
        Boolean bool = (Boolean) obj;
        this.a.l.set(false);
        return null;
    }
}
