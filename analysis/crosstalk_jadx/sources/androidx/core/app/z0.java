package androidx.core.app;

import android.os.Bundle;
import androidx.core.app.w;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class z0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f3296a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private static final Object f3297b = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Bundle a(w.a aVar) {
        Bundle bundle = new Bundle();
        IconCompat d10 = aVar.d();
        bundle.putInt("icon", d10 != null ? d10.k() : 0);
        bundle.putCharSequence("title", aVar.h());
        bundle.putParcelable("actionIntent", aVar.a());
        Bundle bundle2 = aVar.c() != null ? new Bundle(aVar.c()) : new Bundle();
        bundle2.putBoolean("android.support.allowGeneratedReplies", aVar.b());
        bundle.putBundle("extras", bundle2);
        bundle.putParcelableArray("remoteInputs", c(aVar.e()));
        bundle.putBoolean("showsUserInterface", aVar.g());
        bundle.putInt("semanticAction", aVar.f());
        return bundle;
    }

    private static Bundle b(q1 q1Var) {
        Bundle bundle = new Bundle();
        bundle.putString("resultKey", q1Var.i());
        bundle.putCharSequence("label", q1Var.h());
        bundle.putCharSequenceArray("choices", q1Var.e());
        bundle.putBoolean("allowFreeFormInput", q1Var.c());
        bundle.putBundle("extras", q1Var.g());
        Set<String> d10 = q1Var.d();
        if (d10 != null && !d10.isEmpty()) {
            ArrayList<String> arrayList = new ArrayList<>(d10.size());
            for (String str : d10) {
                arrayList.add(str);
            }
            bundle.putStringArrayList("allowedDataTypes", arrayList);
        }
        return bundle;
    }

    private static Bundle[] c(q1[] q1VarArr) {
        if (q1VarArr == null) {
            return null;
        }
        Bundle[] bundleArr = new Bundle[q1VarArr.length];
        for (int i10 = 0; i10 < q1VarArr.length; i10++) {
            bundleArr[i10] = b(q1VarArr[i10]);
        }
        return bundleArr;
    }
}
