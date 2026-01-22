package defpackage;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: fis  reason: default package */
/* loaded from: classes.dex */
public final class fis extends lk {
    public final TextView s;
    public final ImageView t;
    public final CheckBox u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fis(View view) {
        super(view);
        ogo.e(view, "view");
        View findViewById = view.findViewById(R.id.text_view_title);
        ogo.d(findViewById, "findViewById(...)");
        this.s = (TextView) findViewById;
        View findViewById2 = view.findViewById(R.id.image_view_icon);
        ogo.d(findViewById2, "findViewById(...)");
        this.t = (ImageView) findViewById2;
        View findViewById3 = view.findViewById(R.id.checkbox_toggle);
        ogo.d(findViewById3, "findViewById(...)");
        this.u = (CheckBox) findViewById3;
    }
}
