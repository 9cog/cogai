package defpackage;

import android.app.assist.AssistStructure;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import j$.util.DesugarArrays;
import j$.util.function.Function$CC;
import j$.util.stream.Stream;
import java.util.function.Function;
/* compiled from: PG */
/* renamed from: ere  reason: default package */
/* loaded from: classes.dex */
public final class ere extends brb {
    public static final /* synthetic */ int b = 0;
    private final AssistStructure.ViewNode c;
    private final long d;
    private String e;

    public ere(AssistStructure.ViewNode viewNode, long j) {
        this.c = viewNode;
        this.d = j;
    }

    private static String T(String str) {
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // defpackage.brb
    public final String A() {
        AssistStructure.ViewNode viewNode = this.c;
        return dph.n(viewNode.getAutofillValue(), viewNode.getAutofillType());
    }

    @Override // defpackage.brb
    public final String B() {
        return this.c.getClassName();
    }

    @Override // defpackage.brb
    public final String C() {
        return this.c.getHint();
    }

    @Override // defpackage.brb
    public final String D() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.c.getId() != -1) {
            if (TextUtils.isEmpty(this.c.getIdPackage()) && TextUtils.isEmpty(this.c.getIdType()) && TextUtils.isEmpty(this.c.getIdEntry())) {
                sb.append('{');
                sb.append(this.c.getId());
                sb.append('}');
            } else {
                sb.append(T(this.c.getIdPackage()));
                sb.append('/');
                sb.append(T(this.c.getIdType()));
                sb.append(':');
                sb.append(T(this.c.getIdEntry()));
            }
        }
        String sb2 = sb.toString();
        this.e = sb2;
        return sb2;
    }

    @Override // defpackage.brb
    public final String E() {
        return this.c.getTextIdEntry();
    }

    @Override // defpackage.brb
    public final boolean F() {
        return this.c.isAccessibilityFocused();
    }

    @Override // defpackage.brb
    public final boolean G() {
        return this.c.isActivated();
    }

    @Override // defpackage.brb
    public final boolean H() {
        return this.c.isAssistBlocked();
    }

    @Override // defpackage.brb
    public final boolean I() {
        return this.c.isCheckable();
    }

    @Override // defpackage.brb
    public final boolean J() {
        return this.c.isChecked();
    }

    @Override // defpackage.brb
    public final boolean K() {
        return this.c.isClickable();
    }

    @Override // defpackage.brb
    public final boolean L() {
        return this.c.isContextClickable();
    }

    @Override // defpackage.brb
    public final boolean M() {
        return this.c.isEnabled();
    }

    @Override // defpackage.brb
    public final boolean N() {
        return this.c.isFocusable();
    }

    @Override // defpackage.brb
    public final boolean O() {
        return this.c.isFocused();
    }

    @Override // defpackage.brb
    public final boolean P() {
        return this.c.isLongClickable();
    }

    @Override // defpackage.brb
    public final boolean Q() {
        return this.c.isOpaque();
    }

    @Override // defpackage.brb
    public final boolean R() {
        return this.c.isSelected();
    }

    @Override // defpackage.brb
    public final boolean S() {
        if (this.c.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // defpackage.brb
    public final float a() {
        return this.c.getTextSize();
    }

    @Override // defpackage.brb
    public final int b() {
        return this.c.getAutofillType();
    }

    @Override // defpackage.brb
    public final int c() {
        return this.c.getHeight();
    }

    @Override // defpackage.brb
    public final int d() {
        return this.c.getInputType();
    }

    @Override // defpackage.brb
    public final int e() {
        return this.c.getLeft();
    }

    @Override // defpackage.brb
    public final int f() {
        return this.c.getMaxTextEms();
    }

    @Override // defpackage.brb
    public final int g() {
        return this.c.getMaxTextLength();
    }

    @Override // defpackage.brb
    public final int h() {
        return this.c.getMinTextEms();
    }

    @Override // defpackage.brb
    public final int i() {
        return this.c.getScrollX();
    }

    @Override // defpackage.brb
    public final int j() {
        return this.c.getScrollY();
    }

    @Override // defpackage.brb
    public final int k() {
        return this.c.getTextBackgroundColor();
    }

    @Override // defpackage.brb
    public final int l() {
        return this.c.getTextColor();
    }

    @Override // defpackage.brb
    public final int m() {
        return this.c.getTextSelectionEnd();
    }

    @Override // defpackage.brb
    public final int n() {
        return this.c.getTextSelectionStart();
    }

    @Override // defpackage.brb
    public final int o() {
        return this.c.getTextStyle();
    }

    @Override // defpackage.brb
    public final int p() {
        return this.c.getTop();
    }

    @Override // defpackage.brb
    public final int q() {
        return this.c.getWidth();
    }

    @Override // defpackage.brb
    public final long r() {
        return this.d;
    }

    @Override // defpackage.brb
    public final Bundle s() {
        return this.c.getExtras();
    }

    @Override // defpackage.brb
    public final LocaleList t() {
        return this.c.getLocaleList();
    }

    @Override // defpackage.brb
    public final lgq u() {
        String[] autofillHints = this.c.getAutofillHints();
        if (autofillHints == null) {
            int i = lgq.d;
            return lmc.a;
        }
        return lgq.l(autofillHints);
    }

    @Override // defpackage.brb
    public final lgq v() {
        CharSequence[] autofillOptions = this.c.getAutofillOptions();
        if (autofillOptions != null && autofillOptions.length != 0) {
            Stream map = DesugarArrays.stream(autofillOptions).map(new Function() { // from class: erd
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo39andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    int i = ere.b;
                    return ((CharSequence) obj).toString();
                }

                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            int i = lgq.d;
            return (lgq) map.collect(led.a);
        }
        int i2 = lgq.d;
        return lmc.a;
    }

    @Override // defpackage.brb
    public final lgq w() {
        int i = us.a;
        String[] receiveContentMimeTypes = this.c.getReceiveContentMimeTypes();
        if (receiveContentMimeTypes == null) {
            int i2 = lgq.d;
            return lmc.a;
        }
        return lgq.l(receiveContentMimeTypes);
    }

    @Override // defpackage.brb
    public final lxo x() {
        int[] textLineBaselines = this.c.getTextLineBaselines();
        if (textLineBaselines == null) {
            return lxo.a;
        }
        return lxo.b(textLineBaselines);
    }

    @Override // defpackage.brb
    public final lxo y() {
        int[] textLineCharOffsets = this.c.getTextLineCharOffsets();
        if (textLineCharOffsets == null) {
            return lxo.a;
        }
        return lxo.b(textLineCharOffsets);
    }

    @Override // defpackage.brb
    public final CharSequence z() {
        return this.c.getContentDescription();
    }
}
