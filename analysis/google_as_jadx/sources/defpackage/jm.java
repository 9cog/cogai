package defpackage;

import android.support.v7.widget.RecyclerView;
import java.util.Comparator;
/* compiled from: PG */
/* renamed from: jm  reason: default package */
/* loaded from: classes.dex */
final class jm implements Comparator {
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        jo joVar = (jo) obj;
        jo joVar2 = (jo) obj2;
        RecyclerView recyclerView = joVar.d;
        if (recyclerView != null) {
            z = false;
        } else {
            z = true;
        }
        if (joVar2.d != null) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z != z2) {
            if (recyclerView == null) {
                return 1;
            }
            return -1;
        }
        boolean z3 = joVar.a;
        if (z3 != joVar2.a) {
            if (!z3) {
                return 1;
            }
            return -1;
        }
        int i = joVar2.b - joVar.b;
        if (i == 0) {
            int i2 = joVar.c - joVar2.c;
            if (i2 == 0) {
                return 0;
            }
            return i2;
        }
        return i;
    }
}
