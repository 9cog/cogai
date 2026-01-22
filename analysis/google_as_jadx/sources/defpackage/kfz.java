package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.as.R;
import java.util.List;
/* compiled from: PG */
/* renamed from: kfz  reason: default package */
/* loaded from: classes.dex */
public final class kfz extends kp {
    private List d;

    @Override // defpackage.kp
    public final int b() {
        List list = this.d;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ lk e(ViewGroup viewGroup, int i) {
        return new kfy(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.survey_system_info_item, viewGroup, false));
    }

    public final void f(List list) {
        this.d = list;
        o();
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ void h(lk lkVar, int i) {
        kfy kfyVar = (kfy) lkVar;
        vq vqVar = (vq) this.d.get(i);
        ((TextView) kfyVar.s.findViewById(R.id.survey_system_info_item_key)).setText((CharSequence) vqVar.a);
        ((TextView) kfyVar.s.findViewById(R.id.survey_system_info_item_value)).setText((CharSequence) vqVar.b);
    }
}
