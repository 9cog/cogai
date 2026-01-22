package defpackage;

import android.view.View;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: th  reason: default package */
/* loaded from: classes.dex */
public final class th implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int i = wt.a;
        float b = wn.b((View) obj);
        float b2 = wn.b((View) obj2);
        if (b > b2) {
            return -1;
        }
        if (b < b2) {
            return 1;
        }
        return 0;
    }
}
