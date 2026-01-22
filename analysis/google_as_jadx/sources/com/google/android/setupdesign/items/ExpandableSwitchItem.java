package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import com.google.android.as.R;
/* compiled from: PG */
/* loaded from: classes.dex */
public class ExpandableSwitchItem extends SwitchItem implements CompoundButton.OnCheckedChangeListener, View.OnClickListener {
    public boolean a;

    public ExpandableSwitchItem() {
        this.a = false;
        new kqt(this);
    }

    @Override // com.google.android.setupdesign.items.SwitchItem, com.google.android.setupdesign.items.Item
    protected final int c() {
        return R.layout.sud_items_expandable_switch;
    }

    public final void d(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        a();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (kpz.q(view.getContext())) {
            if (view.getId() == R.id.sud_items_more_info) {
                d(!this.a);
                TextView textView = (TextView) view.findViewById(R.id.sud_items_more_info);
                if (textView != null) {
                    if (this.a) {
                        textView.setText(R.string.sud_less_info);
                        return;
                    } else {
                        textView.setText(R.string.sud_more_info);
                        return;
                    }
                }
                return;
            }
            return;
        }
        d(!this.a);
    }

    public ExpandableSwitchItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = false;
        new kqt(this);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, kqr.d);
        obtainStyledAttributes.getText(0);
        obtainStyledAttributes.getText(1);
        if (!kpz.q(context)) {
            obtainStyledAttributes.getInt(7, 48);
        } else {
            a();
            obtainStyledAttributes.getInt(7, 16);
        }
        obtainStyledAttributes.recycle();
    }
}
