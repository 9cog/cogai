package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.google.android.as.R;
import java.util.List;
/* compiled from: PG */
/* renamed from: fit  reason: default package */
/* loaded from: classes.dex */
public final class fit extends kp {
    public final ofx d;
    private final Context e;
    private final List f;

    public fit(Context context, List list, ofx ofxVar) {
        ogo.e(context, "context");
        this.e = context;
        this.f = list;
        this.d = ofxVar;
    }

    @Override // defpackage.kp
    public final int b() {
        return this.f.size();
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ lk e(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(this.e).inflate(R.layout.row_type_custom_switch_preference, viewGroup, false);
        ogo.d(inflate, "inflate(...)");
        return new fis(inflate);
    }

    @Override // defpackage.kp
    public final /* bridge */ /* synthetic */ void h(lk lkVar, int i) {
        final fis fisVar = (fis) lkVar;
        ogo.e(fisVar, "holder");
        fip fipVar = (fip) this.f.get(fisVar.b());
        fisVar.s.setText(fipVar.a);
        fisVar.t.setImageDrawable(fipVar.e);
        fisVar.u.setChecked(fipVar.f);
        fisVar.u.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: fiq
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                fit.this.d.a(Integer.valueOf(fisVar.b()), Boolean.valueOf(z));
            }
        });
        fisVar.a.setOnClickListener(new View.OnClickListener() { // from class: fir
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                fis.this.u.toggle();
            }
        });
    }
}
