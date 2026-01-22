package defpackage;
/* compiled from: PG */
/* renamed from: huc  reason: default package */
/* loaded from: classes.dex */
public final class huc extends lyo {
    Object a;

    public huc(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.lyo
    public final String a() {
        Object obj = this.a;
        if (obj == null) {
            return "";
        }
        return obj.toString();
    }

    @Override // defpackage.lyo
    protected final void b() {
        this.a = null;
    }

    @Override // defpackage.lyo
    public final boolean d(Object obj) {
        return super.d(obj);
    }
}
