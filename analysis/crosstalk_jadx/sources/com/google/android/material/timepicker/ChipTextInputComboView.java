package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.v0;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.o;
import com.google.android.material.internal.s;
import com.google.android.material.textfield.TextInputLayout;
import x3.h;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* renamed from: e  reason: collision with root package name */
    private final Chip f8087e;

    /* renamed from: f  reason: collision with root package name */
    private final TextInputLayout f8088f;

    /* renamed from: g  reason: collision with root package name */
    private final EditText f8089g;

    /* renamed from: h  reason: collision with root package name */
    private TextWatcher f8090h;

    /* renamed from: i  reason: collision with root package name */
    private TextView f8091i;

    /* loaded from: classes.dex */
    private class b extends o {
        private b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f8087e.setText(ChipTextInputComboView.this.c("00"));
                return;
            }
            String c10 = ChipTextInputComboView.this.c(editable);
            Chip chip = ChipTextInputComboView.this.f8087e;
            if (TextUtils.isEmpty(c10)) {
                c10 = ChipTextInputComboView.this.c("00");
            }
            chip.setText(c10);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater from = LayoutInflater.from(context);
        Chip chip = (Chip) from.inflate(h.material_time_chip, (ViewGroup) this, false);
        this.f8087e = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) from.inflate(h.material_time_input, (ViewGroup) this, false);
        this.f8088f = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f8089g = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.f8090h = bVar;
        editText.addTextChangedListener(bVar);
        d();
        addView(chip);
        addView(textInputLayout);
        this.f8091i = (TextView) findViewById(x3.f.material_label);
        editText.setId(v0.m());
        v0.E0(this.f8091i, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c(CharSequence charSequence) {
        return f.a(getResources(), charSequence);
    }

    private void d() {
        LocaleList locales;
        if (Build.VERSION.SDK_INT >= 24) {
            locales = getContext().getResources().getConfiguration().getLocales();
            this.f8089g.setImeHintLocales(locales);
        }
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f8087e.isChecked();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        d();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z9) {
        this.f8087e.setChecked(z9);
        this.f8089g.setVisibility(z9 ? 0 : 4);
        this.f8087e.setVisibility(z9 ? 8 : 0);
        if (isChecked()) {
            s.k(this.f8089g, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f8087e.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i10, Object obj) {
        this.f8087e.setTag(i10, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f8087e.toggle();
    }
}
