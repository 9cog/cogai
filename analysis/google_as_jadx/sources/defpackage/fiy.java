package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.google.android.apps.miphone.aiai.echo.settings.ui.legacy.BlockedAppMultiSelectListPreference;
import com.google.android.as.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
/* compiled from: PG */
/* renamed from: fiy  reason: default package */
/* loaded from: classes.dex */
public final class fiy extends aeg {
    private final List aC() {
        BlockedAppMultiSelectListPreference aB = aB();
        if (aB != null) {
            return aB.g;
        }
        return null;
    }

    @Override // defpackage.ac
    public final void U() {
        super.U();
        e();
    }

    @Override // defpackage.aeg, defpackage.w
    public final Dialog a(Bundle bundle) {
        WindowManager.LayoutParams layoutParams;
        Dialog a = super.a(bundle);
        Window window = a.getWindow();
        if (window != null) {
            layoutParams = window.getAttributes();
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
            Window window2 = a.getWindow();
            if (window2 != null) {
                window2.setAttributes(layoutParams);
            }
        }
        return a;
    }

    public final BlockedAppMultiSelectListPreference aB() {
        return (BlockedAppMultiSelectListPreference) aA();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.aeg
    public final void aw(View view) {
        super.aw(view);
        List aC = aC();
        if (aC == null) {
            e();
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.recycler_view_multi_select_blocked_apps);
        recyclerView.getContext();
        recyclerView.V(new LinearLayoutManager());
        Context context = recyclerView.getContext();
        ogo.d(context, "getContext(...)");
        recyclerView.U(new fit(context, obr.au(aC), new fix(aC)));
    }

    @Override // defpackage.aeg
    public final void ax(boolean z) {
        BlockedAppMultiSelectListPreference aB;
        List aC;
        if (z && (aB = aB()) != null && (aC = aC()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : aC) {
                if (((fip) obj).f) {
                    arrayList.add(obj);
                }
            }
            Set<fip> ax = obr.ax(arrayList);
            aB.f = ax;
            wr ab = aB.ab();
            if (ab != null) {
                String str = aB.q;
                ArrayList arrayList2 = new ArrayList(obr.aC(ax));
                for (fip fipVar : ax) {
                    String str2 = fipVar.b;
                    String str3 = fipVar.c;
                    int i = fipVar.d;
                    arrayList2.add(str2 + "/#" + str3 + "/#" + i);
                }
                ab.g(str, obr.ax(arrayList2));
            }
            aB.j();
        }
    }
}
