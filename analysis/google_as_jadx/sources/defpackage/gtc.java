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
/* renamed from: gtc  reason: default package */
/* loaded from: classes.dex */
public final class gtc extends gtz {
    public static final lph a = fmg.a;
    private AutoTranslateSettingLanguageActivity ae;
    private String af;
    private String ag;
    private String ah;
    public in b;
    private int c = 2;
    private gut d;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2 = this.l;
        this.c = bundle2.getInt("picker_launch_action", 2);
        this.af = bundle2.getString("selected_language_name", "");
        this.ag = bundle2.getString("source_language_name", "");
        this.ah = bundle2.getString("target_language_name", "");
        return layoutInflater.inflate(R.layout.auto_translate_language_fragment, viewGroup, false);
    }

    @Override // defpackage.ac
    public final void W(View view, Bundle bundle) {
        int i;
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity = (AutoTranslateSettingLanguageActivity) D();
        this.ae = autoTranslateSettingLanguageActivity;
        this.d = autoTranslateSettingLanguageActivity.w;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateChatPickerFragment", "observeDataFromViewModel", 82, "AutoTranslateChatPickerFragment.java")).v("viewModel: %s", this.d);
        this.d.g.d(this, new abm() { // from class: gsy
            @Override // defpackage.abm
            public final void a(Object obj) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((lpe) ((lpe) gtc.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateChatPickerFragment", "downloadCompletedFillLanguages", 135, "AutoTranslateChatPickerFragment.java")).v("downloadCompletedFillLanguages %b", bool);
            }
        });
        this.d.i.d(this, new abm() { // from class: gsz
            @Override // defpackage.abm
            public final void a(Object obj) {
                List list = (List) obj;
                ((lpe) ((lpe) gtc.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateChatPickerFragment", "fillLanguageList", 144, "AutoTranslateChatPickerFragment.java")).t("AutoTranslateChatPickerFragment: Languages enabled for Chat Translate: Language count %d", list.size());
                Map map = (Map) Collection.EL.stream(list).collect(Collectors.partitioningBy(new Predicate() { // from class: gta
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
                        lph lphVar = gtc.a;
                        if (((gsf) obj2).b == 2) {
                            return true;
                        }
                        return false;
                    }
                }, Collectors.toCollection(new Supplier() { // from class: gtb
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                })));
                gtc gtcVar = gtc.this;
                ((gts) gtcVar.b.f().get(1)).f((List) Objects.requireNonNull((List) map.get(true)), 0);
                ((gts) gtcVar.b.f().get(3)).f((List) Objects.requireNonNull((List) map.get(false)), 0);
            }
        });
        int i2 = this.c;
        RecyclerView recyclerView = (RecyclerView) view.requireViewById(16908298);
        if (i2 == 3) {
            i = 4;
        } else {
            i = 3;
        }
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity2 = this.ae;
        gts gtsVar = new gts(autoTranslateSettingLanguageActivity2, autoTranslateSettingLanguageActivity2, i, this.af);
        if (i == 3) {
            gtsVar.v(this.ah);
        } else {
            gtsVar.v(this.ag);
        }
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity3 = this.ae;
        gts gtsVar2 = new gts(autoTranslateSettingLanguageActivity3, autoTranslateSettingLanguageActivity3, i, this.af);
        il ilVar = new il();
        ilVar.b();
        ilVar.a = 1;
        im a2 = ilVar.a();
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity4 = this.ae;
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity5 = this.ae;
        this.b = new in(a2, new gtf(autoTranslateSettingLanguageActivity4, autoTranslateSettingLanguageActivity4, 5, 0), gtsVar, new gtf(autoTranslateSettingLanguageActivity5, autoTranslateSettingLanguageActivity5, 4, 2), gtsVar2);
        recyclerView.V(new LinearLayoutManager());
        recyclerView.U(this.b);
    }
}
