package com.google.android.setupdesign.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
/* compiled from: PG */
/* loaded from: classes.dex */
public class HeaderRecyclerView extends RecyclerView {
    public View aa;
    private int ab;
    private boolean ac;

    public HeaderRecyclerView(Context context) {
        super(context);
        this.ac = false;
        a((AttributeSet) null, 0);
    }

    private final void a(AttributeSet attributeSet, int i) {
        if (isInEditMode()) {
            return;
        }
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, kqr.g, i, 0);
        this.ab = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.support.v7.widget.RecyclerView
    public final void U(kp kpVar) {
        if (this.aa != null && kpVar != null) {
            krn krnVar = new krn(kpVar);
            krnVar.d = this.aa;
            kpVar = krnVar;
        }
        super.U(kpVar);
    }

    @Override // android.support.v7.widget.RecyclerView
    public final void V(kw kwVar) {
        super.V(kwVar);
        if (kwVar != null && this.aa == null && this.ab != 0) {
            this.aa = LayoutInflater.from(getContext()).inflate(this.ab, (ViewGroup) this, false);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
        if (r1 != false) goto L6;
     */
    @Override // android.support.v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        View findFocus;
        boolean z = false;
        if (this.ac && keyEvent.getAction() == 1) {
            this.ac = false;
        } else {
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode != 19) {
                    if (keyCode == 20 && (findFocus = findFocus()) != null) {
                        int[] iArr = new int[2];
                        int[] iArr2 = new int[2];
                        findFocus.getLocationInWindow(iArr);
                        getLocationInWindow(iArr2);
                        int measuredHeight = (iArr[1] + findFocus.getMeasuredHeight()) - (iArr2[1] + getMeasuredHeight());
                        if (measuredHeight > 0) {
                            an(0, Math.min((int) (getMeasuredHeight() * 0.7f), measuredHeight));
                            z = true;
                        }
                    }
                    this.ac = z;
                } else {
                    View findFocus2 = findFocus();
                    if (findFocus2 != null) {
                        int[] iArr3 = new int[2];
                        int[] iArr4 = new int[2];
                        findFocus2.getLocationInWindow(iArr3);
                        getLocationInWindow(iArr4);
                        int i = iArr3[1] - iArr4[1];
                        if (i < 0) {
                            an(0, Math.max((int) (getMeasuredHeight() * (-0.7f)), i));
                            z = true;
                        }
                    }
                    this.ac = z;
                }
            }
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        int i;
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (this.aa != null) {
            i = 1;
        } else {
            i = 0;
        }
        accessibilityEvent.setItemCount(accessibilityEvent.getItemCount() - i);
        accessibilityEvent.setFromIndex(Math.max(accessibilityEvent.getFromIndex() - i, 0));
        accessibilityEvent.setToIndex(Math.max(accessibilityEvent.getToIndex() - i, 0));
    }

    public HeaderRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ac = false;
        a(attributeSet, 0);
    }

    public HeaderRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.ac = false;
        a(attributeSet, i);
    }
}
