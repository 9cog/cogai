package defpackage;
/* compiled from: PG */
/* renamed from: fug  reason: default package */
/* loaded from: classes.dex */
final class fug implements Comparable {
    public int a;
    public int b;
    public float c;

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Integer.compare(this.b, ((fug) obj).b);
    }
}
