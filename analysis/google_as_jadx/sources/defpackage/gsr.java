package defpackage;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: gsr  reason: default package */
/* loaded from: classes.dex */
public final class gsr extends gtx {
    public static final lph a = fmg.a;
    private AutoTranslateSettingLanguageActivity ae;
    private String af;
    public int b = 6;
    public in c;
    private gut d;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2 = this.l;
        this.b = bundle2.getInt("picker_launch_action", 6);
        this.af = bundle2.getString("selected_language_name", "");
        return layoutInflater.inflate(R.layout.auto_translate_language_fragment, viewGroup, false);
    }

    @Override // defpackage.ac
    public final void W(View view, Bundle bundle) {
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity = (AutoTranslateSettingLanguageActivity) D();
        this.ae = autoTranslateSettingLanguageActivity;
        this.d = autoTranslateSettingLanguageActivity.w;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsLanguageFragment", "observeDataFromViewModel", 80, "AutoTranslateCaptionsLanguageFragment.java")).v("viewModel: %s", this.d);
        this.d.g.d(this, new abm(this) { // from class: gsq
            public final /* synthetic */ gsr a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                if (r2 != 0) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    ((lpe) ((lpe) gsr.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsLanguageFragment", "downloadCompletedFillLanguages", 159, "AutoTranslateCaptionsLanguageFragment.java")).v("downloadCompletedFillLanguages %b", bool);
                    this.a.a();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) gsr.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsLanguageFragment", "fillLanguageList", 172, "AutoTranslateCaptionsLanguageFragment.java")).t("AutoTranslateCaptionsLanguageFragment: Languages enabled for Live Caption: Language count %d", list.size());
                gsr gsrVar = this.a;
                if (gsrVar.b == 7) {
                    ((gts) gsrVar.c.f().get(1)).f(list, 0);
                    return;
                }
                Map map = (Map) Collection.EL.stream(list).collect(Collectors.partitioningBy(new Predicate() { // from class: gso
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ((gsf) obj2).e;
                    }
                }, Collectors.toCollection(new Supplier() { // from class: gsp
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                })));
                ((gts) gsrVar.c.f().get(1)).f((List) Objects.requireNonNull((List) map.get(true)), 0);
                ((gts) gsrVar.c.f().get(3)).f((List) Objects.requireNonNull((List) map.get(false)), 0);
                ((gtf) gsrVar.c.f().get(0)).f(!((List) Objects.requireNonNull((List) map.get(true))).isEmpty());
            }
        });
        this.d.j.d(this, new abm(this) { // from class: gsq
            public final /* synthetic */ gsr a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                if (r2 != 0) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    ((lpe) ((lpe) gsr.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsLanguageFragment", "downloadCompletedFillLanguages", 159, "AutoTranslateCaptionsLanguageFragment.java")).v("downloadCompletedFillLanguages %b", bool);
                    this.a.a();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) gsr.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsLanguageFragment", "fillLanguageList", 172, "AutoTranslateCaptionsLanguageFragment.java")).t("AutoTranslateCaptionsLanguageFragment: Languages enabled for Live Caption: Language count %d", list.size());
                gsr gsrVar = this.a;
                if (gsrVar.b == 7) {
                    ((gts) gsrVar.c.f().get(1)).f(list, 0);
                    return;
                }
                Map map = (Map) Collection.EL.stream(list).collect(Collectors.partitioningBy(new Predicate() { // from class: gso
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    public final /* synthetic */ Predicate negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        return ((gsf) obj2).e;
                    }
                }, Collectors.toCollection(new Supplier() { // from class: gsp
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                })));
                ((gts) gsrVar.c.f().get(1)).f((List) Objects.requireNonNull((List) map.get(true)), 0);
                ((gts) gsrVar.c.f().get(3)).f((List) Objects.requireNonNull((List) map.get(false)), 0);
                ((gtf) gsrVar.c.f().get(0)).f(!((List) Objects.requireNonNull((List) map.get(true))).isEmpty());
            }
        });
        if (this.b == 7) {
            RecyclerView recyclerView = (RecyclerView) view.requireViewById(16908298);
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity2 = this.ae;
            gts gtsVar = new gts(autoTranslateSettingLanguageActivity2, autoTranslateSettingLanguageActivity2, 6, this.af);
            il ilVar = new il();
            ilVar.b();
            ilVar.a = 1;
            im a2 = ilVar.a();
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity3 = this.ae;
            this.c = new in(a2, new gtf(autoTranslateSettingLanguageActivity3, autoTranslateSettingLanguageActivity3, 4, 0), gtsVar);
            recyclerView.V(new LinearLayoutManager());
            recyclerView.U(this.c);
        } else {
            RecyclerView recyclerView2 = (RecyclerView) view.requireViewById(16908298);
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity4 = this.ae;
            gts gtsVar2 = new gts(autoTranslateSettingLanguageActivity4, autoTranslateSettingLanguageActivity4, 9, this.af);
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity5 = this.ae;
            gts gtsVar3 = new gts(autoTranslateSettingLanguageActivity5, autoTranslateSettingLanguageActivity5, 9, this.af);
            il ilVar2 = new il();
            ilVar2.b();
            ilVar2.a = 1;
            im a3 = ilVar2.a();
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity6 = this.ae;
            AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity7 = this.ae;
            this.c = new in(a3, new gtf(autoTranslateSettingLanguageActivity6, autoTranslateSettingLanguageActivity6, 3, 0), gtsVar2, new gtf(autoTranslateSettingLanguageActivity7, autoTranslateSettingLanguageActivity7, 4, 2), gtsVar3);
            recyclerView2.V(new LinearLayoutManager());
            recyclerView2.U(this.c);
        }
        a();
    }

    public final void a() {
        int i = this.b;
        gut gutVar = this.d;
        if (i == 7) {
            gutVar.h();
        } else {
            gutVar.j();
        }
    }
}
