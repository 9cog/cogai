package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PG */
/* renamed from: xq  reason: default package */
/* loaded from: classes.dex */
public final class xq {
    public final AccessibilityNodeInfo a;
    public int b = -1;
    public int c = -1;

    public xq(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.a = accessibilityNodeInfo;
    }

    private final List C(String str) {
        ArrayList<Integer> integerArrayList = this.a.getExtras().getIntegerArrayList(str);
        if (integerArrayList == null) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            this.a.getExtras().putIntegerArrayList(str, arrayList);
            return arrayList;
        }
        return integerArrayList;
    }

    public static xq b() {
        return new xq(AccessibilityNodeInfo.obtain());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String f(int i) {
        if (i != 1) {
            if (i != 2) {
                switch (i) {
                    case 4:
                        return "ACTION_SELECT";
                    case 8:
                        return "ACTION_CLEAR_SELECTION";
                    case 16:
                        return "ACTION_CLICK";
                    case 32:
                        return "ACTION_LONG_CLICK";
                    case 64:
                        return "ACTION_ACCESSIBILITY_FOCUS";
                    case 128:
                        return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
                    case 256:
                        return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
                    case 512:
                        return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
                    case 1024:
                        return "ACTION_NEXT_HTML_ELEMENT";
                    case 2048:
                        return "ACTION_PREVIOUS_HTML_ELEMENT";
                    case 4096:
                        return "ACTION_SCROLL_FORWARD";
                    case 8192:
                        return "ACTION_SCROLL_BACKWARD";
                    case 16384:
                        return "ACTION_COPY";
                    case 32768:
                        return "ACTION_PASTE";
                    case 65536:
                        return "ACTION_CUT";
                    case 131072:
                        return "ACTION_SET_SELECTION";
                    case 262144:
                        return "ACTION_EXPAND";
                    case 524288:
                        return "ACTION_COLLAPSE";
                    case 2097152:
                        return "ACTION_SET_TEXT";
                    case 16908354:
                        return "ACTION_MOVE_WINDOW";
                    case 16908382:
                        return "ACTION_SCROLL_IN_DIRECTION";
                    default:
                        switch (i) {
                            case 16908342:
                                return "ACTION_SHOW_ON_SCREEN";
                            case 16908343:
                                return "ACTION_SCROLL_TO_POSITION";
                            case 16908344:
                                return "ACTION_SCROLL_UP";
                            case 16908345:
                                return "ACTION_SCROLL_LEFT";
                            case 16908346:
                                return "ACTION_SCROLL_DOWN";
                            case 16908347:
                                return "ACTION_SCROLL_RIGHT";
                            case 16908348:
                                return "ACTION_CONTEXT_CLICK";
                            case 16908349:
                                return "ACTION_SET_PROGRESS";
                            default:
                                switch (i) {
                                    case 16908356:
                                        return "ACTION_SHOW_TOOLTIP";
                                    case 16908357:
                                        return "ACTION_HIDE_TOOLTIP";
                                    case 16908358:
                                        return "ACTION_PAGE_UP";
                                    case 16908359:
                                        return "ACTION_PAGE_DOWN";
                                    case 16908360:
                                        return "ACTION_PAGE_LEFT";
                                    case 16908361:
                                        return "ACTION_PAGE_RIGHT";
                                    case 16908362:
                                        return "ACTION_PRESS_AND_HOLD";
                                    default:
                                        switch (i) {
                                            case 16908372:
                                                return "ACTION_IME_ENTER";
                                            case 16908373:
                                                return "ACTION_DRAG_START";
                                            case 16908374:
                                                return "ACTION_DRAG_DROP";
                                            case 16908375:
                                                return "ACTION_DRAG_CANCEL";
                                            default:
                                                return "ACTION_UNKNOWN";
                                        }
                                }
                        }
                }
            }
            return "ACTION_CLEAR_FOCUS";
        }
        return "ACTION_FOCUS";
    }

    public final void A() {
        this.a.setFocusable(true);
    }

    public final void B() {
        Bundle a = a();
        if (a != null) {
            a.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (a.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-67108865)) | 67108864);
        }
    }

    public final Bundle a() {
        return this.a.getExtras();
    }

    public final CharSequence c() {
        return this.a.getClassName();
    }

    public final CharSequence d() {
        return this.a.getContentDescription();
    }

    public final CharSequence e() {
        if (!C("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty()) {
            List C = C("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
            List C2 = C("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
            List C3 = C("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
            List C4 = C("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
            AccessibilityNodeInfo accessibilityNodeInfo = this.a;
            SpannableString spannableString = new SpannableString(TextUtils.substring(accessibilityNodeInfo.getText(), 0, accessibilityNodeInfo.getText().length()));
            for (int i = 0; i < C.size(); i++) {
                spannableString.setSpan(new xo(((Integer) C4.get(i)).intValue(), this, a().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) C.get(i)).intValue(), ((Integer) C2.get(i)).intValue(), ((Integer) C3.get(i)).intValue());
            }
            return spannableString;
        }
        return this.a.getText();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof xq)) {
            return false;
        }
        xq xqVar = (xq) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (accessibilityNodeInfo == null) {
            if (xqVar.a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(xqVar.a)) {
            return false;
        }
        if (this.c == xqVar.c && this.b == xqVar.b) {
            return true;
        }
        return false;
    }

    public final void g(int i) {
        this.a.addAction(i);
    }

    public final void h(xp xpVar) {
        this.a.addAction((AccessibilityNodeInfo.AccessibilityAction) xpVar.k);
    }

    public final int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    @Deprecated
    public final void i(Rect rect) {
        this.a.getBoundsInParent(rect);
    }

    public final void j(Rect rect) {
        this.a.getBoundsInScreen(rect);
    }

    public final void k(boolean z) {
        this.a.setAccessibilityFocused(z);
    }

    @Deprecated
    public final void l(Rect rect) {
        this.a.setBoundsInParent(rect);
    }

    public final void m(Rect rect) {
        this.a.setBoundsInScreen(rect);
    }

    public final void n(boolean z) {
        this.a.setCheckable(z);
    }

    public final void o(CharSequence charSequence) {
        this.a.setClassName(charSequence);
    }

    public final void p(boolean z) {
        this.a.setClickable(z);
    }

    public final void q(Object obj) {
        this.a.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) ((bdx) obj).a);
    }

    public final void r(CharSequence charSequence) {
        this.a.setContentDescription(charSequence);
    }

    public final void s(boolean z) {
        this.a.setHeading(z);
    }

    public final void t(boolean z) {
        this.a.setScrollable(z);
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        i(rect);
        rect.toString();
        sb.append("; boundsInParent: ".concat(rect.toString()));
        j(rect);
        rect.toString();
        sb.append("; boundsInScreen: ".concat(rect.toString()));
        this.a.getBoundsInWindow(rect);
        rect.toString();
        sb.append("; boundsInWindow: ".concat(rect.toString()));
        sb.append("; packageName: ");
        sb.append(this.a.getPackageName());
        sb.append("; className: ");
        sb.append(c());
        sb.append("; text: ");
        sb.append(e());
        sb.append("; error: ");
        sb.append(this.a.getError());
        sb.append("; maxTextLength: ");
        sb.append(this.a.getMaxTextLength());
        sb.append("; stateDescription: ");
        sb.append(this.a.getStateDescription());
        sb.append("; contentDescription: ");
        sb.append(d());
        sb.append("; tooltipText: ");
        sb.append(this.a.getTooltipText());
        sb.append("; viewIdResName: ");
        sb.append(this.a.getViewIdResourceName());
        sb.append("; uniqueId: ");
        sb.append(this.a.getUniqueId());
        sb.append("; checkable: ");
        sb.append(this.a.isCheckable());
        sb.append("; checked: ");
        sb.append(v());
        sb.append("; focusable: ");
        sb.append(x());
        sb.append("; focused: ");
        sb.append(this.a.isFocused());
        sb.append("; selected: ");
        sb.append(this.a.isSelected());
        sb.append("; clickable: ");
        sb.append(this.a.isClickable());
        sb.append("; longClickable: ");
        sb.append(this.a.isLongClickable());
        sb.append("; contextClickable: ");
        sb.append(this.a.isContextClickable());
        sb.append("; enabled: ");
        sb.append(w());
        sb.append("; password: ");
        sb.append(y());
        sb.append("; scrollable: " + z());
        sb.append("; containerTitle: ");
        sb.append(this.a.getContainerTitle());
        sb.append("; granularScrollingSupported: ");
        Bundle a = a();
        if (a == null || (a.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & 67108864) != 67108864) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append("; importantForAccessibility: ");
        sb.append(this.a.isImportantForAccessibility());
        sb.append("; visible: ");
        sb.append(this.a.isVisibleToUser());
        sb.append("; isTextSelectable: ");
        sb.append(this.a.isTextSelectable());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(this.a.isAccessibilityDataSensitive());
        sb.append("; [");
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new xp(actionList.get(i), 0, null, null, null));
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xp xpVar = (xp) arrayList.get(i2);
            String f = f(xpVar.a());
            if (f.equals("ACTION_UNKNOWN") && xpVar.b() != null) {
                f = xpVar.b().toString();
            }
            sb.append(f);
            if (i2 != arrayList.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public final void u(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public final boolean v() {
        return this.a.isChecked();
    }

    public final boolean w() {
        return this.a.isEnabled();
    }

    public final boolean x() {
        return this.a.isFocusable();
    }

    public final boolean y() {
        return this.a.isPassword();
    }

    public final boolean z() {
        return this.a.isScrollable();
    }
}
