package androidx.core.text;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.Html;
import android.text.Spanned;
@SuppressLint({"InlinedApi"})
/* loaded from: classes.dex */
public final class e {

    /* loaded from: classes.dex */
    static class a {
        static Spanned a(String str, int i10) {
            Spanned fromHtml;
            fromHtml = Html.fromHtml(str, i10);
            return fromHtml;
        }

        static Spanned b(String str, int i10, Html.ImageGetter imageGetter, Html.TagHandler tagHandler) {
            Spanned fromHtml;
            fromHtml = Html.fromHtml(str, i10, imageGetter, tagHandler);
            return fromHtml;
        }

        static String c(Spanned spanned, int i10) {
            String html;
            html = Html.toHtml(spanned, i10);
            return html;
        }
    }

    public static Spanned a(String str, int i10) {
        return Build.VERSION.SDK_INT >= 24 ? a.a(str, i10) : Html.fromHtml(str);
    }
}
