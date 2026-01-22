package defpackage;

import android.view.View;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dmi  reason: default package */
/* loaded from: classes.dex */
public final class dmi extends lk {
    protected final cji s;
    public final View t;
    public final View u;
    public final TextView v;
    public final TextView w;

    public dmi(View view, cji cjiVar) {
        super(view);
        this.s = cjiVar;
        this.t = view.findViewById(R.id.active_language_indicator);
        this.u = view.findViewById(R.id.active_language_checkmark);
        this.v = (TextView) view.findViewById(R.id.language_name);
        this.w = (TextView) view.findViewById(R.id.beta_chip);
    }
}
