package com.google.android.libraries.surveys.internal.view;

import android.app.Dialog;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class SystemInfoDialogFragment extends w {
    @Override // defpackage.w
    public final Dialog a(Bundle bundle) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(C(), (int) R.style.SurveyTheme);
        View inflate = ((LayoutInflater) contextThemeWrapper.getSystemService("layout_inflater")).inflate(R.layout.survey_system_info_dialog, (ViewGroup) null);
        inflate.getContext().setTheme(R.style.SurveyAlertDialogCustomViewTheme);
        ct q = kgj.q(contextThemeWrapper);
        q.k(inflate);
        final cu b = q.b();
        inflate.findViewById(R.id.survey_system_info_dialog_ok_button).setOnClickListener(new View.OnClickListener() { // from class: kfw
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                cu.this.cancel();
            }
        });
        Bundle bundle2 = this.l;
        String string = bundle2.getString("EXTRA_ACCOUNT_NAME");
        Bundle bundle3 = bundle2.getBundle("EXTRA_PSD_BUNDLE");
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.survey_system_info_dialog_list_items);
        recyclerView.V(new LinearLayoutManager());
        kfz kfzVar = new kfz();
        recyclerView.U(kfzVar);
        recyclerView.ar(new kfx(this, inflate));
        kfzVar.f(kgj.l(contextThemeWrapper, string, bundle3));
        return b;
    }
}
