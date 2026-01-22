package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: ajb  reason: default package */
/* loaded from: classes.dex */
public final class ajb implements aje {
    public final Set a = new LinkedHashSet();

    public ajb(chy chyVar) {
        chyVar.c("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.aje
    public final Bundle a() {
        ArrayList<String> arrayList;
        Bundle z = wl.z((ocb[]) Arrays.copyOf(new ocb[0], 0));
        ajh.a(z);
        List as = obr.as(this.a);
        if (as instanceof ArrayList) {
            arrayList = (ArrayList) as;
        } else {
            ogo.c(as, "null cannot be cast to non-null type kotlin.collections.Collection<T of androidx.savedstate.SavedStateWriterKt__SavedStateWriter_androidKt.toArrayListUnsafe>");
            arrayList = new ArrayList<>(as);
        }
        z.putStringArrayList("classes_to_restore", arrayList);
        return z;
    }
}
