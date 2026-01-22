package defpackage;

import android.util.Pair;
/* compiled from: PG */
/* renamed from: bza  reason: default package */
/* loaded from: classes.dex */
final class bza extends ogp implements oft {
    final /* synthetic */ bzb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bza(bzb bzbVar) {
        super(1);
        this.a = bzbVar;
    }

    @Override // defpackage.oft
    public final /* bridge */ /* synthetic */ Object a(Object obj) {
        String str;
        jcf jcfVar = (jcf) obj;
        ogo.e(jcfVar, "it");
        jcn jcnVar = jcfVar.c;
        if (jcnVar == null) {
            jcnVar = jcn.a;
        }
        String str2 = jcnVar.c;
        jcn jcnVar2 = jcfVar.c;
        if (jcnVar2 == null) {
            jcnVar2 = jcn.a;
        }
        jce jceVar = null;
        boq b = boq.b(str2, jcnVar2.d, null);
        String str3 = "";
        if (jcfVar.d.size() <= 0) {
            str = "";
        } else {
            str = (String) jcfVar.d.get(0);
        }
        int i = jcfVar.e;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            jceVar = jce.ACTIVITY_REMOVED;
                        }
                    } else {
                        jceVar = jce.INPUT_FIELD_REMOVED;
                    }
                } else {
                    jceVar = jce.INPUT_FIELD_TEXT_CHANGED;
                }
            } else {
                jceVar = jce.INPUT_FIELD_OBSERVED;
            }
        } else {
            jceVar = jce.AUTOFILL_REQUEST;
        }
        if (jceVar == null) {
            jceVar = jce.UNRECOGNIZED;
        }
        byt bytVar = this.a.b;
        int ordinal = jceVar.ordinal();
        byy byyVar = ((byx) bytVar).a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            pac j = byyVar.j();
                            lgq f = byyVar.f(b);
                            if (j != null) {
                                int i2 = ((lmc) f).c;
                                for (int i3 = 0; i3 < i2; i3++) {
                                    j.A((bys) f.get(i3));
                                }
                                ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveActivityPaused", 275, "InputSessionManager.java")).v("Notifying activity pause for %s", b);
                                byl bylVar = (byl) j.a;
                                bylVar.b.d(bylVar.g());
                                ((byl) j.a).b.b(b);
                                ((byl) j.a).h();
                            } else {
                                ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveActivityPaused", 278, "InputSessionManager.java")).s("Input session listener is not registered");
                            }
                        }
                    } else {
                        for (String str4 : jcfVar.d) {
                            ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveViewRemoved", 253, "InputSessionManager.java")).v("Observed view removed for %s", str4);
                            bys c = byyVar.c(b, str4);
                            if (c != null) {
                                pac j2 = byyVar.j();
                                if (j2 != null) {
                                    j2.A(c);
                                } else {
                                    ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveViewRemoved", 260, "InputSessionManager.java")).s("Input session listener is not registered");
                                }
                            } else {
                                ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveViewRemoved", 263, "InputSessionManager.java")).s("Observed view removed for non-existent input session.");
                            }
                        }
                    }
                } else {
                    String str5 = jcfVar.g;
                    long j3 = jcfVar.f;
                    ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveChangedText", 238, "InputSessionManager.java")).G("Observed changed text for %s (%s)", str, dys.a(j3));
                    bys a = byyVar.a(b, str);
                    if (a != null) {
                        String g = byyVar.g(j3);
                        boolean z = a.g;
                        if (a.c.isEmpty() || !str5.equals(((Pair) a.c.getFirst()).second)) {
                            if (!str5.isEmpty()) {
                                a.d++;
                            }
                            if (!a.g) {
                                if (!a.c.isEmpty()) {
                                    str3 = (String) ((Pair) a.c.getFirst()).second;
                                }
                                if (g.length() >= 8 && str5.length() - str3.length() >= g.length() && str5.contains(g) && !str3.contains(g)) {
                                    a.g = true;
                                }
                            }
                            if (a.c.size() >= 10) {
                                a.c.removeLast();
                            }
                            a.c.addFirst(Pair.create(Long.valueOf(j3), str5));
                        }
                        if (!z && a.g) {
                            ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveChangedText", 245, "InputSessionManager.java")).s("Observed text pasted in input session");
                        }
                    } else {
                        ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveChangedText", 248, "InputSessionManager.java")).s("Observed changed text for non-existent input session.");
                    }
                }
            } else {
                jcn jcnVar3 = jcfVar.c;
                if (jcnVar3 == null) {
                    jcnVar3 = jcn.a;
                }
                String str6 = jcnVar3.e;
                ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onObserveViewNode", 227, "InputSessionManager.java")).G("Observed view node for %s: %s", str, str6);
                bys a2 = byyVar.a(b, str);
                if (a2 != null) {
                    a2.i = str6;
                }
            }
        } else {
            long j4 = jcfVar.f;
            ((lpe) byy.a.m().j("com/google/android/apps/miphone/aiai/autofill/screencontext/impl/InputSessionManager", "onContextRequestProcessed", 220, "InputSessionManager.java")).G("RequestProcessed for %s: (%s)", str, dys.a(j4));
            bys b2 = byyVar.b(b, str);
            b2.b();
            b2.h = j4;
            b2.e = b2.d;
        }
        return ocn.a;
    }
}
