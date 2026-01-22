package defpackage;

import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: lxs  reason: default package */
/* loaded from: classes.dex */
public final class lxs implements Comparable {
    public final Object a;
    public final int b;
    public final List c = new ArrayList();
    public int d;

    public lxs(Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Integer.compare(this.b, ((lxs) obj).b);
    }
}
