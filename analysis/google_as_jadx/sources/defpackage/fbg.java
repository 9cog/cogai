package defpackage;

import java.util.Comparator;
/* compiled from: PG */
/* renamed from: fbg  reason: default package */
/* loaded from: classes.dex */
public final /* synthetic */ class fbg implements Comparator {
    private final /* synthetic */ int a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        if (this.a != 0) {
            int i = fbo.e;
            compare = Float.compare(((fcd) obj).b, ((fcd) obj2).b);
        } else {
            int i2 = fbo.e;
            compare = Float.compare(((fcd) obj).b, ((fcd) obj2).b);
        }
        return -compare;
    }
}
