package defpackage;

import android.view.MenuItem;
/* compiled from: PG */
/* renamed from: gtl  reason: default package */
/* loaded from: classes.dex */
final class gtl implements MenuItem.OnActionExpandListener {
    final /* synthetic */ gtn a;

    public gtl(gtn gtnVar) {
        this.a = gtnVar;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment$1", "onMenuItemActionCollapse", 283, "AutoTranslateLanguageFragment.java")).s("onMenuItemActionCollapse");
        this.a.e(false);
        return true;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment$1", "onMenuItemActionExpand", 275, "AutoTranslateLanguageFragment.java")).s("onMenuItemActionExpand");
        this.a.c.j(false, false);
        this.a.e(true);
        return true;
    }
}
