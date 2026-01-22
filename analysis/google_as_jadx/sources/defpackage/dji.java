package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: dji  reason: default package */
/* loaded from: classes.dex */
public final class dji extends lk {
    public final TextView s;
    public final csx t;

    public dji(View view, Context context) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.captions_text);
        this.s = textView;
        this.t = new csx(context, textView);
    }
}
