package androidx.core.location;

import android.location.Location;
import java.util.List;
/* loaded from: classes.dex */
public final /* synthetic */ class k {
    public static void a(l lVar, int i10) {
    }

    public static void b(l lVar, List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            lVar.onLocationChanged((Location) list.get(i10));
        }
    }
}
