package defpackage;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
/* compiled from: PG */
/* renamed from: als  reason: default package */
/* loaded from: classes.dex */
final class als extends vu {
    final /* synthetic */ alw a;

    public als(alw alwVar) {
        this.a = alwVar;
    }

    private final boolean j() {
        alk alkVar = this.a.b;
        if (alkVar != null && alkVar.e() > 1) {
            return true;
        }
        return false;
    }

    @Override // defpackage.vu
    public final void b(View view, AccessibilityEvent accessibilityEvent) {
        alk alkVar;
        super.b(view, accessibilityEvent);
        accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        accessibilityEvent.setScrollable(j());
        if (accessibilityEvent.getEventType() == 4096 && (alkVar = this.a.b) != null) {
            accessibilityEvent.setItemCount(alkVar.e());
            accessibilityEvent.setFromIndex(this.a.c);
            accessibilityEvent.setToIndex(this.a.c);
        }
    }

    @Override // defpackage.vu
    public final void c(View view, xq xqVar) {
        super.c(view, xqVar);
        xqVar.o("androidx.viewpager.widget.ViewPager");
        xqVar.t(j());
        if (this.a.canScrollHorizontally(1)) {
            xqVar.g(4096);
        }
        if (this.a.canScrollHorizontally(-1)) {
            xqVar.g(8192);
        }
    }

    @Override // defpackage.vu
    public final boolean i(View view, int i, Bundle bundle) {
        if (super.i(view, i, bundle)) {
            return true;
        }
        if (i != 4096) {
            if (i != 8192 || !this.a.canScrollHorizontally(-1)) {
                return false;
            }
            alw alwVar = this.a;
            alwVar.h(alwVar.c - 1);
            return true;
        } else if (!this.a.canScrollHorizontally(1)) {
            return false;
        } else {
            alw alwVar2 = this.a;
            alwVar2.h(alwVar2.c + 1);
            return true;
        }
    }
}
