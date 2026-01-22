package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Switch;
import android.widget.TextView;
import com.google.android.as.R;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gtr  reason: default package */
/* loaded from: classes.dex */
public final class gtr extends lk {
    public static final /* synthetic */ int D = 0;
    public final View A;
    public gsf B;
    final /* synthetic */ gts C;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final Switch v;
    public final View w;
    public final View x;
    public final ImageView y;
    public final ProgressBar z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gtr(gts gtsVar, View view) {
        super(view);
        this.C = gtsVar;
        this.s = (TextView) view.requireViewById(R.id.language_display_name);
        this.x = view.requireViewById(R.id.default_language_item);
        this.y = (ImageView) view.requireViewById(R.id.language_item_download);
        Switch r3 = (Switch) view.requireViewById(R.id.language_item_switch);
        this.v = r3;
        r3.setOnClickListener(new View.OnClickListener(this) { // from class: gtq
            public final /* synthetic */ gtr a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                if (r2 != 0) {
                    ((Switch) view2).isChecked();
                    this.a.C.e.d();
                    return;
                }
                gtr gtrVar = this.a;
                gtrVar.C.e.c(gtrVar.B);
                if (gtrVar.C.f == 5) {
                    gtrVar.D();
                    gtrVar.C.p(gtrVar.b());
                }
            }
        });
        this.w = view.requireViewById(R.id.language_item_menu_separator);
        this.z = (ProgressBar) view.requireViewById(R.id.language_item_spinner);
        this.u = (TextView) view.requireViewById(R.id.beta_chip);
        this.t = (TextView) view.requireViewById(R.id.display_name_in_locale);
        view.setOnClickListener(new View.OnClickListener(this) { // from class: gtq
            public final /* synthetic */ gtr a;

            {
                this.a = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                if (r2 != 0) {
                    ((Switch) view2).isChecked();
                    this.a.C.e.d();
                    return;
                }
                gtr gtrVar = this.a;
                gtrVar.C.e.c(gtrVar.B);
                if (gtrVar.C.f == 5) {
                    gtrVar.D();
                    gtrVar.C.p(gtrVar.b());
                }
            }
        });
        this.A = view.requireViewById(R.id.language_download_status_container);
        view.findViewById(R.id.bc_25_check);
    }

    public final void C(View view) {
        int i;
        int i2 = this.B.b;
        if (i2 == 2) {
            i = R.string.label_downloaded;
        } else if (gvo.d(i2)) {
            i = R.string.label_downloading;
        } else if (i2 == 4) {
            i = R.string.label_download_failed;
        } else {
            i = R.string.label_download;
        }
        view.setContentDescription(this.C.d.getString(i));
    }

    public final void D() {
        int i;
        if (true != TextUtils.equals(this.C.g, this.B.a)) {
            i = 4;
        } else {
            i = 0;
        }
        this.x.setVisibility(i);
    }
}
