package defpackage;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.google.android.as.R;
import com.google.android.libraries.surveys.internal.view.PlatformSystemInfoDialogFragment;
/* compiled from: PG */
/* renamed from: kdv  reason: default package */
/* loaded from: classes.dex */
public final class kdv extends kr {
    final /* synthetic */ View a;
    final /* synthetic */ PlatformSystemInfoDialogFragment b;

    public kdv(PlatformSystemInfoDialogFragment platformSystemInfoDialogFragment, View view) {
        this.a = view;
        this.b = platformSystemInfoDialogFragment;
    }

    @Override // defpackage.kr
    public final void c(RecyclerView recyclerView) {
        int i;
        if (!recyclerView.canScrollVertically(-1)) {
            this.a.findViewById(R.id.survey_system_info_dialog_title).setElevation(0.0f);
        } else {
            this.a.findViewById(R.id.survey_system_info_dialog_title).setElevation(this.b.getResources().getDimensionPixelSize(R.dimen.survey_system_info_dialog_title_elevation));
        }
        boolean canScrollVertically = recyclerView.canScrollVertically(1);
        View findViewById = this.a.findViewById(R.id.survey_system_info_dialog_section_divider);
        if (true != canScrollVertically) {
            i = 8;
        } else {
            i = 0;
        }
        findViewById.setVisibility(i);
    }
}
