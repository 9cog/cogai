package defpackage;
/* compiled from: PG */
/* renamed from: kwv  reason: default package */
/* loaded from: classes.dex */
public final class kwv implements kza {
    final /* synthetic */ kwl a;
    final /* synthetic */ kza b;

    public kwv(kwl kwlVar, kza kzaVar) {
        this.a = kwlVar;
        this.b = kzaVar;
    }

    @Override // defpackage.kza
    public final Object a(Object obj) {
        kwl f = kvr.f(kvr.e(), this.a);
        try {
            return this.b.a(obj);
        } finally {
        }
    }

    public final String toString() {
        return "propagating=[" + this.b + "]";
    }
}
