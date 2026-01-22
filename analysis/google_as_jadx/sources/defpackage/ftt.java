package defpackage;

import android.app.assist.AssistContent;
import android.app.assist.AssistStructure;
import android.graphics.Matrix;
import android.os.Bundle;
import android.os.LocaleList;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import java.util.Arrays;
/* compiled from: PG */
/* renamed from: ftt  reason: default package */
/* loaded from: classes.dex */
public final class ftt implements ftn {
    private static final lph a = flr.a;

    static {
        int i = fts.a;
        lhz.J("android.widget.Image", "android.widget.ImageView");
        int i2 = fts.a;
        int i3 = fts.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0735  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x080c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0824  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x08c7 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c(AssistStructure.ViewNode viewNode, String str) {
        Matrix transformation;
        float elevation;
        CharSequence contentDescription;
        CharSequence text;
        String webDomain;
        ViewStructure.HtmlInfo htmlInfo;
        LocaleList localeList;
        String hint;
        Bundle extras;
        AutofillId autofillId;
        int childCount;
        lph lphVar = a;
        ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 299, "AssistParserImpl.java")).v("%s", str + "View [" + viewNode.getLeft() + "," + viewNode.getTop() + " " + viewNode.getWidth() + "x" + viewNode.getHeight() + "] " + viewNode.getClassName());
        int id = viewNode.getId();
        if (id != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append("  ID: #");
            sb.append(Integer.toHexString(id));
            String idEntry = viewNode.getIdEntry();
            if (idEntry != null) {
                String idType = viewNode.getIdType();
                String idPackage = viewNode.getIdPackage();
                sb.append(" ");
                sb.append(idPackage);
                sb.append(":");
                sb.append(idType);
                sb.append("/");
                sb.append(idEntry);
            }
            ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 330, "AssistParserImpl.java")).v("%s", sb);
        }
        int scrollX = viewNode.getScrollX();
        int scrollY = viewNode.getScrollY();
        if (scrollX == 0) {
            if (scrollY != 0) {
                scrollX = 0;
            }
            transformation = viewNode.getTransformation();
            if (transformation != null) {
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 339, "AssistParserImpl.java")).v("%s", str + "  Transformation: " + transformation.toString());
            }
            elevation = viewNode.getElevation();
            if (elevation != 0.0f) {
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 343, "AssistParserImpl.java")).v("%s", str + "  Elevation: " + elevation);
            }
            if (viewNode.getAlpha() != 0.0f) {
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 347, "AssistParserImpl.java")).v("%s", str + "  Alpha: " + elevation);
            }
            if (viewNode.getContentDescription() != null) {
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 351, "AssistParserImpl.java")).v("%s", str + "  Content description: " + contentDescription.toString());
            }
            text = viewNode.getText();
            if (text != null) {
                String charSequence = text.toString();
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 359, "AssistParserImpl.java")).v("%s", str + "  Text (sel " + viewNode.getTextSelectionStart() + "-" + viewNode.getTextSelectionEnd() + "): " + charSequence);
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 370, "AssistParserImpl.java")).v("%s", str + "  Text size: " + viewNode.getTextSize() + " , style: #" + viewNode.getTextStyle());
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 375, "AssistParserImpl.java")).v("%s", str + "  Text color fg: #" + Integer.toHexString(viewNode.getTextColor()) + ", bg: #" + Integer.toHexString(viewNode.getTextBackgroundColor()));
                int inputType = viewNode.getInputType();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("  Input type: ");
                sb2.append(inputType);
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 382, "AssistParserImpl.java")).v("%s", sb2.toString());
                if (viewNode.getIdEntry() != null) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 384, "AssistParserImpl.java")).v("%s", str + "  Id Entry: " + viewNode.getIdEntry());
                }
                if (viewNode.getWebDomain() != null) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 387, "AssistParserImpl.java")).v("%s", str + "  Web Domain: " + viewNode.getWebDomain());
                }
                if (viewNode.getId() != -1) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 390, "AssistParserImpl.java")).v("%s", str + "  ID: " + viewNode.getId());
                }
                if (viewNode.getClassName() != null) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 393, "AssistParserImpl.java")).v("%s", str + "  Class Name: " + viewNode.getClassName());
                }
                if (viewNode.getClass() != null) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 396, "AssistParserImpl.java")).v("%s", str + "  Class: " + String.valueOf(viewNode.getClass()));
                }
                if (viewNode.getContentDescription() != null) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 401, "AssistParserImpl.java")).v("%s", str + "  Content Description: " + String.valueOf(viewNode.getContentDescription()));
                }
                ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 403, "AssistParserImpl.java")).v("%s", str + "  Elevation: " + viewNode.getElevation());
                if (viewNode.getMaxTextEms() > 0) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 405, "AssistParserImpl.java")).v("%s", str + "  Max Text (ems): " + viewNode.getMaxTextEms());
                }
                if (viewNode.getMinTextEms() > 0) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 408, "AssistParserImpl.java")).v("%s", str + "  Min Text (ems): " + viewNode.getMinTextEms());
                }
                if (viewNode.getScrollX() != 0) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 411, "AssistParserImpl.java")).v("%s", str + "  Scroll X: " + viewNode.getScrollX());
                }
                if (viewNode.getScrollY() != 0) {
                    ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 414, "AssistParserImpl.java")).v("%s", str + "  Scroll Y: " + viewNode.getScrollY());
                }
                int[] textLineBaselines = viewNode.getTextLineBaselines();
                if (textLineBaselines != null && textLineBaselines.length > 0) {
                    for (int i = 0; i < textLineBaselines.length; i++) {
                        ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 422, "AssistParserImpl.java")).v("%s", str + "  BASELINE " + i + ": " + textLineBaselines[i]);
                    }
                }
                int[] textLineCharOffsets = viewNode.getTextLineCharOffsets();
                if (textLineCharOffsets != null && textLineCharOffsets.length > 0) {
                    for (int i2 = 0; i2 < textLineCharOffsets.length; i2++) {
                        ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 433, "AssistParserImpl.java")).v("%s", str + "  CHAROFFSET " + i2 + ": " + textLineCharOffsets[i2]);
                    }
                }
                if (viewNode.isLongClickable()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 445, "AssistParserImpl.java")).v("%s", str + "  Is Long Clickable: " + viewNode.isLongClickable());
                }
                if (viewNode.isAssistBlocked()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 448, "AssistParserImpl.java")).v("%s", str + "  Is AssistBlocked: " + viewNode.isAssistBlocked());
                }
                if (viewNode.isAccessibilityFocused()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 453, "AssistParserImpl.java")).v("%s", str + "  Is Accessibility Focused: " + viewNode.isAccessibilityFocused());
                }
                if (viewNode.isActivated()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 456, "AssistParserImpl.java")).v("%s", str + "  Is Activated: " + viewNode.isActivated());
                }
                if (viewNode.isCheckable()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 459, "AssistParserImpl.java")).v("%s", str + "  Is Checkable: " + viewNode.isCheckable());
                }
                if (viewNode.isChecked()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 462, "AssistParserImpl.java")).v("%s", str + "  Is Checked: " + viewNode.isChecked());
                }
                if (!viewNode.isEnabled()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 466, "AssistParserImpl.java")).v("%s", str + "  Is Enabled: " + viewNode.isEnabled());
                }
                if (viewNode.isFocusable()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 469, "AssistParserImpl.java")).v("%s", str + "  Is Focusable: " + viewNode.isFocusable());
                }
                if (viewNode.isFocused()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 472, "AssistParserImpl.java")).v("%s", str + "  Is Focused: " + viewNode.isFocused());
                }
                if (viewNode.isOpaque()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 475, "AssistParserImpl.java")).v("%s", str + "  Is Opaque: " + viewNode.isOpaque());
                }
                if (viewNode.isSelected()) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 478, "AssistParserImpl.java")).v("%s", str + "  Is Selected: " + viewNode.isSelected());
                }
                if (viewNode.getTextIdEntry() != null) {
                    ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 481, "AssistParserImpl.java")).v("%s", str + "  Resource id: " + viewNode.getTextIdEntry());
                }
            }
            webDomain = viewNode.getWebDomain();
            if (webDomain != null) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 486, "AssistParserImpl.java")).v("%s", a.ap(webDomain, str, "  Web domain: "));
            }
            htmlInfo = viewNode.getHtmlInfo();
            if (htmlInfo != null) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 492, "AssistParserImpl.java")).v("%s", str + "  HtmlInfo: tag=" + htmlInfo.getTag() + ", attr=" + String.valueOf(htmlInfo.getAttributes()));
            }
            localeList = viewNode.getLocaleList();
            if (localeList != null) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 502, "AssistParserImpl.java")).v("%s", str + "  LocaleList: " + localeList.toString());
            }
            hint = viewNode.getHint();
            if (hint != null) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 506, "AssistParserImpl.java")).v("%s", a.ap(hint, str, "  Hint: "));
            }
            extras = viewNode.getExtras();
            if (extras != null) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 510, "AssistParserImpl.java")).v("%s", str + "  Extras: " + extras.toString());
            }
            if (viewNode.isAssistBlocked()) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 513, "AssistParserImpl.java")).v("%s", str.concat("  BLOCKED"));
            }
            autofillId = viewNode.getAutofillId();
            if (autofillId != null) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 517, "AssistParserImpl.java")).v("%s", str.concat(" NO autofill ID"));
            } else {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 521, "AssistParserImpl.java")).v("%s", str + "Autofill info: id= " + autofillId.toString() + ", type=" + viewNode.getAutofillType() + ", options=" + Arrays.toString(viewNode.getAutofillOptions()) + ", hints=" + Arrays.toString(viewNode.getAutofillHints()) + ", value=" + String.valueOf(viewNode.getAutofillValue()) + ", importantFor=" + viewNode.getImportantForAutofill());
            }
            childCount = viewNode.getChildCount();
            if (childCount <= 0) {
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 539, "AssistParserImpl.java")).v("%s", str.concat("  Children:"));
                for (int i3 = 0; i3 < childCount; i3++) {
                    c(viewNode.getChildAt(i3), str.concat("++"));
                }
                return;
            }
            return;
        }
        ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printViewNode", 335, "AssistParserImpl.java")).v("%s", str + "  Scroll: " + scrollX + "," + scrollY);
        transformation = viewNode.getTransformation();
        if (transformation != null) {
        }
        elevation = viewNode.getElevation();
        if (elevation != 0.0f) {
        }
        if (viewNode.getAlpha() != 0.0f) {
        }
        if (viewNode.getContentDescription() != null) {
        }
        text = viewNode.getText();
        if (text != null) {
        }
        webDomain = viewNode.getWebDomain();
        if (webDomain != null) {
        }
        htmlInfo = viewNode.getHtmlInfo();
        if (htmlInfo != null) {
        }
        localeList = viewNode.getLocaleList();
        if (localeList != null) {
        }
        hint = viewNode.getHint();
        if (hint != null) {
        }
        extras = viewNode.getExtras();
        if (extras != null) {
        }
        if (viewNode.isAssistBlocked()) {
        }
        autofillId = viewNode.getAutofillId();
        if (autofillId != null) {
        }
        childCount = viewNode.getChildCount();
        if (childCount <= 0) {
        }
    }

    @Override // defpackage.ftn
    public final AssistStructure a(Bundle bundle) {
        boolean z;
        AssistStructure assistStructure = (AssistStructure) bundle.getParcelable("structure");
        if (assistStructure == null) {
            ((lpe) ((lpe) a.h()).j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "parseBundle", 143, "AssistParserImpl.java")).s("Unable to obtain assist structure (empty).");
            return null;
        }
        lph lphVar = a;
        ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "parseBundle", 149, "AssistParserImpl.java")).u("Acquisition duration (ms) = %d", assistStructure.getAcquisitionEndTime() - assistStructure.getAcquisitionStartTime());
        AssistContent assistContent = (AssistContent) bundle.getParcelable("content");
        Bundle bundle2 = (Bundle) bundle.getParcelable("data");
        lpe lpeVar = (lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "parseBundle", 157, "AssistParserImpl.java");
        boolean z2 = true;
        if (assistContent != null) {
            z = true;
        } else {
            z = false;
        }
        if (bundle2 == null) {
            z2 = false;
        }
        lpeVar.J("Assist structure present; content present? %s data present? %s", z, z2);
        return assistStructure;
    }

    @Override // defpackage.ftn
    public final Cfor b(AssistStructure assistStructure) {
        String className;
        ftz ftzVar;
        mns createBuilder = Cfor.a.createBuilder();
        long acquisitionStartTime = assistStructure.getAcquisitionStartTime();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        Cfor cfor = (Cfor) createBuilder.b;
        cfor.b |= 1;
        cfor.c = acquisitionStartTime;
        long acquisitionEndTime = assistStructure.getAcquisitionEndTime();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        Cfor cfor2 = (Cfor) createBuilder.b;
        cfor2.b |= 2;
        cfor2.d = acquisitionEndTime;
        boolean isHomeActivity = assistStructure.isHomeActivity();
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        Cfor cfor3 = (Cfor) createBuilder.b;
        cfor3.b |= 4;
        cfor3.e = isHomeActivity;
        String A = doz.A(assistStructure);
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        Cfor cfor4 = (Cfor) createBuilder.b;
        A.getClass();
        cfor4.b |= 16;
        cfor4.h = A;
        if (assistStructure.getActivityComponent() == null) {
            className = "";
        } else {
            className = assistStructure.getActivityComponent().getClassName();
        }
        if (!createBuilder.b.isMutable()) {
            createBuilder.o();
        }
        Cfor cfor5 = (Cfor) createBuilder.b;
        className.getClass();
        cfor5.b |= 32;
        cfor5.i = className;
        String A2 = doz.A(assistStructure);
        if ("com.android.chrome".equals(A2)) {
            ftzVar = new ftv(assistStructure);
        } else if ("com.google.android.keep".equals(A2)) {
            ftzVar = new ftx(assistStructure);
        } else if ("com.google.android.youtube".equals(A2)) {
            ftzVar = new fud(assistStructure);
        } else {
            ftzVar = fty.a;
        }
        for (int i = 0; i < assistStructure.getWindowNodeCount(); i++) {
            AssistStructure.WindowNode windowNodeAt = assistStructure.getWindowNodeAt(i);
            mns createBuilder2 = fot.a.createBuilder();
            int displayId = windowNodeAt.getDisplayId();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fot fotVar = (fot) createBuilder2.b;
            fotVar.b |= 1;
            fotVar.c = displayId;
            fos a2 = ftzVar.a(windowNodeAt.getRootViewNode(), windowNodeAt.getLeft(), windowNodeAt.getTop());
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fot fotVar2 = (fot) createBuilder2.b;
            a2.getClass();
            fotVar2.d = a2;
            fotVar2.b |= 2;
            int left = windowNodeAt.getLeft();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fot fotVar3 = (fot) createBuilder2.b;
            fotVar3.b |= 4;
            fotVar3.e = left;
            int top = windowNodeAt.getTop();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fot fotVar4 = (fot) createBuilder2.b;
            fotVar4.b |= 8;
            fotVar4.f = top;
            int width = windowNodeAt.getWidth();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fot fotVar5 = (fot) createBuilder2.b;
            fotVar5.b |= 16;
            fotVar5.g = width;
            int height = windowNodeAt.getHeight();
            if (!createBuilder2.b.isMutable()) {
                createBuilder2.o();
            }
            fot fotVar6 = (fot) createBuilder2.b;
            fotVar6.b |= 32;
            fotVar6.h = height;
            if (!createBuilder.b.isMutable()) {
                createBuilder.o();
            }
            Cfor cfor6 = (Cfor) createBuilder.b;
            fot fotVar7 = (fot) createBuilder2.m();
            fotVar7.getClass();
            cfor6.a();
            cfor6.f.add(fotVar7);
        }
        lph lphVar = a;
        if (((lpe) lphVar.e()).S()) {
            ((lpe) lphVar.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printAssistStructure", 249, "AssistParserImpl.java")).N("Start time: %d, end time: %d, diff (ms) : %d, isHomeActivity: %b, component name = %s, windowCount = %d", Long.valueOf(assistStructure.getAcquisitionStartTime()), Long.valueOf(assistStructure.getAcquisitionEndTime()), Long.valueOf(assistStructure.getAcquisitionEndTime() - assistStructure.getAcquisitionStartTime()), Boolean.valueOf(assistStructure.isHomeActivity()), assistStructure.getActivityComponent(), Integer.valueOf(assistStructure.getWindowNodeCount()));
            for (int i2 = 0; i2 < assistStructure.getWindowNodeCount(); i2++) {
                AssistStructure.WindowNode windowNodeAt2 = assistStructure.getWindowNodeAt(i2);
                ((lpe) a.m().j("com/google/android/apps/miphone/aiai/matchmaker/parser/assistparser/AssistParserImpl", "printWindow", 266, "AssistParserImpl.java")).v("%s", "Window #" + i2 + " [" + windowNodeAt2.getLeft() + "," + windowNodeAt2.getTop() + " " + windowNodeAt2.getWidth() + "x" + windowNodeAt2.getHeight() + "] " + String.valueOf(windowNodeAt2.getTitle()) + "; display id : " + windowNodeAt2.getDisplayId());
                AssistStructure.ViewNode rootViewNode = windowNodeAt2.getRootViewNode();
                if (rootViewNode != null) {
                    c(rootViewNode, "+");
                }
            }
        }
        return (Cfor) createBuilder.m();
    }
}
