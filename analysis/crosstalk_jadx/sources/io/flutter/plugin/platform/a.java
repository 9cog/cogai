package io.flutter.plugin.platform;

import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private io.flutter.view.f f10156a;

    public boolean a(MotionEvent motionEvent, boolean z9) {
        io.flutter.view.f fVar = this.f10156a;
        if (fVar == null) {
            return false;
        }
        return fVar.M(motionEvent, z9);
    }

    public boolean b(View view, View view2, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.f fVar = this.f10156a;
        if (fVar == null) {
            return false;
        }
        return fVar.w(view, view2, accessibilityEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(io.flutter.view.f fVar) {
        this.f10156a = fVar;
    }
}
