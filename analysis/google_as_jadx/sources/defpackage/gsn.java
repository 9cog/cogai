package defpackage;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.TextView;
import com.google.android.as.R;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;
/* compiled from: PG */
/* renamed from: gsn  reason: default package */
/* loaded from: classes.dex */
public final class gsn extends w {
    public gsf ah;
    public gus ai;
    private boolean an;
    private boolean ao;
    private boolean ap;
    private boolean aq;
    private Consumer ar;
    private Consumer as;
    private int at;
    public Optional ae = Optional.empty();
    public final AtomicBoolean af = new AtomicBoolean(false);
    public final AtomicBoolean ag = new AtomicBoolean(false);
    private final AtomicBoolean aj = new AtomicBoolean(false);
    private final AtomicInteger ak = new AtomicInteger(0);
    private final AtomicInteger al = new AtomicInteger(0);
    private final AtomicInteger am = new AtomicInteger(0);
    private final View.OnClickListener au = new gsh(this, 3);
    private final View.OnClickListener av = new gsh(this, 4);
    private final View.OnClickListener aw = new gsh(this, 5);

    public static Bundle aD(int i, gsf gsfVar, boolean z, boolean z2, boolean z3) {
        Bundle bundle = new Bundle();
        bundle.putInt("dialog_layout_res", i);
        bundle.putString("language_name", gsfVar.a);
        bundle.putLong("language_size", gsfVar.c);
        bundle.putInt("language_preference", gsfVar.d);
        bundle.putBoolean("language_target", gsfVar.e);
        bundle.putInt("language_usage", gsfVar.b);
        bundle.putInt("language_capability", gsfVar.f);
        bundle.putInt("language_use_area", gsfVar.g);
        bundle.putBoolean("for_source_language", z);
        bundle.putBoolean("for_suw", false);
        bundle.putBoolean("show_translation_preferences", z2);
        bundle.putBoolean("for_lc_multilang_without_translate", z3);
        return bundle;
    }

    public static final void aE(View view, gsf gsfVar) {
        int i;
        boolean z;
        boolean z2;
        if (gsfVar.e) {
            i = 2;
        } else {
            i = gsfVar.d;
        }
        RadioButton aF = aF(view, R.id.ask_to_translate_radio_button);
        boolean z3 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        aF.setChecked(z);
        RadioButton aF2 = aF(view, R.id.auto_translate_radio_button);
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        aF2.setChecked(z2);
        RadioButton aF3 = aF(view, R.id.never_translate_radio_button);
        if (i == 2) {
            z3 = true;
        }
        aF3.setChecked(z3);
    }

    private static final RadioButton aF(View view, int i) {
        return (RadioButton) view.requireViewById(i);
    }

    private static final gsf aG(Bundle bundle) {
        boolean z;
        if (bundle != null) {
            z = true;
        } else {
            z = false;
        }
        hgz.T(z);
        gse a = gsf.a();
        a.d(bundle.getString("language_name", ""));
        a.f(bundle.getLong("language_size"));
        a.c(bundle.getBoolean("language_target"));
        a.g(bundle.getInt("language_usage"));
        a.e(bundle.getInt("language_preference"));
        a.b(bundle.getInt("language_capability"));
        a.h(bundle.getInt("language_use_area"));
        return a.a();
    }

    public static gsn aw(gsf gsfVar, boolean z) {
        gsn gsnVar = new gsn();
        gsnVar.aa(aD(R.layout.language_property_dialog, gsfVar, true, false, z));
        return gsnVar;
    }

    public static gsn ax(gsf gsfVar) {
        gsn gsnVar = new gsn();
        gsnVar.aa(aD(R.layout.language_property_dialog, gsfVar, false, false, false));
        return gsnVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0399  */
    @Override // defpackage.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Dialog a(Bundle bundle) {
        boolean z;
        final View inflate;
        int i;
        boolean z2;
        int i2;
        int i3;
        gus gusVar = (gus) new acj(this).a(gus.class);
        this.ai = gusVar;
        gusVar.a = this.ar;
        gusVar.b = this.as;
        if (bundle != null) {
            this.ah = aG(bundle);
            this.at = bundle.getInt("dialog_layout_res");
            this.ao = bundle.getBoolean("for_source_language");
            this.an = bundle.getBoolean("for_suw");
            this.ap = bundle.getBoolean("show_translation_preferences");
            this.aq = bundle.getBoolean("for_lc_multilang_without_translate");
            hgz.T(true);
            this.af.set(bundle.getBoolean("positive_button_visible"));
            this.ak.set(bundle.getInt("positive_button_title"));
            this.ag.set(bundle.getBoolean("negative_button_visible"));
            this.al.set(bundle.getInt("negative_button_title"));
            this.aj.set(bundle.getBoolean("suw_positive_button_visible"));
            this.am.set(bundle.getInt("suw_positive_button_title"));
        } else {
            Bundle bundle2 = this.l;
            if (bundle2 != null) {
                z = true;
            } else {
                z = false;
            }
            hgz.T(z);
            this.ah = aG(bundle2);
            this.at = bundle2.getInt("dialog_layout_res");
            this.ao = bundle2.getBoolean("for_source_language");
            this.an = bundle2.getBoolean("for_suw");
            this.ap = bundle2.getBoolean("show_translation_preferences");
            this.aq = bundle2.getBoolean("for_lc_multilang_without_translate");
        }
        int i4 = this.at;
        int i5 = R.layout.language_property_dialog;
        if (i4 == R.layout.language_property_dialog) {
            ah D = D();
            final gsf gsfVar = this.ah;
            boolean z3 = this.ao;
            boolean z4 = this.an;
            LayoutInflater from = LayoutInflater.from(D);
            if (true == this.an) {
                i5 = R.layout.language_property_setup_wizard_dialog;
            }
            inflate = from.inflate(i5, (ViewGroup) null);
            ((TextView) inflate.requireViewById(R.id.language_title)).setText(gvo.c(gsfVar.a));
            int i6 = gsfVar.b;
            View requireViewById = inflate.requireViewById(R.id.language_info);
            TextView textView = (TextView) inflate.requireViewById(R.id.language_consent_info);
            TextView textView2 = (TextView) inflate.requireViewById(R.id.language_info_text);
            ImageView imageView = (ImageView) inflate.requireViewById(R.id.language_info_icon);
            ProgressBar progressBar = (ProgressBar) inflate.requireViewById(R.id.language_info_spinner);
            if (i6 != 2) {
                int i7 = gsfVar.b;
                if (gvo.d(i7)) {
                    if (i6 != 2) {
                        textView2.setText(R.string.label_downloading);
                        progressBar.setVisibility(0);
                        imageView.setVisibility(8);
                        requireViewById.setVisibility(0);
                        textView.setVisibility(8);
                        if (gsfVar.b == 9) {
                            ((TextView) inflate.requireViewById(R.id.language_error_info)).setText(R.string.storage_full_label);
                            ((TextView) inflate.requireViewById(R.id.language_error_description)).setText(D.getResources().getString(R.string.storage_full_description, Formatter.formatShortFileSize(D, gsfVar.c)));
                        }
                        if (gvo.e(gsfVar.b)) {
                            inflate.requireViewById(R.id.language_feature_items).setVisibility(8);
                            inflate.requireViewById(R.id.dismiss_message).setVisibility(8);
                            inflate.requireViewById(R.id.translate_preferences_radio_group).setVisibility(8);
                            LinearLayout linearLayout = (LinearLayout) inflate.requireViewById(R.id.language_download_error_info);
                            linearLayout.setVisibility(0);
                            linearLayout.setMinimumHeight(D.getResources().getDimensionPixelSize(R.dimen.language_dialog_size_panel_height));
                        } else {
                            inflate.requireViewById(R.id.language_feature_items).setVisibility(0);
                            inflate.requireViewById(R.id.dismiss_message).setVisibility(0);
                            if (this.ap) {
                                inflate.requireViewById(R.id.translate_preferences_radio_group).setVisibility(0);
                                aE(inflate, gsfVar);
                                if (gsfVar.e) {
                                    LinearLayout linearLayout2 = (LinearLayout) inflate.requireViewById(R.id.translate_preferences_radio_group);
                                    for (int i8 = 0; i8 < linearLayout2.getChildCount(); i8++) {
                                        View childAt = linearLayout2.getChildAt(i8);
                                        if (childAt instanceof RadioButton) {
                                            childAt.setEnabled(false);
                                        }
                                    }
                                }
                                this.ae.ifPresent(new Consumer() { // from class: gsg
                                    @Override // java.util.function.Consumer
                                    public final void accept(Object obj) {
                                        abl ablVar = ((gut) obj).d;
                                        final gsf gsfVar2 = gsfVar;
                                        final View view = inflate;
                                        ablVar.d(gsn.this, new abm() { // from class: gsl
                                            @Override // defpackage.abm
                                            public final void a(Object obj2) {
                                                gsf gsfVar3 = (gsf) obj2;
                                                if (gsfVar3.a.equals(gsf.this.a)) {
                                                    gsn.aE(view, gsfVar3);
                                                }
                                            }
                                        });
                                    }

                                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                        return Consumer$CC.$default$andThen(this, consumer);
                                    }
                                });
                                aF(inflate, R.id.ask_to_translate_radio_button).setOnClickListener(new gsh(this, 1));
                                aF(inflate, R.id.auto_translate_radio_button).setOnClickListener(new gsh(this, 0));
                                aF(inflate, R.id.never_translate_radio_button).setOnClickListener(new gsh(this, 2));
                            } else {
                                inflate.requireViewById(R.id.translate_preferences_radio_group).setVisibility(8);
                            }
                            inflate.requireViewById(R.id.language_download_error_info).setVisibility(8);
                        }
                        int i9 = gsfVar.g;
                        int i10 = gsfVar.f;
                        if (z3) {
                            if ((i10 & 1) == 1 && (i9 & 1) == 1) {
                                inflate.requireViewById(R.id.item_chat).setVisibility(0);
                            }
                            if ((i10 & 2) == 2 && (i9 & 2) == 2) {
                                inflate.requireViewById(R.id.item_caption).setVisibility(0);
                            }
                            if ((i10 & 4) == 4 && (i9 & 4) == 4) {
                                inflate.requireViewById(R.id.item_camera).setVisibility(0);
                            }
                            if ((i10 & 8) == 8 && (i9 & 8) == 8) {
                                inflate.requireViewById(R.id.item_interpreter).setVisibility(0);
                            }
                        } else {
                            int i11 = i9 & 8;
                            int i12 = i9 & 4;
                            int i13 = i9 & 2;
                            if ((i9 & 1) == 1) {
                                inflate.requireViewById(R.id.item_chat).setVisibility(0);
                            }
                            if (i13 == 2) {
                                inflate.requireViewById(R.id.item_caption).setVisibility(0);
                            }
                            if (i12 == 4) {
                                inflate.requireViewById(R.id.item_camera).setVisibility(0);
                            }
                            if (i11 == 8) {
                                inflate.requireViewById(R.id.item_interpreter).setVisibility(0);
                            }
                        }
                        if (!this.an) {
                            int i14 = D.getResources().getConfiguration().orientation;
                            View requireViewById2 = inflate.requireViewById(R.id.item_chat);
                            View requireViewById3 = inflate.requireViewById(R.id.item_caption);
                            View requireViewById4 = inflate.requireViewById(R.id.item_camera);
                            View requireViewById5 = inflate.requireViewById(R.id.item_interpreter);
                            if (requireViewById2.getVisibility() == 0 && requireViewById3.getVisibility() == 0 && requireViewById4.getVisibility() == 0 && requireViewById5.getVisibility() == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i14 == 1 && z2) {
                                LinearLayout linearLayout3 = (LinearLayout) inflate.requireViewById(R.id.language_feature_items);
                                linearLayout3.removeAllViews();
                                linearLayout3.setOrientation(1);
                                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                                LinearLayout linearLayout4 = new LinearLayout(D);
                                linearLayout4.setLayoutParams(layoutParams);
                                linearLayout4.setOrientation(0);
                                LinearLayout linearLayout5 = new LinearLayout(D);
                                linearLayout5.setLayoutParams(layoutParams);
                                linearLayout5.setOrientation(0);
                                linearLayout5.setPadding(0, D.getResources().getDimensionPixelSize(R.dimen.auto_translate_setting_padding), 0, 0);
                                linearLayout3.addView(linearLayout4);
                                linearLayout3.addView(linearLayout5);
                                linearLayout4.addView(requireViewById2);
                                linearLayout4.addView(requireViewById3);
                                linearLayout5.addView(requireViewById4);
                                linearLayout5.addView(requireViewById5);
                                linearLayout3.requestLayout();
                            }
                        }
                        if (z4) {
                            inflate.requireViewById(R.id.language_info).setVisibility(8);
                        }
                    }
                } else {
                    if (i7 == 4) {
                        textView.setVisibility(8);
                    } else {
                        Context applicationContext = D.getApplicationContext();
                        lph lphVar = gvm.a;
                        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService(ConnectivityManager.class);
                        Network activeNetwork = connectivityManager.getActiveNetwork();
                        if (activeNetwork == null) {
                            ((lpe) ((lpe) gvm.a.h()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "isActiveMobileNetworkConnection", 57, "ConnectionUtils.java")).s("no active network connection.");
                        } else {
                            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                            if (networkCapabilities == null) {
                                ((lpe) ((lpe) gvm.a.h()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "isActiveMobileNetworkConnection", 62, "ConnectionUtils.java")).s("no active network capability.");
                            } else {
                                boolean hasTransport = networkCapabilities.hasTransport(0);
                                ((lpe) ((lpe) gvm.a.f()).j("com/google/android/apps/miphone/aiai/translate/util/ConnectionUtils", "isActiveMobileNetworkConnection", 66, "ConnectionUtils.java")).v("mobile network connection %b.", Boolean.valueOf(hasTransport));
                                if (hasTransport) {
                                    Resources resources = D.getResources();
                                    if (true != this.aq) {
                                        i2 = R.string.download_language_consent_on_mobile_network;
                                    } else {
                                        i2 = R.string.download_language_without_translation_consent_on_mobile_network;
                                    }
                                    textView.setText(resources.getString(i2, Formatter.formatShortFileSize(D, gsfVar.c)));
                                    Drawable c = gsc.c(D, R.drawable.quantum_gm_ic_info_gm_grey_24, 16842808);
                                    int dimensionPixelSize = D.getResources().getDimensionPixelSize(R.dimen.language_dialog_size_info_dimen);
                                    c.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                                    ImageSpan imageSpan = new ImageSpan(c);
                                    SpannableString spannableString = new SpannableString("   ".concat(String.valueOf(String.valueOf(textView.getText()))));
                                    spannableString.setSpan(imageSpan, 0, 1, 33);
                                    textView.setText(spannableString);
                                    textView.setVisibility(0);
                                }
                            }
                        }
                        if (true != this.aq) {
                            i3 = R.string.download_language_consent_on_wifi;
                        } else {
                            i3 = R.string.download_language_without_translation_consent_on_wifi;
                        }
                        textView.setText(i3);
                        Drawable c2 = gsc.c(D, R.drawable.quantum_gm_ic_info_gm_grey_24, 16842808);
                        int dimensionPixelSize2 = D.getResources().getDimensionPixelSize(R.dimen.language_dialog_size_info_dimen);
                        c2.setBounds(0, 0, dimensionPixelSize2, dimensionPixelSize2);
                        ImageSpan imageSpan2 = new ImageSpan(c2);
                        SpannableString spannableString2 = new SpannableString("   ".concat(String.valueOf(String.valueOf(textView.getText()))));
                        spannableString2.setSpan(imageSpan2, 0, 1, 33);
                        textView.setText(spannableString2);
                        textView.setVisibility(0);
                    }
                    requireViewById.setVisibility(8);
                    if (gsfVar.b == 9) {
                    }
                    if (gvo.e(gsfVar.b)) {
                    }
                    int i92 = gsfVar.g;
                    int i102 = gsfVar.f;
                    if (z3) {
                    }
                    if (!this.an) {
                    }
                    if (z4) {
                    }
                }
            }
            textView2.setText(R.string.label_downloaded);
            imageView.setImageDrawable(gsc.c(D, R.drawable.quantum_gm_ic_check_circle_filled_gm_grey_24, 16843282));
            imageView.setVisibility(0);
            progressBar.setVisibility(8);
            requireViewById.setVisibility(0);
            textView.setVisibility(8);
            if (gsfVar.b == 9) {
            }
            if (gvo.e(gsfVar.b)) {
            }
            int i922 = gsfVar.g;
            int i1022 = gsfVar.f;
            if (z3) {
            }
            if (!this.an) {
            }
            if (z4) {
            }
        } else {
            ah D2 = D();
            gsf gsfVar2 = this.ah;
            inflate = LayoutInflater.from(D2).inflate(R.layout.download_language_mobile_dialog, (ViewGroup) null);
            if (!TextUtils.isEmpty(gsfVar2.a)) {
                TextView textView3 = (TextView) inflate.requireViewById(R.id.download_mobile_data_info);
                Resources resources2 = D2.getResources();
                if (grx.a() == gvn.PHONE) {
                    if (this.aq) {
                        i = R.string.live_caption_download_with_mobile_description;
                    } else {
                        i = R.string.download_with_mobile_description;
                    }
                } else if (this.aq) {
                    i = R.string.live_caption_download_with_mobile_description_for_device;
                } else {
                    i = R.string.download_with_mobile_description_for_device;
                }
                textView3.setText(resources2.getString(i, gvo.c(gsfVar2.a), Formatter.formatShortFileSize(D2, gsfVar2.c)));
            } else {
                ((TextView) inflate.requireViewById(R.id.download_mobile_data_title)).setText(R.string.download_without_connection);
                ((TextView) inflate.requireViewById(R.id.download_mobile_data_info)).setText(R.string.check_connection_description);
            }
        }
        ((ScrollView) inflate.requireViewById(R.id.scroll_view)).setOnTouchListener(new View.OnTouchListener() { // from class: gsi
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                gsn.this.aC(inflate, true);
                return false;
            }
        });
        ((Button) inflate.requireViewById(R.id.more_button)).setOnClickListener(new View.OnClickListener() { // from class: gsj
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                gsn.this.aC(inflate, true);
            }
        });
        if (this.af.get()) {
            Button button = (Button) inflate.requireViewById(R.id.positive_button);
            button.setOnClickListener(this.au);
            button.setText(this.ak.get());
        }
        if (this.ag.get()) {
            Button button2 = (Button) inflate.requireViewById(R.id.negative_button);
            button2.setOnClickListener(this.av);
            button2.setText(this.al.get());
        }
        if (this.aj.get()) {
            Button button3 = (Button) inflate.requireViewById(R.id.suw_positive_button);
            button3.setOnClickListener(this.aw);
            button3.setText(this.am.get());
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(D());
        builder.setView(inflate).setCancelable(false);
        final AlertDialog create = builder.create();
        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: gsk
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Dialog dialog = create;
                View requireViewById6 = dialog.requireViewById(R.id.button_panel);
                if (dialog.getContext().getResources().getConfiguration().orientation == 1) {
                    requireViewById6.setPadding(requireViewById6.getPaddingStart(), dialog.getContext().getResources().getDimensionPixelOffset(R.dimen.auto_translate_item_top_padding), requireViewById6.getPaddingEnd(), requireViewById6.getPaddingBottom());
                }
                gsn.this.aC(inflate, !((ScrollView) dialog.requireViewById(R.id.scroll_view)).canScrollVertically(1));
            }
        });
        return create;
    }

    public final void aA(int i, Consumer consumer) {
        this.af.set(true);
        this.ar = consumer;
        this.ak.set(i);
    }

    public final void aB(ah ahVar) {
        p(ahVar.bj(), "fragment_alert");
    }

    public final void aC(View view, boolean z) {
        if (z) {
            view.requireViewById(R.id.more_button).setVisibility(8);
            if (this.af.get()) {
                view.requireViewById(R.id.positive_button).setVisibility(0);
            }
            if (this.ag.get()) {
                view.requireViewById(R.id.negative_button).setVisibility(0);
            }
            if (this.aj.get()) {
                view.requireViewById(R.id.suw_positive_button).setVisibility(0);
                return;
            }
            return;
        }
        view.requireViewById(R.id.more_button).setVisibility(0);
        view.requireViewById(R.id.positive_button).setVisibility(8);
        view.requireViewById(R.id.negative_button).setVisibility(8);
        view.requireViewById(R.id.suw_positive_button).setVisibility(8);
    }

    public final void ay(int i) {
        if (D() instanceof gsm) {
            ((gsm) D()).a(this.ah, i);
        }
    }

    public final void az(int i, Consumer consumer) {
        this.ag.set(true);
        this.as = consumer;
        this.al.set(i);
    }

    @Override // defpackage.w, defpackage.ac
    public final void j(Bundle bundle) {
        hgz.T(true);
        bundle.putInt("dialog_layout_res", this.at);
        bundle.putString("language_name", this.ah.a);
        bundle.putLong("language_size", this.ah.c);
        bundle.putInt("language_preference", this.ah.d);
        bundle.putBoolean("language_target", this.ah.e);
        bundle.putInt("language_usage", this.ah.b);
        bundle.putInt("language_capability", this.ah.f);
        bundle.putInt("language_use_area", this.ah.g);
        bundle.putBoolean("for_source_language", this.ao);
        bundle.putBoolean("for_suw", this.an);
        bundle.putBoolean("show_translation_preferences", this.ap);
        bundle.putBoolean("positive_button_visible", this.af.get());
        bundle.putInt("positive_button_title", this.ak.get());
        bundle.putBoolean("negative_button_visible", this.ag.get());
        bundle.putInt("negative_button_title", this.al.get());
        bundle.putBoolean("suw_positive_button_visible", this.aj.get());
        bundle.putInt("suw_positive_button_title", this.am.get());
        super.j(bundle);
    }
}
