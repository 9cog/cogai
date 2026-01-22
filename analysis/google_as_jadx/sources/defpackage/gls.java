package defpackage;

import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Stream;
import java.util.Locale;
import java.util.function.Function;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: gls  reason: default package */
/* loaded from: classes.dex */
public final class gls implements maa {
    final /* synthetic */ Object a;
    private final /* synthetic */ int b;

    public gls(Object obj, int i) {
        this.b = i;
        this.a = obj;
    }

    @Override // defpackage.maa
    public final void a(Throwable th) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    ((lpe) ((lpe) ((lpe) ((glw) this.a).j.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$LanguagesListLiveData$1", "onFailure", (char) 208, "SettingsViewModel.java")).s("#onActive failed for LanguagesList.");
                    return;
                } else {
                    ((lpe) ((lpe) ((lpe) ((glt) this.a).j.a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$BackgroundDownloadConditionLiveData$1", "onFailure", 'k', "SettingsViewModel.java")).s("#onActive failed for BackgroundDownloadCondition.");
                    return;
                }
            }
            ((lpe) ((lpe) ((lpe) ((glx) this.a).a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$2", "onFailure", (char) 237, "SettingsViewModel.java")).s("#onActive failed for LanguagesList.");
            return;
        }
        ((lpe) ((lpe) ((lpe) ((glx) this.a).a.g()).i(th)).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$3", "onFailure", (char) 258, "SettingsViewModel.java")).s("#onActive failed for LanguagesList.");
    }

    @Override // defpackage.maa
    public final /* synthetic */ void b(Object obj) {
        int i = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    gkm gkmVar = (gkm) obj;
                    ((lpe) ((lpe) ((glw) this.a).j.a.b()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/settings/ui/data/SettingsViewModel$LanguagesListLiveData$1", "onSuccess", 185, "SettingsViewModel.java")).s("LanguagesListLiveData onSuccess");
                    final lgy lgyVar = (lgy) Collection.EL.stream(gkmVar.b).collect(led.a(new Function() { // from class: glv
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return Function$CC.$default$andThen(this, function);
                                    }
                                    return Function$CC.$default$andThen(this, function);
                                }
                                return Function$CC.$default$andThen(this, function);
                            }
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return (gkk) obj2;
                                    }
                                    return Locale.forLanguageTag(((gkk) obj2).c);
                                }
                                return Locale.forLanguageTag(((gkk) obj2).c);
                            }
                            return (gkk) obj2;
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                    return Function$CC.$default$compose(this, function);
                                }
                                return Function$CC.$default$compose(this, function);
                            }
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Function() { // from class: glv
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return Function$CC.$default$andThen(this, function);
                                    }
                                    return Function$CC.$default$andThen(this, function);
                                }
                                return Function$CC.$default$andThen(this, function);
                            }
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return (gkk) obj2;
                                    }
                                    return Locale.forLanguageTag(((gkk) obj2).c);
                                }
                                return Locale.forLanguageTag(((gkk) obj2).c);
                            }
                            return (gkk) obj2;
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                    return Function$CC.$default$compose(this, function);
                                }
                                return Function$CC.$default$compose(this, function);
                            }
                            return Function$CC.$default$compose(this, function);
                        }
                    }));
                    final lhz G = lhz.G(gkmVar.c);
                    lgy lgyVar2 = (lgy) Collection.EL.stream(gkmVar.d).collect(led.a(new Function() { // from class: glv
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return Function$CC.$default$andThen(this, function);
                                    }
                                    return Function$CC.$default$andThen(this, function);
                                }
                                return Function$CC.$default$andThen(this, function);
                            }
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return (gkk) obj2;
                                    }
                                    return Locale.forLanguageTag(((gkk) obj2).c);
                                }
                                return Locale.forLanguageTag(((gkk) obj2).c);
                            }
                            return (gkk) obj2;
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                    return Function$CC.$default$compose(this, function);
                                }
                                return Function$CC.$default$compose(this, function);
                            }
                            return Function$CC.$default$compose(this, function);
                        }
                    }, new Function() { // from class: glv
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return Function$CC.$default$andThen(this, function);
                                    }
                                    return Function$CC.$default$andThen(this, function);
                                }
                                return Function$CC.$default$andThen(this, function);
                            }
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return (gkk) obj2;
                                    }
                                    return Locale.forLanguageTag(((gkk) obj2).c);
                                }
                                return Locale.forLanguageTag(((gkk) obj2).c);
                            }
                            return (gkk) obj2;
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            int i2 = r1;
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 2) {
                                        return Function$CC.$default$compose(this, function);
                                    }
                                    return Function$CC.$default$compose(this, function);
                                }
                                return Function$CC.$default$compose(this, function);
                            }
                            return Function$CC.$default$compose(this, function);
                        }
                    }));
                    Stream map = Collection.EL.stream(lgyVar2.values()).map(new Function() { // from class: glp
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            Optional empty;
                            gkk gkkVar = (gkk) obj2;
                            gkk gkkVar2 = (gkk) lgy.this.getOrDefault(Locale.forLanguageTag(gkkVar.c), gkkVar);
                            if (gkkVar2.d > gkkVar.d) {
                                empty = Optional.of(gkkVar2);
                            } else {
                                empty = Optional.empty();
                            }
                            int i2 = 1;
                            if (!empty.isEmpty()) {
                                if (true != Collection.EL.stream(G).anyMatch(new glq(empty.get(), 0))) {
                                    i2 = 2;
                                } else {
                                    i2 = 3;
                                }
                            }
                            int i3 = gly.d;
                            return new gly(gkkVar, i2, empty);
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    int i2 = lgq.d;
                    luq e = luq.e(lgyVar);
                    Objects.requireNonNull(lgyVar2);
                    ((abl) this.a).i(new icq((lgq) map.collect(led.a), (lgq) e.c(Predicate$CC.$default$negate(new glq(lgyVar2, 1))).i(new lui(1)).map(new Function() { // from class: glo
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo39andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            gkk gkkVar = (gkk) obj2;
                            int i3 = 2;
                            if (true == Collection.EL.stream(lgh.this).anyMatch(new glq(gkkVar, 2))) {
                                i3 = 3;
                            }
                            int i4 = gly.d;
                            return new gly(gkkVar, i3, Optional.empty());
                        }

                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    }).collect(led.a)));
                    return;
                }
                jnl b = jnl.b(((gjx) obj).c);
                if (b == null) {
                    b = jnl.SETTING_UNSPECIFIED;
                }
                ((abl) this.a).i(b);
                return;
            }
            gjt gjtVar = (gjt) obj;
            ((glw) ((glx) this.a).d.get()).j();
            return;
        }
        gkq gkqVar = (gkq) obj;
        ((glw) ((glx) this.a).d.get()).j();
    }
}
