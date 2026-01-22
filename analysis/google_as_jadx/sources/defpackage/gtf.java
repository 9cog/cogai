package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* renamed from: gtf  reason: default package */
/* loaded from: classes.dex */
public final class gtf extends kp {
    public final gtt d;
    private final int e;
    private final int f;
    private final Context g;
    private boolean h = true;

    public gtf(Context context, gtt gttVar, int i, int i2) {
        this.g = context;
        this.d = gttVar;
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.kp
    public final int b() {
        return 1;
    }

    @Override // defpackage.kp
    public final int ba(int i) {
        return this.e;
    }

    @Override // defpackage.kp
    public final lk e(ViewGroup viewGroup, int i) {
        int i2;
        if (i != 2 && i != 3 && i != 4 && i != 5 && i != 6 && i != 7) {
            if (i == 1) {
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.add_language_list_footer, viewGroup, false);
                inflate.setOnClickListener(new View.OnClickListener() { // from class: gtd
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        gtf.this.d.b();
                    }
                });
                return new lk(inflate);
            }
            throw new IllegalArgumentException(a.ar(i, "there is no type that matches the type ", " + make sure your using types correctly"));
        }
        View inflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.add_language_list_header, viewGroup, false);
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            i2 = R.string.live_caption_caption_header;
                        } else {
                            i2 = R.string.recent_language_title;
                        }
                    } else {
                        i2 = R.string.downloaded_language_title;
                    }
                } else {
                    i2 = R.string.all_language_title;
                }
            } else {
                i2 = R.string.selected_language_title;
            }
        } else {
            i2 = R.string.translate_from_title;
        }
        ((TextView) inflate2.requireViewById(R.id.language_list_header_text)).setText(i2);
        return new lk(inflate2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void f(boolean z) {
        this.h = z;
        o();
    }

    @Override // defpackage.kp
    public final void h(lk lkVar, int i) {
        int i2;
        int i3 = this.e;
        if (i3 == 2) {
            lkVar.a.requireViewById(R.id.empty_list_header).setVisibility(0);
            lkVar.a.requireViewById(R.id.language_list_header_text).setVisibility(8);
            TextView textView = (TextView) lkVar.a.requireViewById(R.id.empty_list_header_text);
            textView.setTypeface(textView.getTypeface(), 1);
            TextView textView2 = (TextView) lkVar.a.requireViewById(R.id.empty_list_header_description);
            if (this.h) {
                if (grx.a() == gvn.PHONE) {
                    i2 = R.string.empty_translate_from_translate_on;
                } else {
                    i2 = R.string.empty_translate_from_translate_on_for_device;
                }
                textView2.setText(i2);
            } else {
                textView2.setText(R.string.empty_translate_from_translate_off);
            }
            wt.g(lkVar.a, new gte());
        } else if (i3 == 1) {
            lkVar.a.setEnabled(this.h);
            TextView textView3 = (TextView) lkVar.a.requireViewById(R.id.add_language_text);
            textView3.setEnabled(this.h);
            if (this.h) {
                textView3.setTextColor(gsc.a(this.g, 16842806));
                Context context = this.g;
                textView3.setCompoundDrawableTintList(tx.c(context, gsc.b(context, 16842806)));
                return;
            }
            textView3.setTextColor(gsc.a(this.g, 16842906));
            Context context2 = this.g;
            textView3.setCompoundDrawableTintList(tx.c(context2, gsc.b(context2, 16842906)));
        } else if (i3 != 3 && i3 != 6) {
            if (i3 == 4 && this.f != 0) {
                lkVar.a.setPadding(0, this.g.getResources().getDimensionPixelSize(R.dimen.auto_translate_setting_padding), 0, 0);
            }
        } else if (!this.h) {
            lkVar.a.setVisibility(8);
        } else {
            lkVar.a.setVisibility(0);
        }
    }
}
