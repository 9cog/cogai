package defpackage;

import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.apps.miphone.aiai.translate.settings.settingsui.AutoTranslateSettingLanguageActivity;
import com.google.android.as.R;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
/* compiled from: PG */
/* renamed from: gsx  reason: default package */
/* loaded from: classes.dex */
public final class gsx extends gty {
    public static final lph a = fmg.a;
    public String ae;
    public String af;
    private gut ah;
    public AutoTranslateSettingLanguageActivity c;
    public in d;
    public int b = 4;
    public boolean ag = false;

    @Override // defpackage.ac
    public final View H(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2 = this.l;
        this.b = bundle2.getInt("picker_launch_action", 4);
        this.ae = bundle2.getString("selected_language_name", "");
        this.af = bundle2.getString("preselected_for_download_language_name", "");
        if (bundle != null) {
            this.ag = bundle.getBoolean("did_preselect_language_name", false);
        }
        return layoutInflater.inflate(R.layout.auto_translate_language_fragment, viewGroup, false);
    }

    @Override // defpackage.ac
    public final void W(View view, Bundle bundle) {
        int i;
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity = (AutoTranslateSettingLanguageActivity) D();
        this.c = autoTranslateSettingLanguageActivity;
        this.ah = autoTranslateSettingLanguageActivity.w;
        ((lpe) ((lpe) a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsPickerFragment", "observeDataFromViewModel", 96, "AutoTranslateCaptionsPickerFragment.java")).v("viewModel: %s", this.ah);
        this.ah.g.d(this, new abm(this) { // from class: gss
            public final /* synthetic */ gsx a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                if (r2 != 0) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    ((lpe) ((lpe) gsx.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsPickerFragment", "downloadCompletedFillLanguages", 145, "AutoTranslateCaptionsPickerFragment.java")).v("downloadCompletedFillLanguages %b", bool);
                    this.a.a();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) gsx.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsPickerFragment", "fillLanguageList", 158, "AutoTranslateCaptionsPickerFragment.java")).t("AutoTranslateCaptionsPickerFragment: Languages enabled for Live Caption: Language count %d", list.size());
                final gsx gsxVar = this.a;
                if (gsxVar.b == 4) {
                    Map map = (Map) Collection.EL.stream(list).collect(Collectors.partitioningBy(new Predicate() { // from class: gsu
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            if (r2 != 0) {
                                return Predicate$CC.$default$and(this, predicate);
                            }
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            if (r2 != 0) {
                                return Predicate$CC.$default$negate(this);
                            }
                            return Predicate$CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            if (r2 != 0) {
                                return Predicate$CC.$default$or(this, predicate);
                            }
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            if (r2 != 0) {
                                return gsxVar.af.equals(((gsf) obj2).a);
                            }
                            return TextUtils.equals(((gsf) obj2).a, gsxVar.ae);
                        }
                    }, Collectors.toCollection(new Supplier() { // from class: gsv
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new ArrayList();
                        }
                    })));
                    ((gts) gsxVar.d.f().get(1)).f((List) Objects.requireNonNull((List) map.get(true)), 0);
                    ((gts) gsxVar.d.f().get(3)).f((List) Objects.requireNonNull((List) map.get(false)), 0);
                    if (!gsxVar.af.isEmpty() && !gsxVar.ag) {
                        Collection.EL.stream(list).filter(new Predicate() { // from class: gsu
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                if (r2 != 0) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            public final /* synthetic */ Predicate negate() {
                                if (r2 != 0) {
                                    return Predicate$CC.$default$negate(this);
                                }
                                return Predicate$CC.$default$negate(this);
                            }

                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                if (r2 != 0) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj2) {
                                if (r2 != 0) {
                                    return gsxVar.af.equals(((gsf) obj2).a);
                                }
                                return TextUtils.equals(((gsf) obj2).a, gsxVar.ae);
                            }
                        }).findAny().ifPresent(new Consumer() { // from class: gst
                            /* JADX WARN: Type inference failed for: r1v2, types: [cji, java.lang.Object] */
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj2) {
                                gsx gsxVar2 = gsx.this;
                                gsxVar2.ag = true;
                                AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity2 = gsxVar2.c;
                                autoTranslateSettingLanguageActivity2.t.isPresent();
                                gsn aw = gsn.aw((gsf) obj2, autoTranslateSettingLanguageActivity2.t.get().U());
                                aw.az(R.string.label_cancel, new gtu(autoTranslateSettingLanguageActivity2, 1));
                                aw.aA(R.string.label_download, new gtu(autoTranslateSettingLanguageActivity2, 0));
                                aw.aB(autoTranslateSettingLanguageActivity2);
                            }

                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        return;
                    }
                    return;
                }
                Map map2 = (Map) Collection.EL.stream(list).collect(Collectors.partitioningBy(new Predicate() { // from class: gsw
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
                }, Collectors.toCollection(new Supplier() { // from class: gsv
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                })));
                ((gts) gsxVar.d.f().get(1)).f((List) Objects.requireNonNull((List) map2.get(true)), 0);
                ((gts) gsxVar.d.f().get(3)).f((List) Objects.requireNonNull((List) map2.get(false)), 0);
                ((gtf) gsxVar.d.f().get(0)).f(!((List) Objects.requireNonNull((List) map2.get(true))).isEmpty());
            }
        });
        this.ah.j.d(this, new abm(this) { // from class: gss
            public final /* synthetic */ gsx a;

            {
                this.a = this;
            }

            @Override // defpackage.abm
            public final void a(Object obj) {
                if (r2 != 0) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    ((lpe) ((lpe) gsx.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsPickerFragment", "downloadCompletedFillLanguages", 145, "AutoTranslateCaptionsPickerFragment.java")).v("downloadCompletedFillLanguages %b", bool);
                    this.a.a();
                    return;
                }
                List list = (List) obj;
                ((lpe) ((lpe) gsx.a.f()).j("com/google/android/apps/miphone/aiai/translate/settings/settingsui/AutoTranslateCaptionsPickerFragment", "fillLanguageList", 158, "AutoTranslateCaptionsPickerFragment.java")).t("AutoTranslateCaptionsPickerFragment: Languages enabled for Live Caption: Language count %d", list.size());
                final gsx gsxVar = this.a;
                if (gsxVar.b == 4) {
                    Map map = (Map) Collection.EL.stream(list).collect(Collectors.partitioningBy(new Predicate() { // from class: gsu
                        public final /* synthetic */ Predicate and(Predicate predicate) {
                            if (r2 != 0) {
                                return Predicate$CC.$default$and(this, predicate);
                            }
                            return Predicate$CC.$default$and(this, predicate);
                        }

                        public final /* synthetic */ Predicate negate() {
                            if (r2 != 0) {
                                return Predicate$CC.$default$negate(this);
                            }
                            return Predicate$CC.$default$negate(this);
                        }

                        public final /* synthetic */ Predicate or(Predicate predicate) {
                            if (r2 != 0) {
                                return Predicate$CC.$default$or(this, predicate);
                            }
                            return Predicate$CC.$default$or(this, predicate);
                        }

                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj2) {
                            if (r2 != 0) {
                                return gsxVar.af.equals(((gsf) obj2).a);
                            }
                            return TextUtils.equals(((gsf) obj2).a, gsxVar.ae);
                        }
                    }, Collectors.toCollection(new Supplier() { // from class: gsv
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return new ArrayList();
                        }
                    })));
                    ((gts) gsxVar.d.f().get(1)).f((List) Objects.requireNonNull((List) map.get(true)), 0);
                    ((gts) gsxVar.d.f().get(3)).f((List) Objects.requireNonNull((List) map.get(false)), 0);
                    if (!gsxVar.af.isEmpty() && !gsxVar.ag) {
                        Collection.EL.stream(list).filter(new Predicate() { // from class: gsu
                            public final /* synthetic */ Predicate and(Predicate predicate) {
                                if (r2 != 0) {
                                    return Predicate$CC.$default$and(this, predicate);
                                }
                                return Predicate$CC.$default$and(this, predicate);
                            }

                            public final /* synthetic */ Predicate negate() {
                                if (r2 != 0) {
                                    return Predicate$CC.$default$negate(this);
                                }
                                return Predicate$CC.$default$negate(this);
                            }

                            public final /* synthetic */ Predicate or(Predicate predicate) {
                                if (r2 != 0) {
                                    return Predicate$CC.$default$or(this, predicate);
                                }
                                return Predicate$CC.$default$or(this, predicate);
                            }

                            @Override // java.util.function.Predicate
                            public final boolean test(Object obj2) {
                                if (r2 != 0) {
                                    return gsxVar.af.equals(((gsf) obj2).a);
                                }
                                return TextUtils.equals(((gsf) obj2).a, gsxVar.ae);
                            }
                        }).findAny().ifPresent(new Consumer() { // from class: gst
                            /* JADX WARN: Type inference failed for: r1v2, types: [cji, java.lang.Object] */
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj2) {
                                gsx gsxVar2 = gsx.this;
                                gsxVar2.ag = true;
                                AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity2 = gsxVar2.c;
                                autoTranslateSettingLanguageActivity2.t.isPresent();
                                gsn aw = gsn.aw((gsf) obj2, autoTranslateSettingLanguageActivity2.t.get().U());
                                aw.az(R.string.label_cancel, new gtu(autoTranslateSettingLanguageActivity2, 1));
                                aw.aA(R.string.label_download, new gtu(autoTranslateSettingLanguageActivity2, 0));
                                aw.aB(autoTranslateSettingLanguageActivity2);
                            }

                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                        return;
                    }
                    return;
                }
                Map map2 = (Map) Collection.EL.stream(list).collect(Collectors.partitioningBy(new Predicate() { // from class: gsw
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
                }, Collectors.toCollection(new Supplier() { // from class: gsv
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new ArrayList();
                    }
                })));
                ((gts) gsxVar.d.f().get(1)).f((List) Objects.requireNonNull((List) map2.get(true)), 0);
                ((gts) gsxVar.d.f().get(3)).f((List) Objects.requireNonNull((List) map2.get(false)), 0);
                ((gtf) gsxVar.d.f().get(0)).f(!((List) Objects.requireNonNull((List) map2.get(true))).isEmpty());
            }
        });
        int i2 = this.b;
        RecyclerView recyclerView = (RecyclerView) view.requireViewById(16908298);
        if (i2 == 5) {
            i = 9;
        } else {
            i = 8;
        }
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity2 = this.c;
        gts gtsVar = new gts(autoTranslateSettingLanguageActivity2, autoTranslateSettingLanguageActivity2, i, this.ae);
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity3 = this.c;
        gts gtsVar2 = new gts(autoTranslateSettingLanguageActivity3, autoTranslateSettingLanguageActivity3, i, this.ae);
        il ilVar = new il();
        ilVar.b();
        ilVar.a = 1;
        im a2 = ilVar.a();
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity4 = this.c;
        AutoTranslateSettingLanguageActivity autoTranslateSettingLanguageActivity5 = this.c;
        this.d = new in(a2, new gtf(autoTranslateSettingLanguageActivity4, autoTranslateSettingLanguageActivity4, 6, 0), gtsVar, new gtf(autoTranslateSettingLanguageActivity5, autoTranslateSettingLanguageActivity5, 4, 2), gtsVar2);
        recyclerView.V(new LinearLayoutManager());
        recyclerView.U(this.d);
        a();
    }

    public final void a() {
        int i = this.b;
        gut gutVar = this.ah;
        if (i == 4) {
            gutVar.i();
        } else {
            gutVar.j();
        }
    }

    @Override // defpackage.ac
    public final void j(Bundle bundle) {
        bundle.putBoolean("did_preselect_language_name", this.ag);
    }
}
