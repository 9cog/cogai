package defpackage;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
/* compiled from: PG */
/* renamed from: yp  reason: default package */
/* loaded from: classes.dex */
final class yp extends xt {
    final /* synthetic */ yq b;

    public yp(yq yqVar) {
        this.b = yqVar;
    }

    @Override // defpackage.xt
    public final xq a(int i) {
        return new xq(AccessibilityNodeInfo.obtain(this.b.j(i).a));
    }

    @Override // defpackage.xt
    public final xq b(int i) {
        int i2;
        if (i == 2) {
            i2 = this.b.d;
        } else {
            i2 = this.b.e;
        }
        if (i2 == Integer.MIN_VALUE) {
            return null;
        }
        return a(i2);
    }

    @Override // defpackage.xt
    public final boolean c(int i, int i2, Bundle bundle) {
        int i3;
        int i4;
        yq yqVar = this.b;
        if (i != -1) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            return yqVar.q(i, i2);
                        }
                        return yqVar.o(i);
                    } else if (yqVar.a.isEnabled() && yqVar.a.isTouchExplorationEnabled() && (i4 = yqVar.d) != i) {
                        if (i4 != Integer.MIN_VALUE) {
                            yqVar.o(i4);
                        }
                        yqVar.d = i;
                        yqVar.b.invalidate();
                        yqVar.r(i, 32768);
                        return true;
                    }
                } else {
                    return yqVar.p(i);
                }
            } else if ((yqVar.b.isFocused() || yqVar.b.requestFocus()) && (i3 = yqVar.e) != i) {
                if (i3 != Integer.MIN_VALUE) {
                    yqVar.p(i3);
                }
                if (i != Integer.MIN_VALUE) {
                    yqVar.e = i;
                    yqVar.r(i, 8);
                    return true;
                }
            }
            return false;
        }
        return yqVar.b.performAccessibilityAction(i2, bundle);
    }
}
