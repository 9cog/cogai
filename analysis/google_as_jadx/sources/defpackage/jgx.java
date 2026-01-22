package defpackage;
/* compiled from: PG */
/* renamed from: jgx  reason: default package */
/* loaded from: classes.dex */
public final class jgx {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public final ipk a() {
        boolean z;
        Object obj = this.f;
        Object obj2 = this.d;
        boolean z2 = true;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        if (obj2 == null) {
            z2 = false;
        }
        hgz.an(z ^ z2, "One of metadata or metadata table must set, but not both at the same time");
        return new ipk(this);
    }
}
