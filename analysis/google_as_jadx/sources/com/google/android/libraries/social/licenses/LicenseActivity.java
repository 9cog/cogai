package com.google.android.libraries.social.licenses;

import android.os.Bundle;
import android.text.Layout;
import android.view.MenuItem;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.as.R;
import com.google.android.libraries.social.licenses.LicenseActivity;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class LicenseActivity extends cx {
    @Override // defpackage.ah, defpackage.ni, defpackage.ch, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.libraries_social_licenses_license_activity);
        jkl jklVar = (jkl) getIntent().getParcelableExtra("license");
        if (bk() != null) {
            ck bk = bk();
            ((ec) bk).p.d(jklVar.a);
            ((ec) bk()).h(2, 2);
            bk().d(true);
            ((ec) bk()).p.c(null);
        }
        TextView textView = (TextView) findViewById(R.id.license_activity_textview);
        String m = jro.m(this, "third_party_licenses", jklVar.b, jklVar.c);
        if (m == null) {
            finish();
        } else {
            textView.setText(m);
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        final ScrollView scrollView = (ScrollView) findViewById(R.id.license_activity_scrollview);
        final int i = bundle.getInt("scroll_pos");
        if (i != 0) {
            scrollView.post(new Runnable() { // from class: jkm
                @Override // java.lang.Runnable
                public final void run() {
                    Layout layout = ((TextView) LicenseActivity.this.findViewById(R.id.license_activity_textview)).getLayout();
                    if (layout != null) {
                        scrollView.scrollTo(0, layout.getLineTop(layout.getLineForOffset(i)));
                    }
                }
            });
        }
    }

    @Override // defpackage.ni, defpackage.ch, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ScrollView scrollView = (ScrollView) findViewById(R.id.license_activity_scrollview);
        Layout layout = ((TextView) findViewById(R.id.license_activity_textview)).getLayout();
        if (layout != null) {
            bundle.putInt("scroll_pos", layout.getLineStart(layout.getLineForVertical(scrollView.getScrollY())));
        }
    }
}
