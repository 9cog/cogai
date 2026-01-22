package defpackage;

import android.view.View;
import android.view.ViewGroup;
/* compiled from: PG */
/* renamed from: wu  reason: default package */
/* loaded from: classes.dex */
final class wu extends ogp implements oft {
    public static final wu a = new wu();

    public wu() {
        super(1);
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        ViewGroup viewGroup;
        View view = (View) obj;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            return null;
        }
        return new ww(viewGroup, 1).a();
    }
}
