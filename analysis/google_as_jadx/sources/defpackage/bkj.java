package defpackage;

import android.app.ActivityManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.app.usage.UsageStatsManager;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutManager;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.UserManager;
import android.view.accessibility.CaptioningManager;
import androidx.work.impl.WorkDatabase;
import com.google.android.apps.miphone.aiai.actions.data.ActionInvocationDatabase;
import com.google.android.apps.miphone.aiai.actions.data.federated.ActionDatabase;
import com.google.android.apps.miphone.aiai.autofill.settings.keyboard.s.KeyboardSuggestionsSettingsActivity;
import com.google.android.apps.miphone.aiai.captions.init.impl.CaptionsAppInitializer;
import com.google.android.apps.miphone.aiai.chronicle.data.storage.datacache.workmanager.UpdateDataCacheStorageScheduler;
import com.google.android.apps.miphone.aiai.common.clipboard.impl.ClipboardGathererImpl;
import com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiForegroundTaskService;
import com.google.android.apps.miphone.aiai.common.superpacks.impl.AiAiSuperpacksService;
import com.google.android.apps.miphone.aiai.echo.cell.room.helpers.CellDatabase;
import com.google.android.apps.miphone.aiai.echo.initializer.EchoInitializer;
import com.google.android.apps.miphone.aiai.echo.persistence.EchoDatabase;
import com.google.android.apps.miphone.aiai.pecan.pipelines.impl.ConversationTaskQueueImpl;
import com.google.android.apps.miphone.aiai.screencontent.lens.impl.LensFeatureLoggerImpl;
import com.google.android.apps.miphone.aiai.screencontent.lens.processor.impl.LensScreenProcessorNoOpImpl;
import com.google.android.apps.miphone.aiai.screenshot.barcode.impl.BarcodeReaderInitializer;
import com.google.android.apps.miphone.aiai.screenshot.impl.ScreenshotInitializer;
import com.google.android.apps.miphone.aiai.screenshot.intent.impl.IntentGeneratorInitializer;
import com.google.android.apps.miphone.aiai.settings.impl.OverallSettingsInitializer;
import com.google.android.apps.miphone.aiai.smartrec.pixelsearch.db.PixelSearchDatabase;
import com.google.android.apps.miphone.aiai.speech.languagepacks.SpeechSuperpackDirGenerator;
import com.google.android.libraries.assistant.soda.Soda;
import com.google.android.libraries.barhopper.Barcode;
import com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker;
import com.google.android.libraries.speech.modelmanager.languagepack.ui.grpc.DownloadActivityStarterService;
import j$.time.Duration;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.concurrent.ThreadLocalRandom;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import j$.util.stream.Stream;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Pattern;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PG */
/* renamed from: bkj  reason: default package */
/* loaded from: classes.dex */
public final class bkj implements neh {
    private final int a;
    private final bkc b;

    public bkj(bkc bkcVar, int i) {
        this.b = bkcVar;
        this.a = i;
    }

    private final Object b() {
        neh nehVar;
        neh nehVar2;
        neh nehVar3;
        nzl nzlVar;
        neh nehVar4;
        neh nehVar5;
        neh nehVar6;
        neh nehVar7;
        neh nehVar8;
        UserManager cF;
        neh nehVar9;
        neh nehVar10;
        neh nehVar11;
        neh nehVar12;
        neh nehVar13;
        neh nehVar14;
        neh nehVar15;
        neh nehVar16;
        UserManager cF2;
        neh nehVar17;
        neh nehVar18;
        neh nehVar19;
        neh nehVar20;
        neh nehVar21;
        neh nehVar22;
        neh nehVar23;
        neh nehVar24;
        neh nehVar25;
        neh nehVar26;
        neh nehVar27;
        neh nehVar28;
        neh nehVar29;
        neh nehVar30;
        UsageStatsManager cD;
        neh nehVar31;
        neh nehVar32;
        neh nehVar33;
        neh nehVar34;
        neh nehVar35;
        neh nehVar36;
        neh nehVar37;
        neh nehVar38;
        neh nehVar39;
        neh nehVar40;
        neh nehVar41;
        neh nehVar42;
        neh nehVar43;
        neh nehVar44;
        neh nehVar45;
        neh nehVar46;
        neh nehVar47;
        neh nehVar48;
        neh nehVar49;
        neh nehVar50;
        neh nehVar51;
        neh nehVar52;
        neh nehVar53;
        neh nehVar54;
        neh nehVar55;
        Set K;
        neh nehVar56;
        neh nehVar57;
        neh nehVar58;
        neh nehVar59;
        neh nehVar60;
        neh nehVar61;
        neh nehVar62;
        Set L;
        neh nehVar63;
        neh nehVar64;
        neh nehVar65;
        neh nehVar66;
        neh nehVar67;
        neh nehVar68;
        neh nehVar69;
        neh nehVar70;
        neh nehVar71;
        neh nehVar72;
        neh nehVar73;
        neh nehVar74;
        neh nehVar75;
        neh nehVar76;
        neh nehVar77;
        neh nehVar78;
        neh nehVar79;
        neh nehVar80;
        neh nehVar81;
        neh nehVar82;
        neh nehVar83;
        neh nehVar84;
        neh nehVar85;
        neh nehVar86;
        neh nehVar87;
        neh nehVar88;
        neh nehVar89;
        neh nehVar90;
        neh nehVar91;
        neh nehVar92;
        neh nehVar93;
        neh nehVar94;
        neh nehVar95;
        neh nehVar96;
        neh nehVar97;
        neh nehVar98;
        neh nehVar99;
        neh nehVar100;
        neh nehVar101;
        neh nehVar102;
        neh nehVar103;
        neh nehVar104;
        neh nehVar105;
        neh nehVar106;
        neh nehVar107;
        neh nehVar108;
        neh nehVar109;
        neh nehVar110;
        LauncherApps cE;
        neh nehVar111;
        neh nehVar112;
        neh nehVar113;
        neh nehVar114;
        neh nehVar115;
        neh nehVar116;
        neh nehVar117;
        UsageStatsManager cD2;
        neh nehVar118;
        neh nehVar119;
        neh nehVar120;
        neh nehVar121;
        neh nehVar122;
        neh nehVar123;
        neh nehVar124;
        neh nehVar125;
        neh nehVar126;
        neh nehVar127;
        neh nehVar128;
        neh nehVar129;
        neh nehVar130;
        neh nehVar131;
        neh nehVar132;
        neh nehVar133;
        neh nehVar134;
        neh nehVar135;
        neh nehVar136;
        neh nehVar137;
        neh nehVar138;
        neh nehVar139;
        neh nehVar140;
        neh nehVar141;
        neh nehVar142;
        neh nehVar143;
        neh nehVar144;
        neh nehVar145;
        neh nehVar146;
        neh nehVar147;
        neh nehVar148;
        neh nehVar149;
        neh nehVar150;
        neh nehVar151;
        neh nehVar152;
        neh nehVar153;
        neh nehVar154;
        neh nehVar155;
        neh nehVar156;
        neh nehVar157;
        neh nehVar158;
        neh nehVar159;
        neh nehVar160;
        neh nehVar161;
        neh nehVar162;
        neh nehVar163;
        neh nehVar164;
        neh nehVar165;
        neh nehVar166;
        neh nehVar167;
        neh nehVar168;
        neh nehVar169;
        neh nehVar170;
        neh nehVar171;
        neh nehVar172;
        neh nehVar173;
        neh nehVar174;
        Set L2;
        neh nehVar175;
        neh nehVar176;
        neh nehVar177;
        neh nehVar178;
        Set L3;
        neh nehVar179;
        Set L4;
        neh nehVar180;
        neh nehVar181;
        neh nehVar182;
        neh nehVar183;
        neh nehVar184;
        neh nehVar185;
        neh nehVar186;
        neh nehVar187;
        neh nehVar188;
        neh nehVar189;
        neh nehVar190;
        neh nehVar191;
        neh nehVar192;
        neh nehVar193;
        neh nehVar194;
        neh nehVar195;
        neh nehVar196;
        neh nehVar197;
        neh nehVar198;
        neh nehVar199;
        neh nehVar200;
        neh nehVar201;
        neh nehVar202;
        neh nehVar203;
        neh nehVar204;
        neh nehVar205;
        neh nehVar206;
        neh nehVar207;
        neh nehVar208;
        neh nehVar209;
        neh nehVar210;
        neh nehVar211;
        neh nehVar212;
        neh nehVar213;
        neh nehVar214;
        neh nehVar215;
        neh nehVar216;
        neh nehVar217;
        neh nehVar218;
        neh nehVar219;
        neh nehVar220;
        neh nehVar221;
        neh nehVar222;
        neh nehVar223;
        neh nehVar224;
        neh nehVar225;
        neh nehVar226;
        neh nehVar227;
        neh nehVar228;
        neh nehVar229;
        huz k;
        neh nehVar230;
        neh nehVar231;
        neh nehVar232;
        neh nehVar233;
        neh nehVar234;
        neh nehVar235;
        neh nehVar236;
        neh nehVar237;
        neh nehVar238;
        neh nehVar239;
        neh nehVar240;
        neh nehVar241;
        int i = this.a;
        switch (i) {
            case 0:
                nehVar = this.b.hc;
                nehVar2 = this.b.iq;
                return lhz.J((bnt) nehVar.a(), (bnt) nehVar2.a());
            case 1:
                final nzn cB = bkc.cB(this.b);
                return new bnt() { // from class: com.google.android.apps.miphone.aiai.speech.languagepacks.inject.LanguagePackTaskSchedulingModule$$ExternalSyntheticLambda0
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.Executor, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.concurrent.Executor, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.concurrent.Executor, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.concurrent.Executor, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r6v2, types: [efw, java.lang.Object] */
                    @Override // defpackage.bnt
                    public final void k() {
                        ((lpe) ((lpe) fmb.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/inject/LanguagePackTaskSchedulingModule", "providePeriodicTasksAppInitializer", 33, "LanguagePackTaskSchedulingModule.java")).s("Scheduling background LanguagePack tasks periodically and onLocaleChange...");
                        nzn nznVar = nzn.this;
                        final aqi c = aaw.c((Context) nznVar.c);
                        ask askVar = (ask) c;
                        WorkDatabase workDatabase = askVar.d;
                        anm anmVar = askVar.j;
                        ogo.e(workDatabase, "<this>");
                        ogo.e(anmVar, "executor");
                        aya ayaVar = new aya();
                        ?? r1 = anmVar.d;
                        ogo.d(r1, "executor.serialTaskExecutor");
                        ayb aybVar = new ayb(ayaVar, workDatabase);
                        ogo.e(r1, "<this>");
                        kxc d = kxc.d(kr.y(new apl(r1, aybVar, 1)));
                        lzc lzcVar = new lzc() { // from class: giw
                            @Override // defpackage.lzc
                            public final man a(Object obj) {
                                if (r2 != 0) {
                                    Void r7 = (Void) obj;
                                    aqe aqeVar = new aqe(LanguagePackAutoUpdateWorker.class, 4L, TimeUnit.HOURS);
                                    aqeVar.c(xm.g(false, new axv((byte[]) null), apu.NOT_REQUIRED, true, new LinkedHashSet()));
                                    return ((aqa) c.b("com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker", 2, aqeVar.d())).c;
                                }
                                Stream filter = Collection.EL.stream((List) obj).filter(new Predicate() { // from class: giy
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
                                        return ((aqh) obj2).a.equals(aqg.ENQUEUED);
                                    }
                                });
                                int i2 = lgq.d;
                                lgq lgqVar = (lgq) filter.collect(led.a);
                                ((lpe) ((lpe) fmb.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/LanguagePackMddTaskScheduler", "removeOldBackgroundTasks", 117, "LanguagePackMddTaskScheduler.java")).z("Found %d pre-existing WorkInfos for LanguagePacks: %s", lgqVar.size(), lgqVar);
                                return ((aqa) c.a("com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker")).c;
                            }
                        };
                        ?? r4 = nznVar.b;
                        kxc.d(d.f(lzcVar, r4).e(new kza() { // from class: gix
                            @Override // defpackage.kza
                            public final Object a(Object obj) {
                                apy apyVar = (apy) obj;
                                ((lpe) ((lpe) fmb.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/LanguagePackMddTaskScheduler", "removeOldBackgroundTasks", 125, "LanguagePackMddTaskScheduler.java")).s("Finished deleting old background tasks.");
                                return null;
                            }
                        }, r4)).f(new lzc() { // from class: giw
                            @Override // defpackage.lzc
                            public final man a(Object obj) {
                                if (r2 != 0) {
                                    Void r7 = (Void) obj;
                                    aqe aqeVar = new aqe(LanguagePackAutoUpdateWorker.class, 4L, TimeUnit.HOURS);
                                    aqeVar.c(xm.g(false, new axv((byte[]) null), apu.NOT_REQUIRED, true, new LinkedHashSet()));
                                    return ((aqa) c.b("com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker", 2, aqeVar.d())).c;
                                }
                                Stream filter = Collection.EL.stream((List) obj).filter(new Predicate() { // from class: giy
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
                                        return ((aqh) obj2).a.equals(aqg.ENQUEUED);
                                    }
                                });
                                int i2 = lgq.d;
                                lgq lgqVar = (lgq) filter.collect(led.a);
                                ((lpe) ((lpe) fmb.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/LanguagePackMddTaskScheduler", "removeOldBackgroundTasks", 117, "LanguagePackMddTaskScheduler.java")).z("Found %d pre-existing WorkInfos for LanguagePacks: %s", lgqVar.size(), lgqVar);
                                return ((aqa) c.a("com.google.android.libraries.speech.modeldownload.languagepacks.backgroundtask.workmanager.LanguagePackAutoUpdateWorker")).c;
                            }
                        }, nznVar.b).g(new giz(), nznVar.b);
                        nznVar.a.c(new gja((Context) nznVar.c));
                        ((lpe) ((lpe) fmb.a.f()).j("com/google/android/apps/miphone/aiai/speech/languagepacks/LanguagePackMddTaskScheduler", "registerTaskForLocaleChange", 57, "LanguagePackMddTaskScheduler.java")).s("LocaleChangeListener LanguagePack task scheduled successfully");
                    }
                };
            case 2:
                nehVar3 = this.b.a;
                return ega.b((Context) nehVar3.a());
            case 3:
                nzlVar = this.b.mO;
                return ndu.b(nzlVar);
            case 4:
                nehVar4 = this.b.a;
                Context context = (Context) nehVar4.a();
                nehVar5 = this.b.hG;
                faj fajVar = (faj) nehVar5.a();
                nehVar6 = this.b.n;
                fam famVar = (fam) nehVar6.a();
                nehVar7 = this.b.C;
                ikf ikfVar = (ikf) nehVar7.a();
                nehVar8 = this.b.d;
                bkc bkcVar = this.b;
                cF = bkcVar.cF();
                nehVar9 = bkcVar.l;
                return new EchoInitializer(context, fajVar, famVar, ikfVar, (okh) nehVar8.a(), cF, (hdy) nehVar9.a());
            case Barcode.PRODUCT /* 5 */:
                nehVar10 = this.b.im;
                Optional of = Optional.of((eyf) nehVar10.a());
                nehVar11 = this.b.k;
                nco b = nec.b(nehVar11);
                nehVar12 = this.b.hX;
                nco b2 = nec.b(nehVar12);
                nehVar13 = this.b.j;
                eyv eyvVar = (eyv) nehVar13.a();
                nehVar14 = this.b.d;
                okh okhVar = (okh) nehVar14.a();
                nehVar15 = this.b.l;
                hdy hdyVar = (hdy) nehVar15.a();
                nehVar16 = this.b.hm;
                cF2 = this.b.cF();
                return new faj(of, b, b2, eyvVar, okhVar, hdyVar, (hdy) nehVar16.a(), cF2);
            case Barcode.SMS /* 6 */:
                nehVar17 = this.b.j;
                nehVar18 = this.b.l;
                return new eyg((eyu) nehVar17.a(), (hdy) nehVar18.a(), bkc.ch(this.b));
            case Barcode.TEXT /* 7 */:
                nehVar19 = this.b.a;
                Context context2 = (Context) nehVar19.a();
                nehVar20 = this.b.he;
                fck fckVar = (fck) nehVar20.a();
                nehVar21 = this.b.c;
                lxu lxuVar = (lxu) nehVar21.a();
                bkc bkcVar2 = this.b;
                Map cc = bkc.cc(bkcVar2);
                nehVar22 = bkcVar2.d;
                okh okhVar2 = (okh) nehVar22.a();
                nehVar23 = this.b.hn;
                eyx eyxVar = (eyx) nehVar23.a();
                bkc bkcVar3 = this.b;
                lgy i2 = lgy.i();
                nehVar24 = bkcVar3.n;
                fam famVar2 = (fam) nehVar24.a();
                nehVar25 = this.b.o;
                egr egrVar = (egr) nehVar25.a();
                nehVar26 = this.b.y;
                nehVar27 = this.b.hm;
                return new ezt(context2, fckVar, lxuVar, cc, okhVar2, eyxVar, i2, famVar2, egrVar, (fau) nehVar26.a(), (hdy) nehVar27.a());
            case 8:
                nehVar28 = this.b.hd;
                return fcg.b((EchoDatabase) nehVar28.a());
            case Barcode.WIFI /* 9 */:
                nehVar29 = this.b.a;
                return fcf.b((Context) nehVar29.a());
            case Barcode.GEO /* 10 */:
                return lxw.b();
            case Barcode.CALENDAR_EVENT /* 11 */:
                return eyl.b();
            case Barcode.DRIVER_LICENSE /* 12 */:
                return evz.b();
            case Barcode.BOARDING_PASS /* 13 */:
                return ewa.b();
            case 14:
                return ewb.b();
            case 15:
                return eyq.b();
            case 16:
                return fhk.b();
            case 17:
                return ewh.b();
            case 18:
                nehVar30 = this.b.a;
                bkc bkcVar4 = this.b;
                cD = bkcVar4.cD();
                nehVar31 = bkcVar4.c;
                nehVar32 = this.b.f;
                return new ezy((Context) nehVar30.a(), cD, (lxu) nehVar31.a(), (fjp) nehVar32.a());
            case 19:
                return bkc.ah(this.b);
            case 20:
                nehVar33 = this.b.e;
                return ezz.b((ggp) nehVar33.a(), dxa.b());
            case 21:
                nehVar34 = this.b.a;
                return new ggp((Context) nehVar34.a());
            case 22:
                nehVar35 = this.b.k;
                return new fam(nec.b(nehVar35));
            case 23:
                nehVar36 = this.b.u;
                return exn.b((eya) nehVar36.a());
            case 24:
                nehVar37 = this.b.a;
                Context context3 = (Context) nehVar37.a();
                nehVar38 = this.b.i;
                ehd ehdVar = (ehd) nehVar38.a();
                nehVar39 = this.b.x;
                jzm jzmVar = (jzm) nehVar39.a();
                nehVar40 = this.b.ii;
                bnv bnvVar = (bnv) nehVar40.a();
                nehVar41 = this.b.f;
                fjp fjpVar = (fjp) nehVar41.a();
                nehVar42 = this.b.m;
                fil filVar = (fil) nehVar42.a();
                nehVar43 = this.b.hr;
                fhy fhyVar = (fhy) nehVar43.a();
                nehVar44 = this.b.ij;
                exo exoVar = (exo) nehVar44.a();
                nehVar45 = this.b.c;
                lxu lxuVar2 = (lxu) nehVar45.a();
                nehVar46 = this.b.ih;
                ofi ofiVar = (ofi) nehVar46.a();
                nehVar47 = this.b.d;
                okh okhVar3 = (okh) nehVar47.a();
                nehVar48 = this.b.q;
                ebm ebmVar = (ebm) nehVar48.a();
                nehVar49 = this.b.l;
                bkc bkcVar5 = this.b;
                Optional empty = Optional.empty();
                Optional empty2 = Optional.empty();
                nehVar50 = bkcVar5.hm;
                return new eya(context3, ehdVar, jzmVar, bnvVar, fjpVar, filVar, fhyVar, exoVar, lxuVar2, ofiVar, okhVar3, ebmVar, (hdy) nehVar49.a(), empty, empty2, (hdy) nehVar50.a());
            case 25:
                nehVar51 = this.b.a;
                nehVar52 = this.b.g;
                nehVar53 = this.b.h;
                return eho.b((Context) nehVar51.a(), (ehf) nehVar52.a(), (hdy) nehVar53.a(), dxs.b());
            case 26:
                nehVar54 = this.b.a;
                return new ehf((Context) nehVar54.a());
            case 27:
                nehVar55 = this.b.e;
                return eic.b((ggp) nehVar55.a(), dxs.b());
            case 28:
                bkc bkcVar6 = this.b;
                K = lhz.K((fez) bkcVar6.ic.a(), (fez) bkcVar6.id.a(), (fez) bkcVar6.ie.a());
                nehVar56 = bkcVar6.w;
                fjv fjvVar = (fjv) nehVar56.a();
                nehVar57 = this.b.hC;
                fjf fjfVar = (fjf) nehVar57.a();
                bkc bkcVar7 = this.b;
                Map ci = bkc.ci();
                nehVar58 = bkcVar7.l;
                nehVar59 = this.b.n;
                return new jzm(K, fjvVar, fjfVar, ci, (hdy) nehVar58.a(), (fam) nehVar59.a());
            case 29:
                nehVar60 = this.b.ht;
                ofi ofiVar2 = (ofi) nehVar60.a();
                nehVar61 = this.b.hr;
                fhy fhyVar2 = (fhy) nehVar61.a();
                nehVar62 = this.b.hv;
                fau fauVar = (fau) nehVar62.a();
                bkc bkcVar8 = this.b;
                L = lhz.L((ffs) bkcVar8.hy.a(), (ffs) bkcVar8.hA.a(), (ffs) bkcVar8.hD.a(), (ffs) bkcVar8.hF.a());
                Map cd = bkc.cd(bkcVar8);
                nehVar63 = bkcVar8.l;
                bkc bkcVar9 = this.b;
                Optional empty3 = Optional.empty();
                Optional empty4 = Optional.empty();
                nehVar64 = bkcVar9.v;
                return ffa.b(ofiVar2, fhyVar2, fauVar, L, cd, (hdy) nehVar63.a(), empty3, empty4, (hdy) nehVar64.a());
            case 30:
                nehVar65 = this.b.hs;
                return fcx.b((fdb) nehVar65.a());
            case 31:
                nehVar66 = this.b.m;
                fil filVar2 = (fil) nehVar66.a();
                nehVar67 = this.b.hr;
                fhy fhyVar3 = (fhy) nehVar67.a();
                nehVar68 = this.b.f;
                fjp fjpVar2 = (fjp) nehVar68.a();
                nehVar69 = this.b.n;
                nehVar70 = this.b.l;
                return new fdb(filVar2, fhyVar3, fjpVar2, (fam) nehVar69.a(), (hdy) nehVar70.a());
            case 32:
                nehVar71 = this.b.a;
                Context context4 = (Context) nehVar71.a();
                nehVar72 = this.b.hp;
                eyp eypVar = (eyp) nehVar72.a();
                nehVar73 = this.b.c;
                lxu lxuVar3 = (lxu) nehVar73.a();
                nehVar74 = this.b.k;
                nco b3 = nec.b(nehVar74);
                nehVar75 = this.b.d;
                okh okhVar4 = (okh) nehVar75.a();
                nehVar76 = this.b.l;
                nehVar77 = this.b.hq;
                return new fil(context4, eypVar, lxuVar3, b3, okhVar4, (hdy) nehVar76.a(), (hdy) nehVar77.a());
            case 33:
                nehVar78 = this.b.ho;
                eys eysVar = (eys) nehVar78.a();
                eyr.b(eysVar);
                return eysVar;
            case 34:
                nehVar79 = this.b.j;
                nehVar80 = this.b.k;
                return new eys((eyu) nehVar79.a(), nec.b(nehVar80));
            case 35:
                nehVar81 = this.b.e;
                return exd.b((ggp) nehVar81.a());
            case 36:
                nehVar82 = this.b.e;
                return fab.b((ggp) nehVar82.a());
            case 37:
                nehVar83 = this.b.m;
                return fia.b((fil) nehVar83.a());
            case 38:
                nehVar84 = this.b.o;
                nehVar85 = this.b.l;
                nehVar86 = this.b.hu;
                Optional of2 = Optional.of((hdy) nehVar86.a());
                nehVar87 = this.b.p;
                dxs.b();
                return fap.b((egr) nehVar84.a(), (hdy) nehVar85.a(), of2, (nzn) nehVar87.a());
            case 39:
                nehVar88 = this.b.h;
                return new egs((hdy) nehVar88.a());
            case 40:
                return new duc();
            case 41:
                return new nzn((char[]) null);
            case 42:
                nehVar89 = this.b.hx;
                fgd fgdVar = (fgd) nehVar89.a();
                ffw.b(fgdVar);
                return fgdVar;
            case 43:
                nehVar90 = this.b.j;
                eyu eyuVar = (eyu) nehVar90.a();
                nehVar91 = this.b.c;
                lxu lxuVar4 = (lxu) nehVar91.a();
                nehVar92 = this.b.a;
                Context context5 = (Context) nehVar92.a();
                nehVar93 = this.b.f;
                fjp fjpVar3 = (fjp) nehVar93.a();
                nehVar94 = this.b.l;
                hdy hdyVar2 = (hdy) nehVar94.a();
                nehVar95 = this.b.hw;
                fcv fcvVar = (fcv) nehVar95.a();
                nehVar96 = this.b.q;
                bkc bkcVar10 = this.b;
                Optional empty5 = Optional.empty();
                Optional empty6 = Optional.empty();
                nehVar97 = bkcVar10.o;
                return ffv.b(eyuVar, lxuVar4, context5, fjpVar3, hdyVar2, fcvVar, (ebm) nehVar96.a(), empty5, empty6, (egr) nehVar97.a());
            case 44:
                nehVar98 = this.b.hs;
                fdb fdbVar = (fdb) nehVar98.a();
                fcy.b(fdbVar);
                return fdbVar;
            case 45:
                nehVar99 = this.b.a;
                return ebt.b((Context) nehVar99.a());
            case 46:
                nehVar100 = this.b.c;
                lxu lxuVar5 = (lxu) nehVar100.a();
                nehVar101 = this.b.j;
                eyu eyuVar2 = (eyu) nehVar101.a();
                nehVar102 = this.b.l;
                nehVar103 = this.b.hz;
                return new fgb(lxuVar5, eyuVar2, (hdy) nehVar102.a(), (erm) nehVar103.a(), Optional.empty());
            case 47:
                nehVar104 = this.b.a;
                nehVar105 = this.b.f;
                nehVar106 = this.b.n;
                nehVar107 = this.b.c;
                nehVar108 = this.b.l;
                return ern.b((Context) nehVar104.a(), (fjp) nehVar105.a(), (fam) nehVar106.a(), (lxu) nehVar107.a(), (hdy) nehVar108.a());
            case 48:
                nehVar109 = this.b.hC;
                fjf fjfVar2 = (fjf) nehVar109.a();
                nehVar110 = this.b.j;
                eyu eyuVar3 = (eyu) nehVar110.a();
                bkc bkcVar11 = this.b;
                cE = bkcVar11.cE();
                nehVar111 = bkcVar11.d;
                nehVar112 = this.b.n;
                return new fgj(fjfVar2, eyuVar3, cE, (okh) nehVar111.a(), (fam) nehVar112.a());
            case 49:
                nehVar113 = this.b.r;
                fjk fjkVar = (fjk) nehVar113.a();
                fjl.b(fjkVar);
                return fjkVar;
            case 50:
                bkc bkcVar12 = this.b;
                ShortcutManager aa = bkc.aa(bkcVar12);
                nehVar114 = bkcVar12.a;
                Context context6 = (Context) nehVar114.a();
                nehVar115 = this.b.j;
                eyv eyvVar2 = (eyv) nehVar115.a();
                nehVar116 = this.b.he;
                fck fckVar2 = (fck) nehVar116.a();
                nehVar117 = this.b.c;
                lxu lxuVar6 = (lxu) nehVar117.a();
                bkc bkcVar13 = this.b;
                cD2 = bkcVar13.cD();
                nehVar118 = bkcVar13.d;
                okh okhVar5 = (okh) nehVar118.a();
                Optional of3 = Optional.of(true);
                nehVar119 = this.b.l;
                bkc bkcVar14 = this.b;
                Optional empty7 = Optional.empty();
                nehVar120 = bkcVar14.hB;
                return new fjk(aa, context6, eyvVar2, fckVar2, lxuVar6, cD2, okhVar5, of3, (hdy) nehVar119.a(), empty7, Optional.of((hdy) nehVar120.a()));
            case 51:
                nehVar121 = this.b.e;
                return fac.b((ggp) nehVar121.a(), dwz.b());
            case 52:
                nehVar122 = this.b.c;
                lxu lxuVar7 = (lxu) nehVar122.a();
                nehVar123 = this.b.j;
                eyu eyuVar4 = (eyu) nehVar123.a();
                nehVar124 = this.b.hC;
                fjf fjfVar3 = (fjf) nehVar124.a();
                bkc bkcVar15 = this.b;
                Object cb = bkc.cb(bkcVar15);
                mar b4 = dxa.b();
                nehVar125 = bkcVar15.t;
                hdy hdyVar3 = (hdy) nehVar125.a();
                nehVar126 = this.b.o;
                bkc bkcVar16 = this.b;
                Optional empty8 = Optional.empty();
                nehVar127 = bkcVar16.l;
                return new fbo(eyuVar4, fjfVar3, (fce) cb, b4, hdyVar3, (egr) nehVar126.a(), empty8, (hdy) nehVar127.a());
            case 53:
                nehVar128 = this.b.s;
                nehVar129 = this.b.hE;
                return gab.b((edh) nehVar128.a(), (jio) nehVar129.a());
            case 54:
                nehVar130 = this.b.e;
                return eds.b((ggp) nehVar130.a(), dxs.b());
            case 55:
                nehVar131 = this.b.s;
                return new nfe((jin) nehVar131.a());
            case 56:
                nehVar132 = this.b.hH;
                fef fefVar = (fef) nehVar132.a();
                fdr.b(fefVar);
                return fefVar;
            case 57:
                nehVar133 = this.b.a;
                nehVar134 = this.b.hG;
                nehVar135 = this.b.f;
                return new fef((Context) nehVar133.a(), (faj) nehVar134.a(), (fjp) nehVar135.a());
            case 58:
                nehVar136 = this.b.hw;
                return fdo.b((fcv) nehVar136.a());
            case 59:
                nehVar137 = this.b.hw;
                return fds.b((fcv) nehVar137.a());
            case 60:
                nehVar138 = this.b.hp;
                return fdn.b((eyp) nehVar138.a());
            case 61:
                nehVar139 = this.b.hM;
                fdh fdhVar = (fdh) nehVar139.a();
                fdm.b(fdhVar);
                return fdhVar;
            case 62:
                nehVar140 = this.b.j;
                nehVar141 = this.b.l;
                return new fdh((eyu) nehVar140.a(), (hdy) nehVar141.a());
            case 63:
                return bkc.ag(this.b);
            case 64:
                nehVar142 = this.b.hP;
                fdt fdtVar = (fdt) nehVar142.a();
                fdp.b(fdtVar);
                return fdtVar;
            case 65:
                nehVar143 = this.b.f;
                nehVar144 = this.b.hr;
                return new fdt((fjp) nehVar143.a(), (fhy) nehVar144.a());
            case 66:
                nehVar145 = this.b.hR;
                fec fecVar = (fec) nehVar145.a();
                fdq.b(fecVar);
                return fecVar;
            case 67:
                nehVar146 = this.b.hm;
                return new fec((hdy) nehVar146.a());
            case 68:
                nehVar147 = this.b.hT;
                fdx fdxVar = (fdx) nehVar147.a();
                fdy.b(fdxVar);
                return fdxVar;
            case 69:
                nehVar148 = this.b.j;
                nehVar149 = this.b.l;
                nehVar150 = this.b.d;
                return new fdx((eyu) nehVar148.a(), (hdy) nehVar149.a(), (okh) nehVar150.a(), Optional.empty());
            case 70:
                nehVar151 = this.b.f;
                nehVar152 = this.b.j;
                return new fei((fjp) nehVar151.a(), (eyu) nehVar152.a());
            case 71:
                return new feg();
            case 72:
                nehVar153 = this.b.c;
                lxu lxuVar8 = (lxu) nehVar153.a();
                nehVar154 = this.b.ht;
                ofi ofiVar3 = (ofi) nehVar154.a();
                nehVar155 = this.b.hr;
                fhy fhyVar4 = (fhy) nehVar155.a();
                nehVar156 = this.b.hG;
                faj fajVar2 = (faj) nehVar156.a();
                nehVar157 = this.b.n;
                fam famVar3 = (fam) nehVar157.a();
                nehVar158 = this.b.f;
                fjp fjpVar4 = (fjp) nehVar158.a();
                nehVar159 = this.b.j;
                eyu eyuVar5 = (eyu) nehVar159.a();
                nehVar160 = this.b.l;
                hdy hdyVar4 = (hdy) nehVar160.a();
                nehVar161 = this.b.a;
                Context context7 = (Context) nehVar161.a();
                nehVar162 = this.b.hv;
                fau fauVar2 = (fau) nehVar162.a();
                bkc bkcVar17 = this.b;
                Optional empty9 = Optional.empty();
                nehVar163 = bkcVar17.m;
                fil filVar3 = (fil) nehVar163.a();
                nehVar164 = this.b.q;
                bkc bkcVar18 = this.b;
                Optional empty10 = Optional.empty();
                nehVar165 = bkcVar18.hX;
                return new fet(lxuVar8, ofiVar3, fhyVar4, fajVar2, famVar3, fjpVar4, eyuVar5, hdyVar4, context7, fauVar2, empty9, filVar3, (ebm) nehVar164.a(), empty10, nec.b(nehVar165));
            case 73:
                nehVar166 = this.b.u;
                return exm.b((eya) nehVar166.a());
            case 74:
                nehVar167 = this.b.hw;
                nehVar168 = this.b.hr;
                return new feu((fcv) nehVar167.a(), (fhy) nehVar168.a());
            case 75:
                nehVar169 = this.b.hw;
                nehVar170 = this.b.j;
                nehVar171 = this.b.hr;
                return new fex((fcv) nehVar169.a(), (eyu) nehVar170.a(), (fhy) nehVar171.a());
            case 76:
                nehVar172 = this.b.e;
                return faa.b((ggp) nehVar172.a(), dxa.b());
            case 77:
                nehVar173 = this.b.ht;
                ofi ofiVar4 = (ofi) nehVar173.a();
                nehVar174 = this.b.hv;
                fau fauVar3 = (fau) nehVar174.a();
                bkc bkcVar19 = this.b;
                L2 = lhz.L((ffs) bkcVar19.hy.a(), (ffs) bkcVar19.hA.a(), (ffs) bkcVar19.hD.a(), (ffs) bkcVar19.hF.a());
                Map cd2 = bkc.cd(bkcVar19);
                nehVar175 = bkcVar19.l;
                hdy hdyVar5 = (hdy) nehVar175.a();
                nehVar176 = this.b.q;
                ebm ebmVar2 = (ebm) nehVar176.a();
                nehVar177 = this.b.f;
                bkc bkcVar20 = this.b;
                Optional empty11 = Optional.empty();
                nehVar178 = bkcVar20.hr;
                return ffb.b(ofiVar4, fauVar3, L2, cd2, hdyVar5, ebmVar2, (fjp) nehVar177.a(), empty11, (fhy) nehVar178.a(), Optional.empty());
            case 78:
                bkc bkcVar21 = this.b;
                L3 = lhz.L((ffs) bkcVar21.hy.a(), (ffs) bkcVar21.hA.a(), (ffs) bkcVar21.hD.a(), (ffs) bkcVar21.hF.a());
                nehVar179 = bkcVar21.l;
                return ffc.b(L3, (hdy) nehVar179.a());
            case 79:
                bkc bkcVar22 = this.b;
                L4 = lhz.L((ffs) bkcVar22.hy.a(), (ffs) bkcVar22.hA.a(), (ffs) bkcVar22.hD.a(), (ffs) bkcVar22.hF.a());
                nehVar180 = bkcVar22.hw;
                fcv fcvVar2 = (fcv) nehVar180.a();
                bkc bkcVar23 = this.b;
                Optional empty12 = Optional.empty();
                nehVar181 = bkcVar23.j;
                eyu eyuVar6 = (eyu) nehVar181.a();
                nehVar182 = this.b.hp;
                eyp eypVar2 = (eyp) nehVar182.a();
                nehVar183 = this.b.hv;
                fau fauVar4 = (fau) nehVar183.a();
                nehVar184 = this.b.hX;
                nco b5 = nec.b(nehVar184);
                nehVar185 = this.b.l;
                return new fjv(L4, fcvVar2, empty12, eyuVar6, eypVar2, fauVar4, b5, (hdy) nehVar185.a());
            case 80:
                nehVar186 = this.b.l;
                nehVar187 = this.b.ih;
                return new exj((hdy) nehVar186.a(), (ofi) nehVar187.a());
            case 81:
                nehVar188 = this.b.hr;
                nehVar189 = this.b.ht;
                return fib.b((fhy) nehVar188.a(), (ofi) nehVar189.a());
            case 82:
                return bkc.af(this.b);
            case 83:
                nehVar190 = this.b.l;
                return new fau((hdy) nehVar190.a());
            case 84:
                return bkc.cu(this.b);
            case 85:
                nehVar191 = this.b.c;
                return new ndp((lxu) nehVar191.a());
            case 86:
                nehVar192 = this.b.a;
                Context context8 = (Context) nehVar192.a();
                nehVar193 = this.b.z;
                iuv iuvVar = (iuv) nehVar193.a();
                nehVar194 = this.b.A;
                bkc bkcVar24 = this.b;
                lhz I = lhz.I();
                lhz I2 = lhz.I();
                nehVar195 = bkcVar24.B;
                return epj.b(context8, iuvVar, (hdy) nehVar194.a(), I, I2, Optional.of((iki) nehVar195.a()), dyc.b());
            case 87:
                nehVar196 = this.b.a;
                nehVar197 = this.b.in;
                return epi.b((Context) nehVar196.a(), (iuo) nehVar197.a());
            case 88:
                nehVar198 = this.b.a;
                return new iuo((Context) nehVar198.a(), AiAiForegroundTaskService.class);
            case 89:
                nehVar199 = this.b.s;
                nehVar200 = this.b.io;
                return eoy.b((edh) nehVar199.a(), (jio) nehVar200.a());
            case 90:
                nehVar201 = this.b.s;
                return new nfj((jin) nehVar201.a());
            case 91:
                nehVar202 = this.b.o;
                return new epl((egr) nehVar202.a());
            case 92:
                nehVar203 = this.b.ir;
                bnt bntVar = (bnt) nehVar203.a();
                nehVar204 = this.b.iJ;
                bnt bntVar2 = (bnt) nehVar204.a();
                nehVar205 = this.b.iK;
                bnt bntVar3 = (bnt) nehVar205.a();
                nehVar206 = this.b.iL;
                bnt bntVar4 = (bnt) nehVar206.a();
                nehVar207 = this.b.iQ;
                bnt bntVar5 = (bnt) nehVar207.a();
                nehVar208 = this.b.iR;
                bnt bntVar6 = (bnt) nehVar208.a();
                nehVar209 = this.b.iT;
                nehVar210 = this.b.jv;
                nehVar211 = this.b.jw;
                nehVar212 = this.b.bm;
                nehVar213 = this.b.jx;
                nehVar214 = this.b.jy;
                nehVar215 = this.b.ky;
                nehVar216 = this.b.kz;
                return lhz.N(bntVar, bntVar2, bntVar3, bntVar4, bntVar5, bntVar6, bkc.ad(this.b), bkc.ac(this.b), (bnt) nehVar209.a(), (bnt) nehVar210.a(), (bnt) nehVar211.a(), (bnt) nehVar212.a(), (bnt) nehVar213.a(), (bnt) nehVar214.a(), (bnt) nehVar215.a(), bkc.ae(this.b), (bnt) nehVar216.a());
            case 93:
                nehVar217 = this.b.a;
                return dun.b((Context) nehVar217.a());
            case 94:
                nehVar218 = this.b.J;
                final hwb hwbVar = (hwb) nehVar218.a();
                nehVar219 = this.b.iG;
                final hdy hdyVar6 = (hdy) nehVar219.a();
                nehVar220 = this.b.ab;
                final bdy bdyVar = (bdy) nehVar220.a();
                return new bnt() { // from class: com.google.android.apps.miphone.aiai.common.mdd.MddModule$$ExternalSyntheticLambda2
                    @Override // defpackage.bnt
                    public final void k() {
                        hdy hdyVar7 = hdy.this;
                        boolean z = ((eij) hdyVar7.f()).a;
                        final bdy bdyVar2 = bdyVar;
                        final hwb hwbVar2 = hwbVar;
                        if (z) {
                            ((lpe) flp.a.l().j("com/google/android/apps/miphone/aiai/common/mdd/MddModule", "providePeriodicTasksAppInitializer", 94, "MddModule.java")).s("Scheduling periodic tasks...");
                            bdyVar2.g(hwbVar2.h(), flp.a);
                        } else {
                            ((lpe) flp.a.l().j("com/google/android/apps/miphone/aiai/common/mdd/MddModule", "providePeriodicTasksAppInitializer", 97, "MddModule.java")).s("Periodic tasks are disabled");
                        }
                        hdyVar7.g(new hel() { // from class: eig
                            @Override // defpackage.hel
                            public final void m(Object obj, Object obj2) {
                                eij eijVar = (eij) obj2;
                                boolean z2 = ((eij) obj).a;
                                hwb hwbVar3 = hwbVar2;
                                bdy bdyVar3 = bdy.this;
                                if (z2) {
                                    ((lpe) flp.a.l().j("com/google/android/apps/miphone/aiai/common/mdd/MddModule", "providePeriodicTasksAppInitializer", 105, "MddModule.java")).s("Rescheduling periodic tasks...");
                                    bdyVar3.g(hwbVar3.h(), flp.a);
                                    return;
                                }
                                ((lpe) flp.a.l().j("com/google/android/apps/miphone/aiai/common/mdd/MddModule", "providePeriodicTasksAppInitializer", 109, "MddModule.java")).s("Cancelling periodic tasks...");
                                bdyVar3.g(hwbVar3.b(), flp.a);
                            }
                        });
                    }
                };
            case 95:
                nehVar221 = this.b.a;
                Context context9 = (Context) nehVar221.a();
                bkc bkcVar25 = this.b;
                maq b6 = dxu.b();
                nehVar222 = bkcVar25.iE;
                lgq lgqVar = (lgq) nehVar222.a();
                nehVar223 = this.b.iF;
                icq icqVar = (icq) nehVar223.a();
                nehVar224 = this.b.H;
                nzn nznVar = (nzn) nehVar224.a();
                nehVar225 = this.b.iv;
                ihb ihbVar = (ihb) nehVar225.a();
                nehVar226 = this.b.G;
                kzi h = kzi.h((igx) nehVar226.a());
                nehVar227 = this.b.iH;
                lab labVar = (lab) nehVar227.a();
                bkc bkcVar26 = this.b;
                kzi f = kzi.f();
                nehVar228 = bkcVar26.iI;
                kzi h2 = kzi.h((gsc) nehVar228.a());
                bkc bkcVar27 = this.b;
                kzi f2 = kzi.f();
                nehVar229 = bkcVar27.L;
                bkc bkcVar28 = this.b;
                kzi f3 = kzi.f();
                k = bkcVar28.k();
                return ihc.b(context9, b6, lgqVar, icqVar, nznVar, ihbVar, h, labVar, f, h2, f2, (jzm) nehVar229.a(), f3, kzi.h(k), kzi.f());
            case 96:
                return eih.b(bkc.cg(this.b));
            case 97:
                nehVar230 = this.b.K;
                nco b7 = nec.b(nehVar230);
                bkc bkcVar29 = this.b;
                nehVar231 = bkcVar29.iw;
                nehVar232 = bkcVar29.M;
                jlv jlvVar = (jlv) nehVar232.a();
                nehVar233 = this.b.U;
                jky jkyVar = (jky) nehVar233.a();
                nehVar234 = this.b.a;
                Context context10 = (Context) nehVar234.a();
                nehVar235 = this.b.I;
                nehVar236 = this.b.J;
                return new jpb(b7, nehVar231, jlvVar, jkyVar, context10, (maq) nehVar235.a(), nec.b(nehVar236));
            case 98:
                bkc bkcVar30 = this.b;
                nehVar237 = bkcVar30.is;
                nehVar238 = bkcVar30.H;
                nzn nznVar2 = (nzn) nehVar238.a();
                nehVar239 = this.b.I;
                bkc bkcVar31 = this.b;
                mar b8 = dyb.b();
                nehVar240 = bkcVar31.J;
                return new jop(nehVar237, nznVar2, (maq) nehVar239.a(), b8, nec.b(nehVar240));
            case 99:
                nehVar241 = this.b.E;
                return gjr.b((hdy) nehVar241.a());
            default:
                throw new AssertionError(i);
        }
    }

    /* JADX WARN: Type inference failed for: r0v60, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v16, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3, types: [obt, java.lang.Object] */
    private final Object c() {
        Object a;
        int i = this.a;
        switch (i) {
            case 100:
                final gjo gjoVar = new gjo(((ggp) this.b.e.a()).e(hej.DEVICE_PERSONALIZATION_SERVICES, dyb.b()));
                ((hen) gjoVar.h).d.x(new hea() { // from class: gjn
                    @Override // defpackage.hea
                    public final void a(List list) {
                        if (hfc.h(list, "SpeechPack__")) {
                            gjo.this.d();
                        }
                    }
                });
                return gjoVar;
            case 101:
                bkc bkcVar = this.b;
                return new nzn((List) lgq.j(bkcVar.E()), (List) lgq.j(bkcVar.G()), (List) lgq.j(bkcVar.F()));
            case 102:
                return new jxj(new icq((Context) this.b.a.a()));
            case 103:
                return new hfc();
            case 104:
                return new ihb((Context) this.b.a.a());
            case 105:
                hnd hndVar = (hnd) this.b.F.a();
                return new igx(dxu.b());
            case 106:
                return new hnd();
            case 107:
                lph lphVar = dwy.a;
                mar marVar = dwo.c;
                ogl.V(marVar);
                return marVar;
            case 108:
                lgq j = lgq.j(((gjm) ((hdy) this.b.E.a()).f()).h.b);
                ogl.V(j);
                return j;
            case 109:
                bkc bkcVar2 = this.b;
                return new jlv(bkcVar2.al(), (maq) bkcVar2.I.a(), "ZipfileRequests", false);
            case 110:
                bkc bkcVar3 = this.b;
                maq b = dxw.b();
                nzn nznVar = (nzn) bkcVar3.H.a();
                Set H = this.b.H();
                kaw kawVar = kaw.a;
                HashMap hashMap = new HashMap();
                lgq j2 = lgq.j(H);
                int size = j2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    hfc.A((kau) j2.get(i2), hashMap);
                }
                return new jzm(b, nznVar, kawVar, hashMap);
            case 111:
                return kaj.a;
            case 112:
                int i3 = jzv.b;
                return new jzv(new hfc());
            case 113:
                bkc bkcVar4 = this.b;
                return new jky((Context) this.b.a.a(), bkcVar4.ak(), (jir) bkcVar4.T.a(), (maq) this.b.I.a());
            case 114:
                bkc bkcVar5 = this.b;
                jzm ct = bkcVar5.ct();
                nco b2 = nec.b(bkcVar5.S);
                Optional empty = Optional.empty();
                jzj a2 = jjb.a();
                a2.e = "SingletonLogger";
                Integer num = (Integer) empty.orElse(0);
                num.intValue();
                a2.f = kzi.h(num);
                jjb g = a2.g();
                ((hnd) ct.g.a()).getClass();
                Object obj = ct.d;
                Object obj2 = ct.a;
                Object obj3 = ct.b;
                ?? r4 = ct.c;
                Object obj4 = ((nee) obj3).a;
                Object obj5 = ((nee) obj2).a;
                osh oshVar = (osh) r4.a();
                oshVar.getClass();
                kzi kziVar = (kzi) ct.f.a();
                kziVar.getClass();
                kzi kziVar2 = (kzi) ((nee) ct.e).a;
                b2.getClass();
                return new jix((kzi) ((nee) obj).a, (kzi) obj5, (Set) obj4, oshVar, kziVar, b2, g);
            case 115:
                bkc bkcVar6 = this.b;
                return new osh(bkcVar6.O, bkcVar6.P, bkcVar6.F, bkcVar6.Q, bkcVar6.N, null);
            case 116:
                bkc bkcVar7 = this.b;
                return new ict((obt) bkcVar7.F, (obt) bkcVar7.N);
            case 117:
                hnd hndVar2 = (hnd) this.b.F.a();
                return new jro(kyi.a);
            case 118:
                return kzi.h((ico) this.b.R.a());
            case 119:
                return new ico((short[]) null);
            case 120:
                kyi kyiVar = kyi.a;
                return new juv(new jka(kyiVar, kyiVar, kyiVar, kyiVar, kyiVar, kyiVar));
            case 121:
                return new icq((Context) this.b.a.a(), (kas) this.b.W.a());
            case 122:
                kyi kyiVar2 = kyi.a;
                Pattern pattern = jxl.a;
                jxk jxkVar = new jxk((Context) this.b.a.a());
                jxkVar.c("mdd");
                jxkVar.d(hie.e("TaskPeriods", kyiVar2));
                Uri a3 = jxkVar.a();
                jzj a4 = jzk.a();
                a4.e(a3);
                a4.d(ihg.a);
                return ((jzm) this.b.L.a()).a(a4.a());
            case 123:
                final Context context = (Context) this.b.a.a();
                lph lphVar2 = dwy.a;
                final mar marVar2 = dvp.a;
                ogl.V(marVar2);
                final nzn nznVar2 = (nzn) this.b.H.a();
                bkc bkcVar8 = this.b;
                final hfq j3 = bkcVar8.j();
                final igx igxVar = (igx) bkcVar8.G.a();
                this.b.k();
                return new lab() { // from class: eif
                    @Override // defpackage.lab
                    public final Object a() {
                        hxv hxvVar = new hxv(marVar2);
                        jju jjuVar = new jju(null);
                        iyi iyiVar = j3;
                        Context context2 = context;
                        iyh iyhVar = new iyh(iyiVar, context2, hxvVar, jjuVar);
                        iyhVar.h(igxVar);
                        return new nzn(context2, iyhVar, nznVar2);
                    }
                };
            case 124:
                hdy i4 = this.b.i();
                nha c = nha.c(nko.a(new ComponentName("com.google.android.as.oss", "com.google.android.apps.miphone.astrea.grpc.AstreaGrpcService")), ((Context) this.b.a.a()).getApplicationContext());
                c.f(new hex());
                nku nkuVar = new nku();
                nkuVar.b();
                c.e(nkuVar.a());
                c.h(new ngx());
                c.d(((heu) i4.f()).a, TimeUnit.SECONDS);
                c.g(ngg.a());
                return c.a();
            case 125:
                Executor executor = hdu.a;
                ogl.V(executor);
                return executor;
            case 126:
                return new hgs((egr) this.b.o.a());
            case 127:
                lph lphVar3 = edn.a;
                return doz.e(doz.d((edh) this.b.s.a(), (jio) this.b.aa.a()), new eik());
            case 128:
                return new neu((jin) this.b.s.a());
            case 129:
                return new gsc();
            case 130:
                return new bdy(dxs.b());
            case 131:
                final wq wqVar = (wq) this.b.ag.a();
                final hdy hdyVar = (hdy) this.b.ad.a();
                return new bnt() { // from class: com.google.android.apps.miphone.aiai.actions.ranking.impl.RankingModule$$ExternalSyntheticLambda1
                    @Override // defpackage.bnt
                    public final void k() {
                        final wq wqVar2 = wq.this;
                        hdyVar.g(new hel() { // from class: bnk
                            @Override // defpackage.hel
                            public final void m(Object obj6, Object obj7) {
                                bku bkuVar = (bku) obj6;
                                bku bkuVar2 = (bku) obj7;
                                Objects.requireNonNull(wq.this);
                                Runnable runnable = new Runnable() { // from class: bnl
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                    }
                                };
                                lph lphVar4 = dwy.a;
                                dwy.c(runnable, dve.a, "brella");
                            }
                        });
                    }
                };
            case 132:
                Context context2 = (Context) this.b.a.a();
                dor dorVar = (dor) this.b.ae.a();
                this.b.co();
                hnd hndVar3 = (hnd) this.b.af.a();
                return new wq();
            case 133:
                final hdy hdyVar2 = (hdy) this.b.ad.a();
                final blq z = ((ActionDatabase) this.b.ac.a()).z();
                return new dor(new ebi(new lab() { // from class: blx
                    @Override // defpackage.lab
                    public final Object a() {
                        boolean z2 = true;
                        if (((Integer) wl.n(((blt) blq.this).a, true, false, new bls(1))).intValue() <= 0) {
                            if (ThreadLocalRandom.current().nextDouble() >= ((bku) hdyVar2.f()).g) {
                                z2 = false;
                            }
                        }
                        return Boolean.valueOf(z2);
                    }
                }));
            case 134:
                return bly.b((Context) this.b.a.a());
            case 135:
                return bkw.b((ggp) this.b.e.a(), dxs.b());
            case 136:
                return new heo();
            case 137:
                final Context context3 = (Context) this.b.a.a();
                return new bnt() { // from class: com.google.android.apps.miphone.aiai.common.superpacks.impl.SuperpacksModule$$ExternalSyntheticLambda0
                    @Override // defpackage.bnt
                    public final void k() {
                        Context context4 = context3;
                        ((JobScheduler) context4.getSystemService("jobscheduler")).schedule(new JobInfo.Builder(272538963, new ComponentName(context4, PeriodicCleanupService.class)).setPeriodic(86400000L).setPersisted(true).build());
                    }
                };
            case 138:
                return new OverallSettingsInitializer(nec.b(this.b.ar));
            case 139:
                SharedPreferences sharedPreferences = (SharedPreferences) this.b.ah.a();
                gfh gfhVar = new gfh(this.b.R());
                sharedPreferences.registerOnSharedPreferenceChangeListener(gfhVar);
                gfhVar.a(sharedPreferences);
                return gfhVar;
            case 140:
                SharedPreferences sharedPreferences2 = ((Context) this.b.a.a()).getSharedPreferences("com.google.android.apps.miphone.aiai.settings", 0);
                ogl.V(sharedPreferences2);
                return sharedPreferences2;
            case 141:
                ekz ekzVar = (ekz) this.b.ai.a();
                ogo.e(ekzVar, "reader");
                ogl.V(ekzVar);
                return ekzVar;
            case 142:
                Context context4 = (Context) this.b.a.a();
                Executor b3 = dxs.b();
                ogo.e(context4, "context");
                int i5 = egp.a;
                ogo.e(context4, "context");
                return new egp(context4, b3);
            case 143:
                ekz ekzVar2 = (ekz) this.b.aj.a();
                ogo.e(ekzVar2, "reader");
                ogl.V(ekzVar2);
                return ekzVar2;
            case 144:
                Context context5 = (Context) this.b.a.a();
                Executor b4 = dxs.b();
                ogo.e(context5, "context");
                return new eec(context5, b4);
            case 145:
                ekz ekzVar3 = (ekz) this.b.ak.a();
                ogo.e(ekzVar3, "reader");
                ogl.V(ekzVar3);
                return ekzVar3;
            case 146:
                Context context6 = (Context) this.b.a.a();
                maq b5 = dxu.b();
                ogo.e(context6, "context");
                return new fzx(context6, b5);
            case 147:
                ekz ekzVar4 = (ekz) this.b.al.a();
                ogo.e(ekzVar4, "reader");
                ogl.V(ekzVar4);
                return ekzVar4;
            case 148:
                Context context7 = (Context) this.b.a.a();
                ogo.e(context7, "context");
                lph lphVar4 = dwy.a;
                return new hdt(context7, dwx.a);
            case 149:
                Optional of = Optional.of((cpy) this.b.am.a());
                lph lphVar5 = dwy.a;
                return new cpx((Context) this.b.a.a(), dvg.a, of);
            case 150:
                return new cqk();
            case 151:
                return new bzv((Context) this.b.a.a(), dxg.b());
            case 152:
                return new fur((Context) this.b.a.a(), dxs.b());
            case 153:
                lph lphVar6 = dwy.a;
                return new ftk((Context) this.b.a.a(), dwe.a);
            case 154:
                Context context8 = (Context) this.b.a.a();
                ogo.e(context8, "context");
                return new UpdateDataCacheStorageScheduler(context8);
            case 155:
                Context context9 = (Context) this.b.a.a();
                bkc bkcVar9 = this.b;
                mar b6 = dxv.b();
                ehp ehpVar = (ehp) bkcVar9.as.a();
                hdy hdyVar3 = (hdy) this.b.h.a();
                hnd hndVar4 = (hnd) this.b.F.a();
                lxu lxuVar = (lxu) this.b.c.a();
                return new ehs(context9, b6, ehpVar, hdyVar3, hndVar4, (egr) this.b.o.a());
            case 156:
                return new ehp((Context) this.b.a.a(), (ehf) this.b.g.a(), (egr) this.b.o.a());
            case 157:
                return new BarcodeReaderInitializer(nec.b(this.b.ax), (hdy) this.b.au.a(), (hdy) this.b.aw.a());
            case 158:
                return new geb((hdy) this.b.au.a(), (hdy) this.b.aw.a());
            case 159:
                ekx ekxVar = new ekx();
                lph lphVar7 = edn.a;
                return dph.g(ekxVar, doz.d((edh) this.b.s.a(), (jio) this.b.at.a()), gen.a);
            case 160:
                return new nfh((jin) this.b.s.a());
            case 161:
                lph lphVar8 = edn.a;
                return dph.g((ekz) this.b.aq.a(), doz.d((edh) this.b.s.a(), (jio) this.b.av.a()), gcf.a);
            case 162:
                return new Cnew((jin) this.b.s.a());
            case 163:
                Context context10 = (Context) this.b.a.a();
                cic cicVar = (cic) this.b.aK.a();
                crf crfVar = (crf) this.b.aP.a();
                cfb cfbVar = (cfb) this.b.aV.a();
                cji cjiVar = (cji) this.b.ay.a();
                cpd cpdVar = (cpd) this.b.aB.a();
                cot cotVar = (cot) this.b.aJ.a();
                cto ctoVar = (cto) this.b.aZ.a();
                dcw dcwVar = (dcw) this.b.bd.a();
                dct dctVar = (dct) this.b.ba.a();
                cnt cntVar = (cnt) this.b.aE.a();
                return new CaptionsAppInitializer(context10, cicVar, crfVar, cfbVar, cjiVar, cotVar, ctoVar, dctVar, cntVar, (cly) this.b.aX.a(), dxn.b(), new cld(context10, cicVar, dcwVar, ctoVar, cjiVar, cntVar, cpdVar, cotVar, Optional.of((ccv) this.b.be.a()), (ekz) this.b.an.a(), (SharedPreferences) this.b.bf.a()));
            case 164:
                cly clyVar = (cly) this.b.aH.a();
                lgq m = lgq.m("com.google.android.apps.miphone.aiai.captions.tulip.audiosource.impl.CIS");
                ogl.V(m);
                return new cin((Context) this.b.a.a(), (cji) this.b.ay.a(), (cnt) this.b.aE.a(), (crk) this.b.aI.a(), (cot) this.b.aJ.a(), clyVar, Optional.of(m), dxm.b());
            case 165:
                Context context11 = (Context) this.b.a.a();
                Optional empty2 = Optional.empty();
                Optional empty3 = Optional.empty();
                Optional empty4 = Optional.empty();
                hej hejVar = hej.DEVICE_PERSONALIZATION_SERVICES;
                lph lphVar9 = dwy.a;
                final cjr cjrVar = new cjr(((ggp) this.b.e.a()).e(hejVar, dvg.a));
                ((hen) cjrVar.aA).d.x(new hea() { // from class: cjq
                    @Override // defpackage.hea
                    public final void a(List list) {
                        if (hfc.h(list, "Captions__")) {
                            cjr.this.d();
                        }
                    }
                });
                ebv a5 = ebw.a();
                empty4.isPresent();
                return new cjp(context11, cjrVar, empty2, empty3, a5);
            case 166:
                return cnv.b((Context) this.b.a.a(), nec.b(this.b.az), nec.b(this.b.o), (ehd) this.b.i.a(), (cji) this.b.ay.a(), (cpc) this.b.aA.a(), (cpd) this.b.aB.a(), (fqf) this.b.aC.a(), (egq) this.b.aD.a());
            case 167:
                return new dor();
            case 168:
                lxu lxuVar2 = (lxu) this.b.c.a();
                return new cpg((Context) this.b.a.a());
            case 169:
                lxu lxuVar3 = (lxu) this.b.c.a();
                return new cph((Context) this.b.a.a());
            case 170:
                hnd hndVar5 = (hnd) this.b.F.a();
                return new fqf((Context) this.b.a.a());
            case 171:
                return new ehz();
            case 172:
                return new csz((Context) this.b.a.a(), Optional.empty(), (cly) this.b.aH.a(), (cji) this.b.ay.a(), dxm.b());
            case 173:
                return new clz(Optional.of((clx) this.b.aG.a()), (cji) this.b.ay.a(), dxm.b());
            case 174:
                return new cnq((Context) this.b.a.a(), (cji) this.b.ay.a(), (bdy) this.b.aF.a(), (cpc) this.b.aA.a(), Optional.empty(), dxj.b(), (bdy) this.b.ab.a());
            case 175:
                return new bdy(new bdy(ebw.a(), (byte[]) null), (byte[]) null);
            case 176:
                Context context12 = (Context) this.b.a.a();
                return new cov(context12, (cji) this.b.ay.a(), (cnt) this.b.aE.a(), (CaptioningManager) context12.getSystemService(CaptioningManager.class), (cpd) this.b.aB.a(), dxk.b());
            case 177:
                Context context13 = (Context) this.b.a.a();
                bkc bkcVar10 = this.b;
                return new csh(context13, Optional.empty(), (ctl) bkcVar10.aM.a(), (fhq) this.b.aO.a(), (cji) this.b.ay.a(), (nxn) this.b.aN.a(), dxm.b(), (bdy) this.b.ab.a());
            case 178:
                return new ctl((iwp) this.b.aL.a());
            case 179:
                Context context14 = (Context) this.b.a.a();
                hdy hdyVar4 = (hdy) this.b.A.a();
                Set T = this.b.T();
                ogo.e(context14, "appContext");
                ogo.e(hdyVar4, "configReader");
                ogo.e(T, "configs");
                oms omsVar = efh.a;
                old oldVar = efh.b;
                man a6 = new iwu(context14, AiAiSuperpacksService.class).a();
                ogo.d(a6, "getService(...)");
                return new epn(hdyVar4, oldVar, T, ogy.aj(a6));
            case 180:
                return new iwi("captions_v1", 419430400L);
            case 181:
                Set set = (Set) Collection.EL.stream(((cji) this.b.ay.a()).w()).map(new Function() { // from class: cta
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo39andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    @Override // java.util.function.Function
                    public final Object apply(Object obj6) {
                        return new iwi(ctc.a((Locale) obj6), 1610612736L, new iko(200, 0));
                    }

                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).collect(Collectors.toCollection(new Supplier() { // from class: ctb
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new HashSet();
                    }
                }));
                ogl.V(set);
                return set;
            case 182:
                int i6 = ctc.b;
                return new iwi("captions_i18n_v0_mandatory", 104857600L, new iko(200, 0));
            case 183:
                int i7 = ctc.b;
                return new iwi("captions_v1", 419430400L);
            case 184:
                return new iwi("actions-ranking-table", 10485760L);
            case 185:
                heg hegVar = bwo.a;
                return new iwi("model-reader", 20971520L);
            case 186:
                return new iwi("speech-recognition", 2147483648L);
            case 187:
                return new iwi("kg_collections_table", 10485760L);
            case 188:
                return new iwi("sentence_piece_tokenizer", 10485760L);
            case 189:
                return new iwi("text-classifier-annotator", 20971520L);
            case 190:
                return new iwi("text-classifier-actions", 36700160L);
            case 191:
                return new iwi("text-classifier-langid", 10485760L);
            case 192:
                return new fhq((ctl) this.b.aM.a(), (nxn) this.b.aN.a());
            case 193:
                return new nxn((cji) this.b.ay.a());
            case 194:
                bkc bkcVar11 = this.b;
                return new cgk(bkcVar11.b(), Optional.of(bkcVar11.aU), (cji) this.b.ay.a());
            case 195:
                lph lphVar10 = dwy.a;
                return new cgc((AudioManager) ((Context) this.b.a.a()).getSystemService(AudioManager.class), dvg.a);
            case 196:
                AudioManager audioManager = (AudioManager) ((Context) this.b.a.a()).getSystemService(AudioManager.class);
                lph lphVar11 = dwy.a;
                return new cfh(audioManager, dvg.a, (hnd) this.b.F.a());
            case 197:
                bkc bkcVar12 = this.b;
                neh nehVar = bkcVar12.aS;
                neh nehVar2 = bkcVar12.aT;
                cez cezVar = (cez) bkcVar12.aQ.a();
                Context context15 = (Context) this.b.a.a();
                boolean d = dph.d();
                if (d) {
                    a = nehVar2.a();
                } else {
                    a = nehVar.a();
                }
                lph lphVar12 = dwy.a;
                return new ddr((cfc) a, dvg.a, cezVar, context15.getPackageManager(), d);
            case 198:
                return new ddw((Context) this.b.a.a(), (maq) this.b.aR.a());
            case 199:
                lph lphVar13 = dwy.a;
                mar marVar3 = dvg.a;
                ogl.V(marVar3);
                return marVar3;
            default:
                throw new AssertionError(i);
        }
    }

    /* JADX WARN: Type inference failed for: r3v18, types: [opc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v23, types: [ooa, java.lang.Object] */
    private final Object d() {
        Iterable y;
        Iterable y2;
        Iterable y3;
        Iterable y4;
        Iterable y5;
        int i = this.a;
        switch (i) {
            case 200:
                return new ddt((Context) this.b.a.a(), (maq) this.b.aR.a());
            case 201:
                return new ctx((cpd) this.b.aB.a(), (cnt) this.b.aE.a(), (crf) this.b.aP.a(), (cji) this.b.ay.a(), (cly) this.b.aX.a(), Optional.of((clv) this.b.aW.a()), Optional.of((dgf) this.b.aY.a()), dxm.b());
            case 202:
                return new cma(Optional.of((clv) this.b.aW.a()), (cji) this.b.ay.a(), dxm.b());
            case 203:
                return new cmw((crf) this.b.aP.a(), (cpd) this.b.aB.a(), (cnt) this.b.aE.a(), (cji) this.b.ay.a(), Optional.empty(), dxk.b(), (bdy) this.b.ab.a());
            case 204:
                dgk c = this.b.c();
                lph lphVar = dwy.a;
                mar marVar = dwv.a;
                ogl.V(marVar);
                return new dgw((Context) this.b.a.a(), c, marVar);
            case 205:
                Context context = (Context) this.b.a.a();
                cfb cfbVar = (cfb) this.b.aV.a();
                cpd cpdVar = (cpd) this.b.aB.a();
                ekz ekzVar = (ekz) this.b.an.a();
                cji cjiVar = (cji) this.b.ay.a();
                dct dctVar = (dct) this.b.ba.a();
                cic cicVar = (cic) this.b.aK.a();
                cot cotVar = (cot) this.b.aJ.a();
                cnt cntVar = (cnt) this.b.aE.a();
                Object a = this.b.bc.a();
                lxu lxuVar = (lxu) this.b.c.a();
                bkc bkcVar = this.b;
                Optional empty = Optional.empty();
                Optional of = Optional.of((clv) bkcVar.aW.a());
                Optional of2 = Optional.of((dgf) this.b.aY.a());
                ddi ddiVar = (ddi) a;
                lph lphVar2 = dwy.a;
                return new ddf(context, cfbVar, cpdVar, ekzVar, cjiVar, dctVar, cicVar, cotVar, cntVar, ddiVar, dvg.a, empty, of, of2);
            case 206:
                return new dcv((Context) this.b.a.a());
            case 207:
                lph lphVar3 = dwy.a;
                return new ddi((bdy) this.b.bb.a(), dvg.a);
            case 208:
                return new bdy((obt) this.b.a, (byte[]) null);
            case 209:
                Context context2 = (Context) this.b.a.a();
                bkc bkcVar2 = this.b;
                return new cdi(context2, (cji) this.b.ay.a(), (cpd) this.b.aB.a(), (CaptioningManager) context2.getSystemService(CaptioningManager.class), (AudioManager) context2.getSystemService(AudioManager.class), (crk) this.b.aI.a(), (cly) this.b.aX.a(), dxk.b(), (efw) bkcVar2.b.a());
            case 210:
                SharedPreferences sharedPreferences = ((Context) this.b.a.a()).getSharedPreferences("com.google.android.apps.miphone.aiai.captions.prefs.multiprocess", 0);
                ogl.V(sharedPreferences);
                return sharedPreferences;
            case 211:
                bkc bkcVar3 = this.b;
                return new ClipboardGathererImpl((ClipboardManager) this.b.bg.a(), lhz.J((ebz) bkcVar3.bi.a(), (ebz) bkcVar3.bk.a()), dxs.b());
            case 212:
                ClipboardManager clipboardManager = (ClipboardManager) ((Context) this.b.a.a()).getSystemService("clipboard");
                ogl.V(clipboardManager);
                return clipboardManager;
            case 213:
                return new ecg((Context) this.b.a.a(), (hdy) this.b.bh.a());
            case 214:
                final ecd ecdVar = new ecd(((ggp) this.b.e.a()).e(hej.DEVICE_PERSONALIZATION_SERVICES, dxs.b()));
                ((hen) ecdVar.a).d.x(new hea() { // from class: ecc
                    @Override // defpackage.hea
                    public final void a(List list) {
                        if (hfc.h(list, "Odi__")) {
                            ecd.this.d();
                        }
                    }
                });
                return ecdVar;
            case 215:
                byy byyVar = (byy) this.b.bj.a();
                ogo.e(byyVar, "inputSessionManager");
                ebz e = byyVar.e();
                ogo.d(e, "getClipDataProcessor(...)");
                ogl.V(e);
                return e;
            case 216:
                return new byy();
            case 217:
                return new SpeechSuperpackDirGenerator((iwp) this.b.aL.a(), (hdy) this.b.E.a(), (hdy) this.b.bl.a(), dyb.b(), (mar) this.b.I.a());
            case 218:
                final giv givVar = new giv(((ggp) this.b.e.a()).e(hej.DEVICE_PERSONALIZATION_SERVICES, dyb.b()));
                ((hen) givVar.y).d.x(new hea() { // from class: giu
                    @Override // defpackage.hea
                    public final void a(List list) {
                        if (hfc.h(list, "SpeechRecognitionService__")) {
                            giv.this.d();
                        }
                    }
                });
                return givVar;
            case 219:
                return new IntentGeneratorInitializer(nec.b(this.b.bn), (hdy) this.b.au.a());
            case 220:
                return new nvp((Context) this.b.a.a());
            case 221:
                egr egrVar = (egr) this.b.o.a();
                return new LensFeatureLoggerImpl(Optional.of((ehd) this.b.i.a()), (gcr) this.b.bo.a());
            case 222:
                return new gcz((Context) this.b.a.a(), (hdy) this.b.aw.a(), Optional.of((hdy) this.b.au.a()));
            case 223:
                iys iysVar = (iys) this.b.bC.a();
                bkc bkcVar4 = this.b;
                fxn cl = bkc.cl();
                fzb fzbVar = (fzb) bkcVar4.bQ.a();
                fvz fvzVar = (fvz) this.b.bJ.a();
                jay jayVar = (jay) this.b.bR.a();
                nzn nznVar = (nzn) this.b.bN.a();
                ogo.e(iysVar, "chronicle");
                ogo.e(fzbVar, "conversationTaskProcessor");
                ogo.e(fvzVar, "configReader");
                ogo.e(jayVar, "policy");
                ogo.e(nznVar, "diagnosticsLogger");
                oms omsVar = efh.a;
                return new ConversationTaskQueueImpl(iysVar, fzbVar, jayVar, cl, fvzVar, nznVar, efh.g);
            case 224:
                iyl iylVar = (iyl) this.b.by.a();
                hgz hgzVar = (hgz) this.b.bz.a();
                ftc ftcVar = (ftc) this.b.bB.a();
                ogo.e(iylVar, "context");
                ogo.e(hgzVar, "engine");
                ogo.e(ftcVar, "flags");
                ogo.e(iylVar, "context");
                ogo.e(hgzVar, "engine");
                ogo.e(ftcVar, "flags");
                jas jasVar = (jas) ftcVar.a.c();
                if (!jasVar.a && !jasVar.b) {
                    ogo.w(new oos(ftcVar.a, new duo(null)), olf.a);
                    return new jav(iylVar, hgzVar, new jau(jat.b, new hjl((byte[]) null)), ftcVar);
                }
                return new jaw(true);
            case 225:
                bkc bkcVar5 = this.b;
                jfr jfrVar = (jfr) bkcVar5.br.a();
                ogo.e(jfrVar, "impl");
                ogl.V(jfrVar);
                jfr jfrVar2 = (jfr) bkcVar5.bs.a();
                ogo.e(jfrVar2, "impl");
                ogl.V(jfrVar2);
                jfr jfrVar3 = (jfr) bkcVar5.bt.a();
                ogo.e(jfrVar3, "impl");
                ogl.V(jfrVar3);
                jfr jfrVar4 = (jfr) bkcVar5.bu.a();
                ogo.e(jfrVar4, "impl");
                ogl.V(jfrVar4);
                lhz M = lhz.M(jfrVar, jfrVar2, jfrVar3, jfrVar4, new dpz());
                iym iymVar = (iym) this.b.bw.a();
                ico icoVar = (ico) this.b.bx.a();
                ogo.e(M, "providers");
                ogo.e(iymVar, "policySet");
                ogo.e(icoVar, "dtdSet");
                return new iyl(M, ode.a, iymVar, icoVar, new jfz(null));
            case 226:
                jes jesVar = (jes) this.b.bp.a();
                jfy jfyVar = (jfy) this.b.bq.a();
                ogo.e(jesVar, "entityStreamProvider");
                ogo.e(jfyVar, "timeSource");
                izd izdVar = jca.a;
                jbw jbwVar = jbw.a;
                ogo.d(jbwVar, "getDefaultInstance(...)");
                hjl.u(jbwVar);
                return new jfr(izdVar, jesVar, obr.D(new ocb(jby.class, new jde(jfyVar, 0)), new ocb(jcd.class, jdf.a)));
            case 227:
                return new jes();
            case 228:
                int i2 = jfy.a;
                return jfx.a;
            case 229:
                jes jesVar2 = (jes) this.b.bp.a();
                jfy jfyVar2 = (jfy) this.b.bq.a();
                ogo.e(jesVar2, "entityStreamProvider");
                ogo.e(jfyVar2, "timeSource");
                izd izdVar2 = jbs.a;
                jbo jboVar = jbo.a;
                ogo.d(jboVar, "getDefaultInstance(...)");
                hjl.u(jboVar);
                return new jfr(izdVar2, jesVar2, obr.D(new ocb(jbq.class, new jde(jfyVar2, 1)), new ocb(jbv.class, jdd.a)));
            case 230:
                jes jesVar3 = (jes) this.b.bp.a();
                jfy jfyVar3 = (jfy) this.b.bq.a();
                ogo.e(jesVar3, "entityStreamProvider");
                ogo.e(jfyVar3, "timeSource");
                izd izdVar3 = jcj.a;
                jcf jcfVar = jcf.a;
                ogo.d(jcfVar, "getDefaultInstance(...)");
                hjl.u(jcfVar);
                return new jfr(izdVar3, jesVar3, obr.D(new ocb(jch.class, new jde(jfyVar3, 2)), new ocb(jcm.class, jdg.a)));
            case 231:
                jes jesVar4 = (jes) this.b.bp.a();
                jfy jfyVar4 = (jfy) this.b.bq.a();
                ogo.e(jesVar4, "entityStreamProvider");
                ogo.e(jfyVar4, "timeSource");
                izd izdVar4 = jec.a;
                jdy jdyVar = jdy.a;
                ogo.d(jdyVar, "getDefaultInstance(...)");
                hjl.u(jdyVar);
                return new jfr(izdVar4, jesVar4, obr.D(new ocb(jea.class, new jel(jfyVar4)), new ocb(jef.class, jem.a)));
            case 232:
                bkc bkcVar6 = this.b;
                lhx E = lhz.E(5);
                csx csxVar = (csx) bkcVar6.bv.a();
                jgc jgcVar = jgg.a;
                ogo.e(csxVar, "chronicleHost");
                jay a2 = jgg.a.a((jga) csxVar.b);
                if (a2 == null) {
                    y = ode.a;
                } else {
                    y = obr.y(a2);
                }
                ogl.V(y);
                E.i(y);
                csx csxVar2 = (csx) bkcVar6.bv.a();
                jgc jgcVar2 = jgs.a;
                ogo.e(csxVar2, "chronicleHost");
                jay a3 = jgs.a.a((jga) csxVar2.b);
                if (a3 == null) {
                    y2 = ode.a;
                } else {
                    y2 = obr.y(a3);
                }
                ogl.V(y2);
                E.i(y2);
                csx csxVar3 = (csx) bkcVar6.bv.a();
                jgc jgcVar3 = jgj.a;
                ogo.e(csxVar3, "chronicleHost");
                jay a4 = jgj.a.a((jga) csxVar3.b);
                if (a4 == null) {
                    y3 = ode.a;
                } else {
                    y3 = obr.y(a4);
                }
                ogl.V(y3);
                E.i(y3);
                csx csxVar4 = (csx) bkcVar6.bv.a();
                jgc jgcVar4 = jgl.a;
                ogo.e(csxVar4, "chronicleHost");
                jay a5 = jgl.a.a((jga) csxVar4.b);
                if (a5 == null) {
                    y4 = ode.a;
                } else {
                    y4 = obr.y(a5);
                }
                ogl.V(y4);
                E.i(y4);
                csx csxVar5 = (csx) bkcVar6.bv.a();
                jgc jgcVar5 = jgq.a;
                ogo.e(csxVar5, "chronicleHost");
                jay a6 = jgq.a.a((jga) csxVar5.b);
                if (a6 == null) {
                    y5 = ode.a;
                } else {
                    y5 = obr.y(a6);
                }
                ogl.V(y5);
                E.i(y5);
                lhz f = E.f();
                ogo.e(f, "policies");
                return new iym(f);
            case 233:
                return new csx((ebm) this.b.q.a());
            case 234:
                Set M2 = this.b.M();
                ogo.e(M2, "dtds");
                return new ico(M2);
            case 235:
                izd izdVar5 = jbs.a;
                ogl.V(izdVar5);
                return izdVar5;
            case 236:
                izd izdVar6 = dpc.a;
                ogl.V(izdVar6);
                return izdVar6;
            case 237:
                izd izdVar7 = jdq.a;
                ogl.V(izdVar7);
                return izdVar7;
            case 238:
                izd izdVar8 = jdn.a;
                ogl.V(izdVar8);
                return izdVar8;
            case 239:
                izd izdVar9 = jdk.a;
                ogl.V(izdVar9);
                return izdVar9;
            case 240:
                izd izdVar10 = fxy.a;
                ogl.V(izdVar10);
                return izdVar10;
            case 241:
                izd izdVar11 = dou.a;
                ogl.V(izdVar11);
                return izdVar11;
            case 242:
                izd izdVar12 = fkr.a;
                ogl.V(izdVar12);
                return izdVar12;
            case 243:
                izd izdVar13 = fyd.a;
                ogl.V(izdVar13);
                return izdVar13;
            case 244:
                izd izdVar14 = gbw.a;
                ogl.V(izdVar14);
                return izdVar14;
            case 245:
                izd izdVar15 = doy.a;
                ogl.V(izdVar15);
                return izdVar15;
            case 246:
                izd izdVar16 = doq.a;
                ogl.V(izdVar16);
                return izdVar16;
            case 247:
                izd izdVar17 = dpr.a;
                ogl.V(izdVar17);
                return izdVar17;
            case 248:
                izd izdVar18 = dro.a;
                ogl.V(izdVar18);
                return izdVar18;
            case 249:
                izd izdVar19 = drl.a;
                ogl.V(izdVar19);
                return izdVar19;
            case 250:
                izd izdVar20 = fxt.a;
                ogl.V(izdVar20);
                return izdVar20;
            case 251:
                izd izdVar21 = fxq.a;
                ogl.V(izdVar21);
                return izdVar21;
            case 252:
                izd izdVar22 = fxm.a;
                ogl.V(izdVar22);
                return izdVar22;
            case 253:
                izd izdVar23 = fxc.a;
                ogl.V(izdVar23);
                return izdVar23;
            case 254:
                izd izdVar24 = fwy.a;
                ogl.V(izdVar24);
                return izdVar24;
            case 255:
                izd izdVar25 = dqp.a;
                ogl.V(izdVar25);
                return izdVar25;
            case 256:
                izd izdVar26 = dpn.a;
                ogl.V(izdVar26);
                return izdVar26;
            case 257:
                izd izdVar27 = fhn.a;
                ogl.V(izdVar27);
                return izdVar27;
            case 258:
                izd izdVar28 = dok.a;
                ogl.V(izdVar28);
                return izdVar28;
            case 259:
                izd izdVar29 = fva.a;
                ogl.V(izdVar29);
                return izdVar29;
            case 260:
                izd izdVar30 = gam.a;
                ogl.V(izdVar30);
                return izdVar30;
            case 261:
                izd izdVar31 = grw.a;
                ogl.V(izdVar31);
                return izdVar31;
            case 262:
                izd izdVar32 = gsa.a;
                ogl.V(izdVar32);
                return izdVar32;
            case 263:
                izd izdVar33 = fwu.a;
                ogl.V(izdVar33);
                return izdVar33;
            case 264:
                izd izdVar34 = fyh.a;
                ogl.V(izdVar34);
                return izdVar34;
            case 265:
                izd izdVar35 = dpg.a;
                ogl.V(izdVar35);
                return izdVar35;
            case 266:
                izd izdVar36 = don.a;
                ogl.V(izdVar36);
                return izdVar36;
            case 267:
                izd izdVar37 = drz.a;
                ogl.V(izdVar37);
                return izdVar37;
            case 268:
                izd izdVar38 = dsg.a;
                ogl.V(izdVar38);
                return izdVar38;
            case 269:
                izd izdVar39 = dsj.a;
                ogl.V(izdVar39);
                return izdVar39;
            case 270:
                izd izdVar40 = dsc.a;
                ogl.V(izdVar40);
                return izdVar40;
            case 271:
                izd izdVar41 = fve.a;
                ogl.V(izdVar41);
                return izdVar41;
            case 272:
                izd izdVar42 = dpk.a;
                ogl.V(izdVar42);
                return izdVar42;
            case 273:
                izd izdVar43 = jdx.a;
                ogl.V(izdVar43);
                return izdVar43;
            case 274:
                izd izdVar44 = jca.a;
                ogl.V(izdVar44);
                return izdVar44;
            case 275:
                izd izdVar45 = jca.b;
                ogl.V(izdVar45);
                return izdVar45;
            case 276:
                izd izdVar46 = jdu.a;
                ogl.V(izdVar46);
                return izdVar46;
            case 277:
                izd izdVar47 = jcj.a;
                ogl.V(izdVar47);
                return izdVar47;
            case 278:
                izd izdVar48 = jec.a;
                ogl.V(izdVar48);
                return izdVar48;
            case 279:
                return new hgz();
            case 280:
                edh edhVar = (edh) this.b.s.a();
                jio jioVar = (jio) this.b.bA.a();
                ogo.e(edhVar, "configFlagReader");
                ogo.e(jioVar, "policyFlags");
                lph lphVar4 = edn.a;
                edj e2 = doz.e(doz.d(edhVar, jioVar), dqq.a);
                final ope a7 = opf.a(e2.f());
                e2.g(new hel() { // from class: dqr
                    @Override // defpackage.hel
                    public final void m(Object obj, Object obj2) {
                        jas jasVar2 = (jas) obj2;
                        ope.this.d((jas) obj);
                    }
                });
                return new ftc(a7);
            case 281:
                return new nep((jin) this.b.s.a());
            case 282:
                return new fyw((iys) this.b.bC.a(), (jay) this.b.bD.a(), bkc.cl(), (fyn) this.b.bO.a(), new lmy((fvt) this.b.bF.a()), (lxu) this.b.c.a(), Optional.of((fzp) this.b.bP.a()), (nzn) this.b.bN.a());
            case 283:
                csx csxVar6 = (csx) this.b.bv.a();
                jgc jgcVar6 = jgq.a;
                ogo.e(csxVar6, "chronicleHost");
                return jgq.a.b(csxVar6);
            case 284:
                return new fzl((fyl) this.b.bG.a(), new fze((fyl) this.b.bG.a()), (fzo) this.b.bL.a(), (nzn) this.b.bN.a(), (iys) this.b.bC.a(), (lxu) this.b.c.a());
            case 285:
                lmi lmiVar = lmi.a;
                bkc.cl();
                return new fzd((iys) this.b.bC.a(), lmiVar, (dqg) this.b.bF.a());
            case 286:
                jfj jfjVar = (jfj) this.b.bE.a();
                lmi lmiVar2 = lmi.a;
                ogo.e(jfjVar, "dataStorageCache");
                ogo.e(lmiVar2, "chronicleLabels");
                ogo.e(lmiVar2, "deletionListeners");
                oms omsVar2 = efh.a;
                return new dqm(jfjVar, lmiVar2, lmiVar2, efh.i, efh.h, dqm.c);
            case 287:
                int i3 = jfy.a;
                return new jfm();
            case 288:
                return new fzo((fvz) this.b.bJ.a(), (ekz) this.b.ak.a(), (fym) this.b.bK.a());
            case 289:
                edh edhVar2 = (edh) this.b.s.a();
                jio jioVar2 = (jio) this.b.bH.a();
                ekz ekzVar2 = (ekz) this.b.ak.a();
                edk edkVar = (edk) this.b.bI.a();
                lmi lmiVar3 = lmi.a;
                ogo.e(edhVar2, "configFlagReader");
                ogo.e(jioVar2, "conversationsFlagsBase");
                ogo.e(ekzVar2, "settingsReader");
                ogo.e(edkVar, "pecanConfigMerger");
                ogo.e(lmiVar3, "featureFlagConfigs");
                lph lphVar5 = edn.a;
                edn d = doz.d(edhVar2, jioVar2);
                return new fvz(edhVar2, jioVar2, ekzVar2, edkVar, lmiVar3, d, dph.g(ekzVar2, d, edkVar));
            case 290:
                return new nfc((jin) this.b.s.a());
            case 291:
                return new fvy(lmi.a);
            case 292:
                return new fzg((fvz) this.b.bJ.a(), lmi.a);
            case 293:
                ftc ftcVar2 = (ftc) this.b.bM.a();
                ogo.e(ftcVar2, "loggerWrapperProvider");
                lph lphVar6 = flt.a;
                ogo.d(lphVar6, "people(...)");
                Duration ofMinutes = Duration.ofMinutes(5L);
                ogo.d(ofMinutes, "ofMinutes(...)");
                ogo.e(lphVar6, "logger");
                ogo.e(ofMinutes, "ttl");
                return new nzn(lphVar6, ofMinutes, (lxu) ftcVar2.a);
            case 294:
                return new ftc((lxu) this.b.c.a());
            case 295:
                return new fzu((Context) this.b.a.a());
            case 296:
                csx csxVar7 = (csx) this.b.bv.a();
                jgc jgcVar7 = jgj.a;
                ogo.e(csxVar7, "chronicleHost");
                return jgj.a.b(csxVar7);
            case 297:
                edh edhVar3 = (edh) this.b.s.a();
                enu enuVar = new enu();
                jio jioVar3 = (jio) this.b.bS.a();
                ogo.e(edhVar3, "configFlagReader");
                ogo.e(jioVar3, "nativeFlags");
                lph lphVar7 = edn.a;
                return doz.e(doz.d(edhVar3, jioVar3), enuVar);
            case 298:
                return new nfa((jin) this.b.s.a());
            case 299:
                return new ScreenshotInitializer((ehd) this.b.i.a(), (hdy) this.b.au.a());
            default:
                throw new AssertionError(i);
        }
    }

    private final Object e() {
        hsc hrzVar;
        int i = this.a;
        switch (i) {
            case 300:
                return lhz.J((bnt) this.b.bV.a(), (bnt) this.b.bX.a());
            case 301:
                final hdy hdyVar = (hdy) this.b.A.a();
                final ivg ivgVar = (ivg) this.b.B.a();
                return new bnt() { // from class: com.google.android.apps.miphone.aiai.common.superpacks.logging.SuperpacksLoggingModule$$ExternalSyntheticLambda1
                    @Override // defpackage.bnt
                    public final void k() {
                        hdy hdyVar2 = hdy.this;
                        if (((eox) hdyVar2.f()).g) {
                            final ivg ivgVar2 = ivgVar;
                            long j = ivf.a;
                            ivl.a.a(ivgVar2);
                            hdyVar2.g(new hel() { // from class: epm
                                @Override // defpackage.hel
                                public final void m(Object obj, Object obj2) {
                                    boolean z = ((eox) obj2).g;
                                    ivg ivgVar3 = ivg.this;
                                    boolean z2 = ((eox) obj).g;
                                    if (z) {
                                        if (!z2) {
                                            long j2 = ivf.a;
                                            ivl.a.b(ivgVar3);
                                        }
                                    } else if (z2) {
                                        long j3 = ivf.a;
                                        ivl.a.a(ivgVar3);
                                    }
                                }
                            });
                        }
                    }
                };
            case 302:
                return egn.b((Context) this.b.a.a(), Optional.of((hdy) this.b.bW.a()), Optional.of((hnd) this.b.F.a()), dxs.b());
            case 303:
                return egl.b((ekz) this.b.ai.a(), (ggp) this.b.e.a(), dxs.b());
            case 304:
                return new eqf((dph) this.b.bZ.a(), Optional.of((dph) this.b.ca.a()));
            case 305:
                return new dph();
            case 306:
                return new dph();
            case 307:
                return new egw();
            case 308:
                return ehw.b((edh) this.b.s.a(), (jio) this.b.cd.a());
            case 309:
                return new ner((jin) this.b.s.a());
            case 310:
                Set<aql> B = this.b.B();
                apd apdVar = new apd();
                for (aql aqlVar : B) {
                    apdVar.b(aqlVar);
                }
                return apdVar;
            case 311:
                return dul.b((mpe) this.b.cf.a());
            case 312:
                return duk.b((Context) this.b.a.a());
            case 313:
                return new eol(this.b.cC());
            case 314:
                return new enr((Context) this.b.a.a(), ens.b(), (hdy) this.b.bT.a());
            case 315:
                return new eoa((egr) this.b.o.a(), this.b.g());
            case 316:
                bkc bkcVar = this.b;
                joc m = bkcVar.m();
                jpm jpmVar = (jpm) bkcVar.cn.a();
                bkc bkcVar2 = this.b;
                jir jirVar = (jir) this.b.T.a();
                gjq.b().booleanValue();
                gjp.b().booleanValue();
                return new jmn(m, jpmVar, Optional.empty(), (maq) bkcVar2.I.a(), (jlv) this.b.co.a(), jirVar);
            case 317:
                nzn nznVar = (nzn) this.b.H.a();
                jpb jpbVar = (jpb) this.b.V.a();
                jlv jlvVar = (jlv) this.b.M.a();
                jop jopVar = (jop) this.b.K.a();
                bkc bkcVar3 = this.b;
                bkc bkcVar4 = this.b;
                return new jpm(nznVar, jpbVar, jlvVar, jopVar, bkcVar3.v(), (jir) bkcVar3.T.a(), bkcVar4.l(), bkcVar4.n(), (maq) bkcVar4.I.a(), dyb.b());
            case 318:
                bkc bkcVar5 = this.b;
                return new hrl(bkcVar5.s(), bkcVar5.cl);
            case 319:
                bkc.cq();
                bkc bkcVar6 = this.b;
                hso ck = bkc.ck();
                bkcVar6.cs();
                bkc bkcVar7 = this.b;
                hsc hscVar = (hsc) this.b.ck.a();
                return hra.b((ThreadFactory) this.b.ch.a(), (mar) this.b.ci.a(), ck, kyi.a, (ico) bkcVar7.cj.a());
            case 320:
                return new hsg(10);
            case 321:
                mar j = gsc.j();
                ogl.V(j);
                return j;
            case 322:
                Executor executor = (Executor) this.b.ci.a();
                return new ico();
            case 323:
                lgy lgyVar = lmh.a;
                int i2 = ((lmh) lgyVar).c;
                if (i2 != 0) {
                    if (i2 == 1) {
                        hrzVar = (hsc) hgz.w(lgyVar.keySet());
                    } else {
                        throw new IllegalArgumentException("More than 1 ThreadMonitoringConfiguration");
                    }
                } else {
                    hrzVar = new hrz();
                }
                hrzVar.d();
                hrzVar.d();
                hrzVar.d();
                hrzVar.e();
                hrzVar.e();
                hgz.ao(true, "ThreadMonitoringConfiguration.threadCountThreshold must be positive but found %s", 1000);
                hrzVar.a();
                hrzVar.a();
                hrzVar.a();
                hrzVar.b();
                hrzVar.b();
                hgz.ao(true, "ThreadMonitoringConfiguration.queueSizeThreshold must be positive but found %s", 1000);
                hrzVar.c();
                hrzVar.c();
                hrzVar.c();
                hrzVar.f();
                hrzVar.f();
                hgz.ap(true, "ThreadMonitoringConfiguration.taskTimeoutDuration must be positive but found %s", 1L);
                ogl.V(hrzVar);
                return hrzVar;
            case 324:
                bkc bkcVar8 = this.b;
                return new jlv(bkcVar8.aj(), (maq) bkcVar8.I.a(), "ManagerRequests", true);
            case 325:
                return new ihj(new chy(this.b));
            case 326:
                return new fqf((egr) this.b.o.a());
            case 327:
                return new doz();
            case 328:
                return ejy.b((edh) this.b.s.a(), (jio) this.b.ct.a());
            case 329:
                return new nfg((jin) this.b.s.a());
            case 330:
                return new ftc((lqs) this.b.cx.a());
            case 331:
                bkc bkcVar9 = this.b;
                return new eew(bkcVar9.D(), (hdy) bkcVar9.cw.a());
            case 332:
                return new efa((hdy) this.b.cw.a());
            case 333:
                return efc.b((edh) this.b.s.a(), new efd(), (jio) this.b.cv.a());
            case 334:
                return new ney((jin) this.b.s.a());
            case 335:
                dle dleVar = (dle) this.b.cz.a();
                clx clxVar = (clx) this.b.aG.a();
                cpc cpcVar = (cpc) this.b.aA.a();
                cji cjiVar = (cji) this.b.ay.a();
                bkc bkcVar10 = this.b;
                Optional empty = Optional.empty();
                mar b = dxk.b();
                lxu lxuVar = (lxu) bkcVar10.c.a();
                return new dnn(dleVar, clxVar, cpcVar, cjiVar, empty, b, (Executor) this.b.cA.a(), Optional.of(new dor()), (cnt) this.b.aE.a());
            case 336:
                return new dle((Context) this.b.a.a());
            case 337:
                return dxr.b();
            case 338:
                return new wr(null);
            case 339:
                return new bdy((obt) this.b.aA);
            case 340:
                return new ehi((ehn) this.b.i.a(), dxs.b());
            case 341:
                return dum.b((jes) this.b.cg.a());
            case 342:
                return new buc();
            case 343:
                lph lphVar = dwy.a;
                return new hdq((ndp) this.b.cG.a(), dwx.a);
            case 344:
                return new ndp();
            case 345:
                return cgy.b((crf) this.b.aP.a(), (cnt) this.b.aE.a(), (cic) this.b.aK.a(), (cot) this.b.aJ.a(), (cpe) this.b.cL.a());
            case 346:
                return new cpi((Context) this.b.a.a(), Optional.of((cpe) this.b.cK.a()));
            case 347:
                return new cpt((Context) this.b.a.a(), (ftc) this.b.cJ.a());
            case 348:
                return elx.b(this.b.S());
            case 349:
                ekh ekhVar = (ekh) this.b.cI.a();
                fha.c(ekhVar);
                ogl.V(ekhVar);
                return ekhVar;
            case 350:
                fil filVar = (fil) this.b.m.a();
                fic.b(filVar);
                return filVar;
            case 351:
                return cpr.b((SharedPreferences) this.b.bf.a());
            case 352:
                return ftl.b((Context) this.b.a.a(), (SharedPreferences) this.b.ah.a());
            case 353:
                return new cad((Context) this.b.a.a(), (SharedPreferences) this.b.ah.a());
            case 354:
                return new fth();
            case 355:
                return new dqu((jfj) this.b.bE.a(), dxu.b());
            case 356:
                return bmy.b((bno) this.b.cP.a(), dxw.b());
            case 357:
                return bnn.b((Context) this.b.a.a());
            case 358:
                return bmx.b((Context) this.b.a.a(), (ActionInvocationDatabase) this.b.cR.a(), dxw.b());
            case 359:
                return blh.b((Context) this.b.a.a());
            case 360:
                return bna.b((ActionDatabase) this.b.ac.a(), dxu.b());
            case 361:
                bpq bpqVar = (bpq) this.b.dg.a();
                egv egvVar = (egv) this.b.cc.a();
                nzn nznVar2 = (nzn) this.b.dh.a();
                gkb gkbVar = (gkb) this.b.di.a();
                nzn nznVar3 = (nzn) this.b.dk.a();
                bkp bkpVar = (bkp) this.b.dn.a();
                bko bkoVar = (bko) this.b.dp.a();
                hdy hdyVar2 = (hdy) this.b.cV.a();
                bkc bkcVar11 = this.b;
                return new goe(bpqVar, egvVar, nznVar2, nznVar3, bkpVar, bkoVar, hdyVar2, lmi.a, bkcVar11.U(), Optional.of((ehd) bkcVar11.i.a()), (icq) this.b.dq.a(), dxu.b(), (nzn) this.b.ds.a());
            case 362:
                gor gorVar = (gor) this.b.de.a();
                ggp ggpVar = (ggp) this.b.cY.a();
                gnk gnkVar = (gnk) this.b.df.a();
                gps gpsVar = (gps) this.b.cX.a();
                egr egrVar = (egr) this.b.o.a();
                egq egqVar = (egq) this.b.aD.a();
                lxu lxuVar2 = (lxu) this.b.c.a();
                gon gonVar = new gon(gorVar, ggpVar, gnkVar, gpsVar, egrVar, egqVar, (hdy) this.b.cV.a());
                gonVar.f();
                return gonVar;
            case 363:
                Context context = (Context) this.b.a.a();
                ggp ggpVar2 = (ggp) this.b.cY.a();
                gou gouVar = new gou(context, (gri) this.b.dd.a(), (hdy) this.b.cV.a(), dye.b(), (ege) this.b.bX.a());
                gouVar.g();
                return gouVar;
            case 364:
                return new ggp((gps) this.b.cX.a(), (byte[]) null);
            case 365:
                return gpy.b((gpu) this.b.cW.a());
            case 366:
                return gpz.b((gpf) this.b.cU.a(), (hdy) this.b.cV.a(), dxv.b());
            case 367:
                return new gpp((iwp) this.b.aL.a(), dxv.b());
            case 368:
                return gnq.b((ggp) this.b.e.a(), dxs.b());
            case 369:
                return new grn((Context) this.b.a.a(), (grj) this.b.cZ.a(), (gqf) this.b.dc.a(), (efw) this.b.b.a(), dxv.b());
            case 370:
                return new grj((efw) this.b.b.a(), (Context) this.b.a.a());
            case 371:
                return new gqp((gpf) this.b.cU.a(), (hdy) this.b.cV.a(), (gqi) this.b.da.a(), (iwp) this.b.aL.a(), (gqr) this.b.db.a());
            case 372:
                return new gqq();
            case 373:
                return new gqv((gpf) this.b.cU.a(), (iwp) this.b.aL.a(), (hdy) this.b.cV.a());
            case 374:
                return new gno((hdy) this.b.cV.a());
            case 375:
                return new nzn();
            case 376:
                return new gkb();
            case 377:
                return ehy.b((fmj) this.b.dj.a(), (hdy) this.b.ce.a());
            case 378:
                return new fmk((Context) this.b.a.a());
            case 379:
                dxy.b();
                return new bne((bno) this.b.cP.a(), (Context) this.b.a.a(), (bmd) this.b.dl.a(), (dor) this.b.az.a(), (nzn) this.b.dm.a(), (fqf) this.b.aC.a());
            case 380:
                return bmz.b((Context) this.b.a.a(), (bma) this.b.cS.a(), (bmc) this.b.cQ.a(), (bme) this.b.cT.a(), (hdy) this.b.ad.a());
            case 381:
                fqf fqfVar = (fqf) this.b.aC.a();
                return new nzn((byte[]) null);
            case 382:
                bmf bmfVar = (bmf) this.b.dn.a();
                return new blz((bmg) this.b.f0do.a());
            case 383:
                bno bnoVar = (bno) this.b.cP.a();
                bmf bmfVar2 = (bmf) this.b.dn.a();
                return bnm.b((Context) this.b.a.a(), (hdy) this.b.ad.a(), (bmd) this.b.dl.a(), (bmc) this.b.cQ.a());
            case 384:
                return new gox((gri) this.b.dd.a(), (nzn) this.b.dh.a());
            case 385:
                hdy hdyVar3 = (hdy) this.b.cV.a();
                return new gpa((egr) this.b.o.a(), (icq) this.b.dq.a());
            case 386:
                return new icq((byte[]) null, (byte[]) null);
            case 387:
                return new nzn((ggp) this.b.dr.a(), (ekz) this.b.aj.a(), (ege) this.b.bX.a());
            case 388:
                dyc.b();
                return new ggp(new pac((ikf) this.b.C.a()));
            case 389:
                return new fio((jzm) this.b.x.a(), (eyu) this.b.j.a(), (ofi) this.b.k.a(), (okh) this.b.d.a(), this.b.P());
            case 390:
                return esw.b(lmi.a, (fam) this.b.n.a(), (lxu) this.b.c.a(), (okh) this.b.d.a(), (hdy) this.b.du.a(), (euw) this.b.dw.a());
            case 391:
                return ero.b((ggp) this.b.e.a());
            case 392:
                return evs.b((CellDatabase) this.b.dv.a());
            case 393:
                return evm.b((Context) this.b.a.a());
            case 394:
                return esx.b(lmi.a, (fam) this.b.n.a(), (lxu) this.b.c.a(), (okh) this.b.d.a(), (hdy) this.b.du.a());
            case 395:
                return esv.b(lmi.a, (fam) this.b.n.a(), (lxu) this.b.c.a(), (okh) this.b.d.a(), (eum) this.b.dx.a(), (hdy) this.b.du.a());
            case 396:
                return evr.b((CellDatabase) this.b.dv.a());
            case 397:
                return ess.b(lmi.a, (fam) this.b.n.a(), (lxu) this.b.c.a(), (okh) this.b.d.a(), (etg) this.b.dy.a(), (hdy) this.b.du.a());
            case 398:
                return evn.b((CellDatabase) this.b.dv.a());
            case 399:
                return est.b(lmi.a, (fam) this.b.n.a(), (lxu) this.b.c.a(), (okh) this.b.d.a(), (etn) this.b.dz.a(), (hdy) this.b.du.a());
            default:
                throw new AssertionError(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v170, types: [java.util.Map, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v191, types: [obt, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v60, types: [java.util.concurrent.Executor, java.lang.Object] */
    private final Object f() {
        Object obj;
        int i = this.a;
        switch (i) {
            case 400:
                return evo.b((CellDatabase) this.b.dv.a());
            case 401:
                return esr.b(lmi.a, (fam) this.b.n.a(), (lxu) this.b.c.a(), (okh) this.b.d.a(), (euc) this.b.dA.a(), (hdy) this.b.du.a(), (Context) this.b.a.a());
            case 402:
                return evq.b((CellDatabase) this.b.dv.a());
            case 403:
                return esu.b(lmi.a, (fam) this.b.n.a(), (lxu) this.b.c.a(), (okh) this.b.d.a(), (etu) this.b.dC.a(), (hdy) this.b.du.a(), (fau) this.b.y.a());
            case 404:
                return evp.b((CellDatabase) this.b.dv.a());
            case 405:
                return new bzr((bxx) this.b.ef.a(), dxg.b());
            case 406:
                return byo.b((hdy) this.b.dG.a(), (ecw) this.b.dK.a(), (edg) this.b.eb.a(), (nzn) this.b.ee.a(), (cap) this.b.dV.a(), (edc) this.b.dF.a(), Optional.of((ehd) this.b.i.a()), (hnd) this.b.F.a(), (bxv) this.b.dZ.a());
            case 407:
                return bwj.b((ekz) this.b.ao.a(), (bqt) this.b.dE.a(), (ggp) this.b.e.a(), (efw) this.b.b.a(), (edc) this.b.dF.a());
            case 408:
                lph lphVar = dwy.a;
                return new hbx((ndp) this.b.cG.a(), dwx.a);
            case 409:
                return new edx((Context) this.b.a.a());
            case 410:
                return bwm.b((ecy) this.b.dI.a(), (ecx) this.b.dJ.a(), lmi.a);
            case 411:
                return bwp.b((iwp) this.b.aL.a(), (ggp) this.b.e.a(), (hee) this.b.dH.a(), (bqt) this.b.dE.a(), dxv.b());
            case 412:
                return bwq.b();
            case 413:
                return bwt.b();
            case 414:
                return bwc.b((ecw) this.b.dK.a(), (abs) this.b.ea.a());
            case 415:
                bkc bkcVar = this.b;
                return bwb.b(bkcVar.I(), (edc) bkcVar.dF.a());
            case 416:
                return new bun((edg) this.b.dL.a(), (buj) this.b.dM.a());
            case 417:
                return bwe.b((ecw) this.b.dK.a(), (edc) this.b.dF.a(), (efw) this.b.b.a());
            case 418:
                hnd hndVar = (hnd) this.b.F.a();
                return new buj((edg) this.b.dL.a());
            case 419:
                return bva.b((edg) this.b.dN.a(), nec.b(this.b.dg), (bxv) this.b.dZ.a(), (hnd) this.b.F.a(), (Context) this.b.a.a(), (hdy) this.b.dG.a());
            case 420:
                return bwf.b((ecw) this.b.dK.a(), (edc) this.b.dF.a());
            case 421:
                return bxw.b((iys) this.b.bC.a(), (jay) this.b.bR.a(), (okh) this.b.dO.a(), (edg) this.b.dN.a(), (boe) this.b.dY.a());
            case 422:
                return bvg.b();
            case 423:
                return bxa.b((bxg) this.b.dX.a(), (bov) this.b.dU.a(), (hnd) this.b.F.a(), (hdy) this.b.dG.a());
            case 424:
                return bxn.b((Context) this.b.a.a(), (bxf) this.b.dW.a());
            case 425:
                return bwz.b((cbs) this.b.dP.a(), (bdy) this.b.dR.a(), (cap) this.b.dV.a());
            case 426:
                return cbw.b((Context) this.b.a.a());
            case 427:
                return new bdy((bdy) this.b.dQ.a(), (byte[]) null);
            case 428:
                return new bdy((Context) this.b.a.a(), (byte[]) null);
            case 429:
                bkc bkcVar2 = this.b;
                Set J = bkcVar2.J();
                hnd hndVar2 = (hnd) bkcVar2.F.a();
                return cbk.b((edg) this.b.dS.a(), (hdy) this.b.cV.a(), J, (bov) this.b.dU.a());
            case 430:
                return bwa.b((ecw) this.b.dK.a());
            case 431:
                return cbr.b((fqf) this.b.aC.a(), (egr) this.b.o.a());
            case 432:
                return new cbp((nzn) this.b.p.a(), (Executor) this.b.dT.a());
            case 433:
                return dxe.b();
            case 434:
                return new bov();
            case 435:
                return bzf.b((byy) this.b.bj.a(), (nzn) this.b.ed.a(), (okh) this.b.dO.a());
            case 436:
                return new nzn((ndp) this.b.cG.a(), dyg.b(), this.b.h());
            case 437:
                csx csxVar = (csx) this.b.bv.a();
                jgc jgcVar = jgs.a;
                ogo.e(csxVar, "chronicleHost");
                return jgs.a.b(csxVar);
            case 438:
                oms omsVar = efh.a;
                return ogy.U(efh.c.plus(new omf()));
            case 439:
                return gfd.b((ggp) this.b.e.a(), dxs.b());
            case 440:
                return new guu(this.b.A());
            case 441:
                Context context = (Context) this.b.a.a();
                return new gvl(dyf.b(), (clx) this.b.aG.a(), (cji) this.b.ay.a());
            case 442:
                lxu lxuVar = (lxu) this.b.c.a();
                return new grt((nzn) this.b.p.a(), dxh.b());
            case 443:
                Context context2 = (Context) this.b.a.a();
                nha c = nha.c(nko.c(context2, DownloadActivityStarterService.class), context2);
                c.d(5L, TimeUnit.SECONDS);
                return c.a();
            case 444:
                return new kjt((short[]) null);
            case 445:
                return new wq();
            case 446:
                return new cac((Context) this.b.a.a(), KeyboardSuggestionsSettingsActivity.class);
            case 447:
                mby u = this.b.u();
                nkq nkqVar = nkq.a;
                ogl oglVar = new ogl(null);
                hgz.ab(true, "Cross-User channel must not be used with the current UserHandle.");
                if (!"main".equals(u.b) && !"robolectric".equals(Build.FINGERPRINT)) {
                    hud.a();
                    nko a = nko.a((ComponentName) u.c.get("main"));
                    int i2 = nky.a;
                    nkx nkxVar = new nkx();
                    Object obj2 = u.f;
                    mpe mpeVar = (mpe) obj2;
                    obj = mpeVar.b(a, oglVar, nkqVar, nkxVar, (nkv) u.a, (kzi) u.e);
                } else {
                    obj = (nfx) u.d.a();
                }
                ogl.V(obj);
                return obj;
            case 448:
                nku nkuVar = new nku();
                nkuVar.b();
                return nkuVar.a();
            case 449:
                return ((par) this.b.ep.a()).l((njk) this.b.et.a());
            case 450:
                return new par((ScheduledExecutorService) this.b.eo.a(), (ScheduledExecutorService) this.b.cm.a(), (byte[]) null);
            case 451:
                bkc bkcVar3 = this.b;
                return new hrl(bkcVar3.t(), bkcVar3.cl);
            case 452:
                bkc bkcVar4 = this.b;
                int max = Math.max(2, Runtime.getRuntime().availableProcessors() - 2);
                bkcVar4.cs();
                bkc bkcVar5 = this.b;
                this.b.cr();
                return hrb.b((ThreadFactory) this.b.en.a(), (mar) this.b.ci.a(), max, kyi.a, (ico) bkcVar5.cj.a());
            case 453:
                return new hsg(0);
            case 454:
                final nco b = nec.b(this.b.es);
                Objects.requireNonNull(b);
                return new mca(new lab() { // from class: mcc
                    @Override // defpackage.lab
                    public final Object a() {
                        return (nju) nco.this.a();
                    }
                });
            case 455:
                par parVar = (par) this.b.ep.a();
                nnj nnjVar = new nnj(new nnd());
                nnjVar.b(parVar.b);
                Object obj3 = parVar.b;
                a.x(obj3, "scheduledExecutorService");
                nnjVar.b = new nqu(obj3);
                nnjVar.c((nhf) this.b.er.a());
                nju a2 = nnjVar.a();
                try {
                    ((nxa) a2).e();
                    return a2;
                } catch (IOException e) {
                    throw new IllegalStateException("Failed to start in-process server!", e);
                }
            case 456:
                return new mcb(this.b.z());
            case 457:
                bkc bkcVar6 = this.b;
                return new gkj((jlp) this.b.eq.a(), (jky) this.b.U.a(), bkcVar6.p(), (mar) bkcVar6.I.a());
            case 458:
                jkz jkzVar = (jkz) this.b.cp.a();
                jlv jlvVar = (jlv) this.b.co.a();
                Context context3 = (Context) this.b.a.a();
                jir jirVar = (jir) this.b.T.a();
                gjq.b().booleanValue();
                return new jlp(jkzVar, jlvVar, context3, jirVar, (maq) this.b.I.a());
            case 459:
                hnd hndVar3 = (hnd) this.b.F.a();
                return new hrx(bkc.cn(), kyi.a);
            case 460:
                return bwy.b((bxx) this.b.ef.a(), (bxg) this.b.dX.a(), (bxh) this.b.dY.a(), (hdy) this.b.dG.a(), (edg) this.b.dS.a(), (hnd) this.b.F.a(), (bzo) this.b.ew.a(), (efw) this.b.b.a(), (bov) this.b.dU.a(), (egr) this.b.o.a());
            case 461:
                return new bzo((hdy) this.b.dG.a(), (edg) this.b.ev.a(), (efw) this.b.b.a());
            case 462:
                return bwd.b((ecw) this.b.dK.a(), (abs) this.b.ea.a());
            case 463:
                hnd hndVar4 = (hnd) this.b.F.a();
                return new hbv(nec.b(this.b.eU), (hdy) this.b.eA.a(), dyh.b(), (hcc) this.b.eV.a());
            case 464:
                hcz hczVar = (hcz) this.b.ey.a();
                hcq hcqVar = (hcq) this.b.eR.a();
                hdd hddVar = (hdd) this.b.eS.a();
                return new hcx(hczVar, hcqVar, (ndp) this.b.cG.a(), (hdi) this.b.eT.a(), Optional.of((ehd) this.b.i.a()), (hdy) this.b.eA.a(), (fqf) this.b.aC.a());
            case 465:
                return new hcz();
            case 466:
                return new hcq((nzn) this.b.eQ.a());
            case 467:
                bkc bkcVar7 = this.b;
                return new nzn((hdy) this.b.eA.a(), bkcVar7.O(), bkcVar7.N());
            case 468:
                lph lphVar2 = edn.a;
                return dph.g((ekz) this.b.al.a(), doz.d((edh) this.b.s.a(), (jio) this.b.ez.a()), hbm.a);
            case 469:
                return new nfn((jin) this.b.s.a());
            case 470:
                gwm gwmVar = (gwm) this.b.eB.a();
                return gwj.b((ecw) this.b.eF.a(), (gwf) this.b.eG.a(), (bqt) this.b.dE.a());
            case 471:
                return new gwm((Context) this.b.a.a());
            case 472:
                return gwi.b((gwm) this.b.eB.a(), (ecy) this.b.eE.a());
            case 473:
                return gwq.b((iwp) this.b.aL.a(), (hdy) this.b.eD.a(), (bqt) this.b.dE.a());
            case 474:
                edh edhVar = (edh) this.b.s.a();
                jio jioVar = (jio) this.b.eC.a();
                ogo.e(edhVar, "configFlagReader");
                ogo.e(jioVar, "viewSemanticsFlagsBase");
                lph lphVar3 = edn.a;
                return doz.e(doz.d(edhVar, jioVar), new gwn());
            case 475:
                return new nfl((jin) this.b.s.a());
            case 476:
                return new gwf((hdy) this.b.eD.a(), (edc) this.b.dF.a());
            case 477:
                fwi fwiVar = (fwi) this.b.eL.a();
                ogo.e(fwiVar, "connector");
                ogl.V(fwiVar);
                return fwiVar;
            case 478:
                return fwl.b((iys) this.b.bC.a(), (fwr) this.b.eH.a(), (fwp) this.b.eI.a(), (fwq) this.b.eK.a(), (fvz) this.b.bJ.a(), (nzn) this.b.bN.a(), (lxu) this.b.c.a(), (jay) this.b.eJ.a(), (dqg) this.b.bF.a(), (Context) this.b.a.a());
            case 479:
                return fwk.b((Context) this.b.a.a());
            case 480:
                return fwj.b((fwr) this.b.eH.a());
            case 481:
                return fwm.b((iys) this.b.bC.a(), (jay) this.b.eJ.a());
            case 482:
                csx csxVar2 = (csx) this.b.bv.a();
                jgc jgcVar2 = jgl.a;
                ogo.e(csxVar2, "chronicleHost");
                return jgl.a.b(csxVar2);
            case 483:
                fwi fwiVar2 = (fwi) this.b.eL.a();
                doz.x(fwiVar2);
                ogl.V(fwiVar2);
                return fwiVar2;
            case 484:
                return new erb((eqw) this.b.eM.a());
            case 485:
                return new eqw();
            case 486:
                return new bue(nec.b(this.b.dg), (hnd) this.b.F.a(), (edg) this.b.dL.a());
            case 487:
                return bze.b((bzb) this.b.eO.a());
            case 488:
                return bzd.b((iys) this.b.bC.a(), (jay) this.b.eN.a(), (byy) this.b.bj.a(), (okh) this.b.ec.a(), (okh) this.b.dO.a(), dxf.b());
            case 489:
                csx csxVar3 = (csx) this.b.bv.a();
                jgc jgcVar3 = jgg.a;
                ogo.e(csxVar3, "chronicleHost");
                return jgg.a.b(csxVar3);
            case 490:
                return bus.b((bum) this.b.eP.a());
            case 491:
                return buu.b((iys) this.b.bC.a(), (jay) this.b.eN.a(), (bod) this.b.dM.a(), (okh) this.b.dO.a(), dxf.b());
            case 492:
                return but.b((bum) this.b.eP.a());
            case 493:
                return new hbc();
            case 494:
                return new hbd();
            case 495:
                return new hbe(Optional.empty());
            case 496:
                return new hbf();
            case 497:
                return new hbg();
            case 498:
                return new hbh();
            case 499:
                return new hbi();
            default:
                throw new AssertionError(i);
        }
    }

    /* JADX WARN: Type inference failed for: r13v4, types: [djv, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v18, types: [java.lang.Object, dkr] */
    private final Object g() {
        int i = this.a;
        switch (i) {
            case 500:
                return new hbj();
            case 501:
                return new hbk();
            case 502:
                return new hbl();
            case 503:
                return new hdd();
            case 504:
                return hdl.b(Optional.of((eda) this.b.dI.a()), (nzn) this.b.p.a(), (fqf) this.b.aC.a(), dyg.b());
            case 505:
                return new hcc();
            case 506:
                Set L = this.b.L();
                lph lphVar = dwy.a;
                return new hcj(dvm.a, L);
            case 507:
                return new hce();
            case 508:
                bkc bkcVar = this.b;
                return dqs.b(bkcVar.K(), (ftc) bkcVar.bB.a());
            case 509:
                fwi fwiVar = (fwi) this.b.eL.a();
                ogo.e(fwiVar, "connector");
                ogl.V(fwiVar);
                return fwiVar;
            case 510:
                return new bzt((bxx) this.b.ef.a(), dxg.b());
            case 511:
                return new dph();
            case 512:
                fqr fqrVar = (fqr) this.b.fb.a();
                fus fusVar = (fus) this.b.fc.a();
                dor dorVar = (dor) this.b.az.a();
                egv egvVar = (egv) this.b.cc.a();
                hnd hndVar = (hnd) this.b.F.a();
                egz egzVar = (egz) this.b.fd.a();
                fuk fukVar = (fuk) this.b.fs.a();
                ftn ftnVar = (ftn) this.b.fp.a();
                doz dozVar = (doz) this.b.ft.a();
                hdy hdyVar = (hdy) this.b.aw.a();
                nco b = nec.b(this.b.fw);
                doz dozVar2 = (doz) this.b.fx.a();
                return new gcp(fqrVar, fusVar, egvVar, hndVar, egzVar, fukVar, ftnVar, dya.b(), hdyVar, b, (gcr) this.b.bo.a());
            case 513:
                dor dorVar2 = (dor) this.b.az.a();
                return new fqy((ftc) this.b.fa.a(), (fqf) this.b.aC.a());
            case 514:
                return new ftc((nzn) this.b.dm.a());
            case 515:
                return new fuw((Context) this.b.a.a(), (bpq) this.b.dg.a());
            case 516:
                return eha.b((egr) this.b.o.a(), (egq) this.b.aD.a(), dxt.b());
            case 517:
                Context context = (Context) this.b.a.a();
                ftc ftcVar = (ftc) this.b.fn.a();
                fus fusVar2 = (fus) this.b.fc.a();
                fuj fujVar = (fuj) this.b.fr.a();
                dor dorVar3 = (dor) this.b.az.a();
                nzn nznVar = (nzn) this.b.dm.a();
                ftc ftcVar2 = (ftc) this.b.fa.a();
                dor dorVar4 = (dor) this.b.fq.a();
                return new fun(context, ftcVar, fusVar2, fujVar, nznVar, ftcVar2, lmi.a, (efw) this.b.b.a(), (hdy) this.b.aw.a(), (gcr) this.b.bo.a());
            case 518:
                return new ftc(nec.b(this.b.fm));
            case 519:
                return fui.b((Context) this.b.a.a(), (fuh) this.b.fi.a(), nec.b(this.b.cc), (ekz) this.b.ap.a(), (hdy) this.b.aw.a(), (fqf) this.b.fl.a());
            case 520:
                return new fuh((hap) this.b.ff.a(), (ekz) this.b.ap.a(), (hdy) this.b.aw.a(), (fra) this.b.fg.a(), (fhq) this.b.fh.a());
            case 521:
                return new haw(this.b.V(), dxz.b());
            case 522:
                return new hat((hmg) this.b.fe.a(), (efw) this.b.b.a(), (hdy) this.b.aw.a(), Optional.of("aiai_native"));
            case 523:
                return new hmg((Context) this.b.a.a());
            case 524:
                return new frb((egz) this.b.fd.a());
            case 525:
                return new fhq();
            case 526:
                lph lphVar2 = fqc.a;
                return new fqf(nec.b(this.b.fj), (fqo) this.b.fk.a());
            case 527:
                return fqd.b((Context) this.b.a.a());
            case 528:
                dor dorVar5 = (dor) this.b.az.a();
                return new fqq(dxs.b(), (egq) this.b.aD.a());
            case 529:
                doz dozVar3 = (doz) this.b.fo.a();
                ftn ftnVar2 = (ftn) this.b.fp.a();
                dor dorVar6 = (dor) this.b.fq.a();
                hdy hdyVar2 = (hdy) this.b.aw.a();
                return new fuo((Context) this.b.a.a());
            case 530:
                return new doz();
            case 531:
                return new ftt();
            case 532:
                return new dor();
            case 533:
                return new doz();
            case 534:
                bkc bkcVar2 = this.b;
                Set Q = bkcVar2.Q();
                doz dozVar4 = (doz) bkcVar2.ft.a();
                hnd hndVar2 = (hnd) this.b.F.a();
                bkc bkcVar3 = this.b;
                return gdu.b(Q, hndVar2, dxv.b(), (egv) bkcVar3.cc.a(), (nzn) this.b.fv.a(), (egz) this.b.fd.a(), Optional.empty(), (hdy) this.b.aw.a(), (bko) this.b.dp.a(), dya.b());
            case 535:
                return fhj.b((eyu) this.b.j.a(), (lxu) this.b.c.a());
            case 536:
                Context context2 = (Context) this.b.a.a();
                hdy hdyVar3 = (hdy) this.b.au.a();
                hnd hndVar3 = (hnd) this.b.F.a();
                return new get(context2, hdyVar3, (gdy) this.b.ax.a(), (ftc) this.b.fn.a(), (bpq) this.b.dg.a(), (nvp) this.b.bn.a(), (gep) this.b.fu.a(), (egz) this.b.fd.a(), (ehd) this.b.i.a(), (egr) this.b.o.a(), (fqf) this.b.aC.a(), new LensScreenProcessorNoOpImpl(), bkc.cm());
            case 537:
                return new gep((Context) this.b.a.a(), (hdy) this.b.au.a(), dxx.b());
            case 538:
                return new nzn((fhq) this.b.fh.a());
            case 539:
                return new doz();
            case 540:
                fqf fqfVar = (fqf) this.b.fA.a();
                exl.b(fqfVar);
                return fqfVar;
            case 541:
                return new fqf((eya) this.b.fz.a(), (okh) this.b.d.a());
            case 542:
                eya eyaVar = (eya) this.b.u.a();
                ogo.e(eyaVar, "appPredictionInputConnectorImpl");
                ogl.V(eyaVar);
                return eyaVar;
            case 543:
                jvv jvvVar = (jvv) this.b.fU.a();
                hdy hdyVar4 = (hdy) this.b.bl.a();
                hdy hdyVar5 = (hdy) this.b.E.a();
                bkc bkcVar4 = this.b;
                return new gir(jvvVar, hdyVar4, hdyVar5, Optional.empty(), bkcVar4.o(), bkcVar4.r(), Optional.of((jpp) bkcVar4.fV.a()), Optional.of((jrf) this.b.fW.a()), (jlp) this.b.eq.a());
            case 544:
                return new jvv((jvm) this.b.fT.a(), lmi.a);
            case 545:
                bkc bkcVar5 = this.b;
                return new jvm(bkcVar5.cx(), bkcVar5.r(), (juz) bkcVar5.fR.a(), new jro(), Optional.of((jtr) this.b.fS.a()), Optional.of((jts) this.b.fS.a()));
            case 546:
                return new icq((jsb) this.b.w());
            case 547:
                lph lphVar3 = dwy.a;
                mar marVar = dwo.b;
                ogl.V(marVar);
                return marVar;
            case 548:
                return new bdy(this.b.q(), (byte[]) null);
            case 549:
                return new ggp((hdy) this.b.bl.a(), (byte[]) null);
            case 550:
                jtf i2 = gkb.i(nec.b(this.b.bm), nec.b(this.b.fF), (hdy) this.b.E.a());
                ogl.V(i2);
                return i2;
            case 551:
                return new jng((jkz) this.b.cp.a(), (jlp) this.b.eq.a(), (maq) this.b.eo.a());
            case 552:
                return dyb.b();
            case 553:
                bkc bkcVar6 = this.b;
                return new hqe(neg.a, bkcVar6.fG, bkcVar6.fJ, bkcVar6.fL, bkcVar6.cm, bkcVar6.eo);
            case 554:
                return kzi.h((hqi) this.b.fI.a());
            case 555:
                return new Soda((Context) this.b.a.a(), (maq) this.b.cm.a(), (mar) this.b.eo.a(), kzi.h((hpq) this.b.fH.a()));
            case 556:
                return new gmj((egr) this.b.o.a(), dxv.b());
            case 557:
                return new hpp((Context) this.b.a.a(), (maq) this.b.cm.a(), (mar) this.b.eo.a(), Optional.of((ggp) this.b.fE.a()), Optional.of((hpq) this.b.fH.a()), Optional.empty(), Optional.of((gmy) this.b.fK.a()));
            case 558:
                return new gmy();
            case 559:
                Object a = this.b.fM.a();
                ned nedVar = nei.a;
                lmi lmiVar = lmi.a;
                ogl.V(kwz.REALTIME);
                kjt kjtVar = (kjt) a;
                return new par((obt) nedVar, (Set) lmiVar);
            case 560:
                return new kjt(kyi.a);
            case 561:
                return lgy.j("ANDROID_SPEECH_API", this.b.fN);
            case 562:
                return new gkb();
            case 563:
                bkc bkcVar7 = this.b;
                return new nzn((obt) bkcVar7.fQ, (obt) bkcVar7.fC, (obt) bkcVar7.I);
            case 564:
                bkc bkcVar8 = this.b;
                return new csx(bkcVar8.fO, bkcVar8.fP, (byte[]) null);
            case 565:
                return new eaw((Context) this.b.a.a(), dxd.b());
            case 566:
                hnd hndVar4 = (hnd) this.b.F.a();
                return new bdy((byte[]) null);
            case 567:
                hnd hndVar5 = (hnd) this.b.F.a();
                return new juz((mar) this.b.fD.a());
            case 568:
                egr egrVar = (egr) this.b.o.a();
                lxu lxuVar = (lxu) this.b.c.a();
                return new gmv(egrVar, (egq) this.b.aD.a(), (fqf) this.b.aC.a(), dyb.b(), (hdy) this.b.bl.a(), Optional.empty());
            case 569:
                lxu lxuVar2 = (lxu) this.b.c.a();
                return new gmh((egr) this.b.o.a(), (fqf) this.b.aC.a());
            case 570:
                lxu lxuVar3 = (lxu) this.b.c.a();
                return new gmx((egr) this.b.o.a(), (fqf) this.b.aC.a());
            case 571:
                return jrp.b((nfx) this.b.ej.a());
            case 572:
                return bsz.b((edh) this.b.s.a(), (jio) this.b.fY.a(), new bsy());
            case 573:
                return new nen((jin) this.b.s.a());
            case 574:
                lph lphVar4 = dwy.a;
                mar marVar2 = dwk.a;
                ogl.V(marVar2);
                htn d = gbs.d((Context) this.b.a.a(), marVar2, (hnd) this.b.F.a(), (hdy) this.b.gb.a(), (htn) this.b.gc.a());
                ogl.V(d);
                return d;
            case 575:
                return fkv.b((edh) this.b.s.a(), (jio) this.b.ga.a());
            case 576:
                return new net((jin) this.b.s.a());
            case 577:
                Context context3 = (Context) this.b.a.a();
                bkc bkcVar9 = this.b;
                mar b2 = dxc.b();
                ogo.e(context3, "context");
                ogo.e((hnd) bkcVar9.F.a(), "clock");
                return hts.c(context3, b2);
            case 578:
                return efe.b((Context) this.b.a.a());
            case 579:
                return new btd((Context) this.b.a.a(), (hdy) this.b.fZ.a());
            case 580:
                return new hgz();
            case 581:
                dle dleVar = (dle) this.b.cz.a();
                ndp ndpVar = new ndp();
                bkc bkcVar10 = this.b;
                mar b3 = dxq.b();
                dkd d2 = bkcVar10.d();
                ?? y = bkcVar10.y();
                dhx dhxVar = (dhx) bkcVar10.gh.a();
                cji cjiVar = (cji) this.b.ay.a();
                dca dcaVar = (dca) this.b.gi.a();
                cpc cpcVar = (cpc) this.b.aA.a();
                bkc bkcVar11 = this.b;
                return new dlo(dleVar, ndpVar, b3, d2, y, dhxVar, cjiVar, dcaVar, cpcVar, bkcVar11.cv(), bkcVar11.x(), (cnt) bkcVar11.aE.a(), Optional.of((clx) this.b.aG.a()), Optional.of(new dor()));
            case 582:
                return dia.b((Context) this.b.a.a());
            case 583:
                return dcf.b((Context) this.b.a.a(), (cji) this.b.ay.a());
            case 584:
                return new nzn((Context) this.b.a.a(), dxj.b(), (crk) this.b.aI.a());
            case 585:
                return new ndp((byte[]) null, (char[]) null);
            case 586:
                return new cha(dxk.b());
            case 587:
                return cpu.b((Context) this.b.a.a());
            case 588:
                bkc bkcVar12 = this.b;
                return new icw(bkcVar12.gk, bkcVar12.ay, bkcVar12.gF, bkcVar12.gI, bkcVar12.aI, bkcVar12.gl, bkcVar12.aE, nei.a, bkcVar12.c, bkcVar12.gJ, bkcVar12.aA);
            case 589:
                cji cjiVar2 = (cji) this.b.ay.a();
                lxu lxuVar4 = (lxu) this.b.c.a();
                cpc cpcVar2 = (cpc) this.b.aA.a();
                dci dciVar = (dci) this.b.gu.a();
                dzd dzdVar = (dzd) this.b.gv.a();
                bkc bkcVar13 = this.b;
                Optional empty = Optional.empty();
                ceg cegVar = (ceg) bkcVar13.gx.a();
                cnt cntVar = (cnt) this.b.aE.a();
                cqm cqmVar = (cqm) this.b.gy.a();
                bkc bkcVar14 = this.b;
                Optional empty2 = Optional.empty();
                Optional of = Optional.of((cuc) bkcVar14.gE.a());
                Optional of2 = Optional.of(new dor());
                Optional of3 = Optional.of((clx) this.b.aG.a());
                bkc bkcVar15 = this.b;
                maq b4 = dxj.b();
                dxp.b();
                return cwn.b(cjiVar2, lxuVar4, cpcVar2, dciVar, dzdVar, empty, cegVar, cntVar, cqmVar, empty2, of, of2, of3, Optional.empty(), Optional.empty(), (Context) bkcVar15.a.a(), b4, dxs.b(), dxi.b());
            case 590:
                return new dck((dch) this.b.gn.a(), Optional.of((dch) this.b.go.a()), Optional.of((dch) this.b.gt.a()), (cji) this.b.ay.a());
            case 591:
                return dcl.b((Context) this.b.a.a());
            case 592:
                return dfx.b((Context) this.b.a.a());
            case 593:
                return dgc.b((maq) this.b.gp.a(), this.b.gs.a());
            case 594:
                return dfw.b();
            case 595:
                bkc bkcVar16 = this.b;
                return new csx((obt) bkcVar16.gq, (obt) bkcVar16.gr);
            case 596:
                return new dor();
            case 597:
                return 3;
            case 598:
                bkc bkcVar17 = this.b;
                bdy cz = bkc.cz();
                Optional empty3 = Optional.empty();
                Optional.empty();
                return new dzx(cz, empty3, Optional.empty(), Optional.empty(), dxb.b(), (Context) bkcVar17.a.a());
            case 599:
                return ceq.b((cji) this.b.ay.a(), Optional.empty(), Optional.of((cej) this.b.gw.a()), dxo.b());
            default:
                throw new AssertionError(i);
        }
    }

    @Override // defpackage.obt, defpackage.obs
    public final Object a() {
        Object cekVar;
        Object dfiVar;
        Object nznVar;
        int i = this.a;
        int i2 = i / 100;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                switch (i) {
                                    case 600:
                                        cekVar = new cek(((cji) this.b.ay.a()).n());
                                        return cekVar;
                                    case 601:
                                        cekVar = new cqq((crk) this.b.aI.a());
                                        return cekVar;
                                    case 602:
                                        dfiVar = new dfi((ddx) this.b.gD.a(), (cji) this.b.ay.a(), (ndp) this.b.gj.a(), Optional.of((clx) this.b.aG.a()));
                                        return dfiVar;
                                    case 603:
                                        return new ded((bdy) this.b.gA.a(), (nzn) this.b.gz.a(), (dhk) this.b.gB.a(), Optional.of(this.b.c()), Optional.of((dfu) this.b.gC.a()), Optional.of((bdy) this.b.cC.a()), (Context) this.b.a.a(), dxj.b());
                                    case 604:
                                        cekVar = new bdy((nzn) this.b.gz.a(), (byte[]) null);
                                        return cekVar;
                                    case 605:
                                        lph lphVar = dwy.a;
                                        mar marVar = dww.a;
                                        ogl.V(marVar);
                                        nznVar = new nzn((Context) this.b.a.a(), marVar);
                                        return nznVar;
                                    case 606:
                                        nznVar = new dhk((Context) this.b.a.a(), (cji) this.b.ay.a());
                                        return nznVar;
                                    case 607:
                                        cekVar = new dfv((Context) this.b.a.a());
                                        return cekVar;
                                    case 608:
                                        return Optional.of((cuj) this.b.gH.a());
                                    case 609:
                                        cji cjiVar = (cji) this.b.ay.a();
                                        lxu lxuVar = (lxu) this.b.c.a();
                                        cpc cpcVar = (cpc) this.b.aA.a();
                                        dci dciVar = (dci) this.b.gu.a();
                                        dzd dzdVar = (dzd) this.b.gv.a();
                                        bkc bkcVar = this.b;
                                        Optional empty = Optional.empty();
                                        ceg cegVar = (ceg) bkcVar.gx.a();
                                        Optional of = Optional.of((cdq) this.b.gG.a());
                                        cnt cntVar = (cnt) this.b.aE.a();
                                        cqm cqmVar = (cqm) this.b.gy.a();
                                        bkc bkcVar2 = this.b;
                                        Optional empty2 = Optional.empty();
                                        Optional of2 = Optional.of((cuc) bkcVar2.gE.a());
                                        Optional of3 = Optional.of(new dor());
                                        Optional of4 = Optional.of((clx) this.b.aG.a());
                                        bkc bkcVar3 = this.b;
                                        Optional empty3 = Optional.empty();
                                        Optional empty4 = Optional.empty();
                                        Context context = (Context) bkcVar3.a.a();
                                        maq b = dxj.b();
                                        dxp.b();
                                        Executor b2 = dxs.b();
                                        mar b3 = dxi.b();
                                        int i3 = cve.r;
                                        Optional.empty();
                                        Optional.empty();
                                        Optional.empty();
                                        Optional.empty();
                                        Optional.empty();
                                        Optional.empty();
                                        Optional.empty();
                                        Optional.empty();
                                        if (cjiVar != null) {
                                            if (lxuVar != null) {
                                                if (cpcVar != null) {
                                                    if (dciVar != null) {
                                                        if (dzdVar != null) {
                                                            if (empty != null) {
                                                                if (cegVar != null) {
                                                                    if (of != null) {
                                                                        if (cntVar != null) {
                                                                            if (cqmVar != null) {
                                                                                if (empty2 != null) {
                                                                                    if (of2 != null) {
                                                                                        if (of3 != null) {
                                                                                            if (of4 != null) {
                                                                                                if (empty3 != null) {
                                                                                                    if (empty4 != null) {
                                                                                                        if (context != null) {
                                                                                                            return new cve(cjiVar, lxuVar, cpcVar, dciVar, dzdVar, empty, cegVar, of, cntVar, cqmVar, empty2, of2, of3, of4, empty3, context, b, b2, b3);
                                                                                                        }
                                                                                                        throw new NullPointerException("Null context");
                                                                                                    }
                                                                                                    throw new NullPointerException("Null interestsModelAsrBiasingClient");
                                                                                                }
                                                                                                throw new NullPointerException("Null optionalSpeechProcessingDebug");
                                                                                            }
                                                                                            throw new NullPointerException("Null languageManager");
                                                                                        }
                                                                                        throw new NullPointerException("Null callAnswerDetectorFactory");
                                                                                    }
                                                                                    throw new NullPointerException("Null callSessionFactory");
                                                                                }
                                                                                throw new NullPointerException("Null textTranslationRunnerBridgingFactory");
                                                                            }
                                                                            throw new NullPointerException("Null textPunctuationRunner");
                                                                        }
                                                                        throw new NullPointerException("Null captionsEventLogger");
                                                                    }
                                                                    throw new NullPointerException("Null optionalEmotionRecognitionRunner");
                                                                }
                                                                throw new NullPointerException("Null soundRecognitionRunner");
                                                            }
                                                            throw new NullPointerException("Null optionalSpeechRecognitionRunner");
                                                        }
                                                        throw new NullPointerException("Null asrRunner");
                                                    }
                                                    throw new NullPointerException("Null audioTeeFactory");
                                                }
                                                throw new NullPointerException("Null captionsPrefs");
                                            }
                                            throw new NullPointerException("Null timeSource");
                                        }
                                        throw new NullPointerException("Null captionsConfig");
                                    case 610:
                                        lph lphVar2 = dwy.a;
                                        mar marVar2 = dvr.a;
                                        ogl.V(marVar2);
                                        nznVar = new cdu((Context) this.b.a.a(), marVar2);
                                        return nznVar;
                                    case 611:
                                        bkc bkcVar4 = this.b;
                                        dfiVar = new fhq(bkcVar4.gi, bkcVar4.gk, bkcVar4.a, bkcVar4.aA);
                                        return dfiVar;
                                    case 612:
                                        return new epa();
                                    case 613:
                                        cfc cfcVar = (cfc) this.b.aT.a();
                                        hgz.ab(cfcVar instanceof ddt, "Wrong observer implementation was bound to InCallServiceListener");
                                        ddt ddtVar = (ddt) cfcVar;
                                        ogl.V(ddtVar);
                                        return ddtVar;
                                    case 614:
                                        eit eitVar = new eit(lmi.a, (bpq) this.b.dg.a());
                                        ((doz) this.b.gO.a()).q();
                                        return eitVar;
                                    case 615:
                                        return new doz();
                                    case 616:
                                        lxu lxuVar2 = (lxu) this.b.c.a();
                                        bkc bkcVar5 = this.b;
                                        Optional empty5 = Optional.empty();
                                        Optional empty6 = Optional.empty();
                                        fjv fjvVar = (fjv) bkcVar5.w.a();
                                        hdy hdyVar = (hdy) this.b.l.a();
                                        Optional of5 = Optional.of(true);
                                        fjp fjpVar = (fjp) this.b.f.a();
                                        bkc bkcVar6 = this.b;
                                        lmi lmiVar = lmi.a;
                                        okh okhVar = (okh) bkcVar6.d.a();
                                        lgy.j(ewr.a, (Predicate) this.b.gQ.a());
                                        nznVar = new fbc(lxuVar2, empty5, empty6, fjvVar, hdyVar, of5, fjpVar, lmiVar, okhVar, (fau) this.b.y.a(), Optional.of((hdy) this.b.t.a()), (erq) this.b.dB.a());
                                        return nznVar;
                                    case 617:
                                        return new Predicate() { // from class: evy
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
                                            public final boolean test(Object obj) {
                                                ewl ewlVar = (ewl) obj;
                                                ogo.e(ewlVar, "it");
                                                if ((ewlVar instanceof ewo) && ((ewo) ewlVar).f != null) {
                                                    return true;
                                                }
                                                return false;
                                            }
                                        };
                                    case 618:
                                        bkc bkcVar7 = this.b;
                                        ActivityManager a = bkcVar7.a();
                                        lhz<ekd> N = lhz.N((ekd) bkcVar7.cD.a(), (ekd) bkcVar7.cE.a(), (ekd) bkcVar7.cF.a(), (ekd) bkcVar7.cH.a(), (ekd) bkcVar7.cM.a(), bkcVar7.f(), (ekd) bkcVar7.cN.a(), (ekd) bkcVar7.cO.a(), (ekd) bkcVar7.cQ.a(), (ekd) bkcVar7.cS.a(), (ekd) bkcVar7.cT.a(), (ekd) bkcVar7.dt.a(), (ekd) bkcVar7.dD.a(), (ekd) bkcVar7.eg.a());
                                        mar b4 = dxv.b();
                                        lph lphVar3 = ekt.a;
                                        ekm ekmVar = null;
                                        for (ekd ekdVar : N) {
                                            if (ekdVar instanceof ekm) {
                                                ekmVar = (ekm) ekdVar;
                                            }
                                        }
                                        HashSet hashSet = new HashSet(N);
                                        if (ekmVar != null) {
                                            hashSet.remove(ekmVar);
                                        }
                                        return new ekt(a, hashSet, ekmVar, b4, b4);
                                    case 619:
                                        ftc ftcVar = (ftc) this.b.cJ.a();
                                        Executor executor = (Executor) this.b.gT.a();
                                        ogo.e(ftcVar, "manager");
                                        ogo.e(executor, "executor");
                                        ogo.e(ftcVar, "manager");
                                        ogo.e(executor, "executor");
                                        nznVar = new elp(ftcVar, executor);
                                        return nznVar;
                                    case 620:
                                        return dxx.b();
                                    case 621:
                                        dfiVar = new ejc((hdy) this.b.cV.a(), (ejd) this.b.gV.a(), (mep) this.b.gX.a(), (egr) this.b.o.a());
                                        return dfiVar;
                                    case 622:
                                        hdy hdyVar2 = (hdy) this.b.cV.a();
                                        nco b5 = nec.b(this.b.az);
                                        nco b6 = nec.b(this.b.o);
                                        int i4 = lgq.d;
                                        lgl lglVar = new lgl();
                                        lglVar.h(new ejt(hdyVar2, b5));
                                        lglVar.h(new ejv(hdyVar2, b6));
                                        return new eju(lglVar.f());
                                    case 623:
                                        bkc bkcVar8 = this.b;
                                        nznVar = new eiz(new hhj(new hhe((nfx) bkcVar8.Y.a()), (hfu) bkcVar8.Z.a()), (mdg) this.b.gW.a(), (hdy) this.b.A.a());
                                        return nznVar;
                                    case 624:
                                        return new mdg(kxr.a, new mgb());
                                    case 625:
                                        ggp ggpVar = (ggp) this.b.e.a();
                                        ogo.e(ggpVar, "flagManagerFactory");
                                        hej hejVar = hej.DEVICE_PERSONALIZATION_SERVICES;
                                        lph lphVar4 = dwy.a;
                                        cekVar = new fkg(ggpVar.e(hejVar, dvq.a));
                                        return cekVar;
                                    case 626:
                                        Context context2 = (Context) this.b.a.a();
                                        ogo.e(context2, "context");
                                        Object systemService = context2.getSystemService("usagestats");
                                        ogo.c(systemService, "null cannot be cast to non-null type android.app.usage.UsageStatsManager");
                                        UsageStatsManager usageStatsManager = (UsageStatsManager) systemService;
                                        ogl.V(usageStatsManager);
                                        nznVar = new fhq(usageStatsManager, (PixelSearchDatabase) this.b.ha.a(), (hdy) this.b.l.a());
                                        return nznVar;
                                    case 627:
                                        lph lphVar5 = ghn.a;
                                        ghf ghfVar = new ghf();
                                        ghg ghgVar = new ghg();
                                        ghh ghhVar = new ghh();
                                        ghi ghiVar = new ghi();
                                        ghj ghjVar = new ghj();
                                        ghk ghkVar = new ghk();
                                        ghl ghlVar = new ghl();
                                        ghm ghmVar = new ghm();
                                        agm f = xf.f((Context) this.b.a.a(), PixelSearchDatabase.class, "nasa_ps_db");
                                        f.b(ghfVar, ghgVar, ghhVar, ghiVar, ghjVar, ghkVar, ghmVar, ghlVar);
                                        f.c();
                                        PixelSearchDatabase pixelSearchDatabase = (PixelSearchDatabase) f.a();
                                        ogl.V(pixelSearchDatabase);
                                        return pixelSearchDatabase;
                                    default:
                                        throw new AssertionError(i);
                                }
                            }
                            return g();
                        }
                        return f();
                    }
                    return e();
                }
                return d();
            }
            return c();
        }
        return b();
    }
}
