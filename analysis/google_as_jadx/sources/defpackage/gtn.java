package defpackage;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.SearchView;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
import com.google.android.as.R;
import com.google.android.material.appbar.AppBarLayout;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.stream.Collectors;
import java.util.List;
import java.util.Map;
/* compiled from: PG */
/* renamed from: gtn  reason: default package */
/* loaded from: classes.dex */
public final class gtn extends gua {
    public static final lph a = fmg.a;
    private AutoTranslateSettingLanguageActivity ae;
    private in af;
    private String ag;
    public int b = 0;
    public AppBarLayout c;
    private gut d;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2 = this.l;
        this.b = bundle2.getInt("picker_launch_action", 0);
        this.ag = bundle2.getString("selected_language_name", "");
        ao();
        return layoutInflater.inflate(R.layout.auto_translate_selecte_target_fragment, viewGroup, false);
    }

    @Override // defpackage.ac
    public final void S(Menu menu, MenuInflater menuInflater) {
        menuInflater.inflate(R.menu.auto_translate_languages_menu, menu);
        MenuItem findItem = menu.findItem(R.id.language_search);
        findItem.setOnActionExpandListener(new gtl(this));
        SearchView searchView = (SearchView) findItem.getActionView();
        searchView.setMaxWidth(Integer.MAX_VALUE);
        searchView.setQueryHint(w().getString(R.string.search_hint));
        searchView.setOnQueryTextListener(new gtm());
        searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: gtg
            @Override // android.widget.SearchView.OnCloseListener
            public final boolean onClose() {
                ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "setupSearchMenu", 309, "AutoTranslateLanguageFragment.java")).s("setOnCloseListener");
                gtn.this.e(false);
                return false;
            }
        });
    }

    @Override // defpackage.ac
    public final void W(View view, Bundle bundle) {
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity = (AutoTranslateSettingLanguageActivity) D();
        this.ae = autoTranslateSettingLanguageActivity;
        this.d = autoTranslateSettingLanguageActivity.w;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "observeDataFromViewModel", 88, "AutoTranslateLanguageFragment.java")).v("viewModel: %s", this.d);
        this.c = this.ae.e().b;
        this.d.g.d(this, new abm() { // from class: gtj
            @Override // defpackage.abm
            public final void a(Object obj) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "downloadCompletedFillLanguages", 189, "AutoTranslateLanguageFragment.java")).v("downloadCompletedFillLanguages %b", bool);
            }
        });
        if (this.b == 0) {
            this.d.e.d(this, new abm(this) { // from class: gtk
                public final /* synthetic */ gtn a;

                {
                    this.a = this;
                }

                @Override // defpackage.abm
                public final void a(Object obj) {
                    boolean z;
                    int i = r2;
                    if (i != 0) {
                        if (i != 1) {
                            List list = (List) obj;
                            ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillSearchResult", 239, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Search result: Language count %d", list.size());
                            gtn gtnVar = this.a;
                            if (gtnVar.b == 1) {
                                list = (List) Collection.EL.stream(list).filter(new gth(1)).collect(Collectors.toCollection(new gti(1)));
                            }
                            gts gtsVar = (gts) ((RecyclerView) ((View) Objects.requireNonNull(gtnVar.P)).requireViewById(R.id.language_search_result)).m;
                            if (gtsVar != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            hgz.T(z);
                            ((gts) Objects.requireNonNull(gtsVar)).f(list, 1);
                            return;
                        }
                        List list2 = (List) obj;
                        ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillSupportedLanguageList", 202, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Supported languages: Language count %d", list2.size());
                        this.a.a(list2);
                        return;
                    }
                    List list3 = (List) obj;
                    ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillDownloadableLanguageList", 208, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Downloadable languages: Language count %d", list3.size());
                    this.a.a(list3);
                }
            });
        } else {
            this.d.f.d(this, new abm(this) { // from class: gtk
                public final /* synthetic */ gtn a;

                {
                    this.a = this;
                }

                @Override // defpackage.abm
                public final void a(Object obj) {
                    boolean z;
                    int i = r2;
                    if (i != 0) {
                        if (i != 1) {
                            List list = (List) obj;
                            ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillSearchResult", 239, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Search result: Language count %d", list.size());
                            gtn gtnVar = this.a;
                            if (gtnVar.b == 1) {
                                list = (List) Collection.EL.stream(list).filter(new gth(1)).collect(Collectors.toCollection(new gti(1)));
                            }
                            gts gtsVar = (gts) ((RecyclerView) ((View) Objects.requireNonNull(gtnVar.P)).requireViewById(R.id.language_search_result)).m;
                            if (gtsVar != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            hgz.T(z);
                            ((gts) Objects.requireNonNull(gtsVar)).f(list, 1);
                            return;
                        }
                        List list2 = (List) obj;
                        ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillSupportedLanguageList", 202, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Supported languages: Language count %d", list2.size());
                        this.a.a(list2);
                        return;
                    }
                    List list3 = (List) obj;
                    ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillDownloadableLanguageList", 208, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Downloadable languages: Language count %d", list3.size());
                    this.a.a(list3);
                }
            });
        }
        int i = 2;
        this.d.k.d(this, new abm(this) { // from class: gtk
            public final /* synthetic */ gtn a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                boolean z;
                int i2 = r2;
                if (i2 != 0) {
                    if (i2 != 1) {
                        List list = (List) obj;
                        ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillSearchResult", 239, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Search result: Language count %d", list.size());
                        gtn gtnVar = this.a;
                        if (gtnVar.b == 1) {
                            list = (List) Collection.EL.stream(list).filter(new gth(1)).collect(Collectors.toCollection(new gti(1)));
                        }
                        gts gtsVar = (gts) ((RecyclerView) ((View) Objects.requireNonNull(gtnVar.P)).requireViewById(R.id.language_search_result)).m;
                        if (gtsVar != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        hgz.T(z);
                        ((gts) Objects.requireNonNull(gtsVar)).f(list, 1);
                        return;
                    }
                    List list2 = (List) obj;
                    ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillSupportedLanguageList", 202, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Supported languages: Language count %d", list2.size());
                    this.a.a(list2);
                    return;
                }
                List list3 = (List) obj;
                ((lpe) ((lpe) gtn.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateLanguageFragment", "fillDownloadableLanguageList", 208, "AutoTranslateLanguageFragment.java")).t("AutoTranslateLanguageFragment: Downloadable languages: Language count %d", list3.size());
                this.a.a(list3);
            }
        });
        if (this.b == 0) {
            RecyclerView recyclerView = (RecyclerView) view.requireViewById(16908298);
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity2 = this.ae;
            gts gtsVar = new gts(autoTranslateSettingLanguageActivity2, autoTranslateSettingLanguageActivity2, 2, this.ag);
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity3 = this.ae;
            gts gtsVar2 = new gts(autoTranslateSettingLanguageActivity3, autoTranslateSettingLanguageActivity3, 2, this.ag);
            il ilVar = new il();
            ilVar.b();
            ilVar.a = 1;
            im a2 = ilVar.a();
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity4 = this.ae;
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity5 = this.ae;
            this.af = new in(a2, new gtf(autoTranslateSettingLanguageActivity4, autoTranslateSettingLanguageActivity4, 3, 0), gtsVar, new gtf(autoTranslateSettingLanguageActivity5, autoTranslateSettingLanguageActivity5, 4, 2), gtsVar2);
            recyclerView.V(new LinearLayoutManager());
            recyclerView.U(this.af);
        } else {
            RecyclerView recyclerView2 = (RecyclerView) view.requireViewById(16908298);
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity6 = this.ae;
            gts gtsVar3 = new gts(autoTranslateSettingLanguageActivity6, autoTranslateSettingLanguageActivity6, 1, this.ag);
            il ilVar2 = new il();
            ilVar2.b();
            ilVar2.a = 1;
            im a3 = ilVar2.a();
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity7 = this.ae;
            this.af = new in(a3, new gtf(autoTranslateSettingLanguageActivity7, autoTranslateSettingLanguageActivity7, 4, 0), gtsVar3);
            recyclerView2.V(new LinearLayoutManager());
            recyclerView2.U(this.af);
            i = 1;
        }
        RecyclerView recyclerView3 = (RecyclerView) view.requireViewById(R.id.language_search_result);
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity8 = this.ae;
        gts gtsVar4 = new gts(autoTranslateSettingLanguageActivity8, autoTranslateSettingLanguageActivity8, i, this.ag);
        gtsVar4.h = true;
        gtsVar4.o();
        recyclerView3.V(new LinearLayoutManager());
        recyclerView3.U(gtsVar4);
    }

    public final void a(List list) {
        if (this.b == 1) {
            ((gts) this.af.f().get(1)).f(list, 0);
            return;
        }
        Map map = (Map) Collection.EL.stream(list).collect(Collectors.partitioningBy(new gth(0), Collectors.toCollection(new gti(0))));
        ((gts) this.af.f().get(1)).f((List) Objects.requireNonNull((List) map.get(true)), 0);
        ((gts) this.af.f().get(3)).f((List) Objects.requireNonNull((List) map.get(false)), 0);
        ((gtf) this.af.f().get(0)).f(!((List) Objects.requireNonNull((List) map.get(true))).isEmpty());
    }

    public final void e(boolean z) {
        View requireViewById = ((View) Objects.requireNonNull(this.P)).requireViewById(16908298);
        View requireViewById2 = ((View) Objects.requireNonNull(this.P)).requireViewById(R.id.language_search_result);
        if (z) {
            requireViewById.setVisibility(8);
            requireViewById2.setVisibility(0);
            return;
        }
        requireViewById.setVisibility(0);
        requireViewById2.setVisibility(8);
    }
}
