package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
/* compiled from: PG */
/* renamed from: eqc  reason: default package */
/* loaded from: classes.dex */
public final class eqc {
    final /* synthetic */ eps a;
    final /* synthetic */ eqe b;

    public eqc(eqe eqeVar, eps epsVar) {
        this.a = epsVar;
        this.b = eqeVar;
    }

    public final void a(String str, kbg kbgVar) {
        ((lpe) ((lpe) eqe.a.e()).j("com/google/android/apps/miphone/aiai/common/survey/impl/SurveyManagerImpl$1", "onRequestFailed", 67, "SurveyManagerImpl.java")).G("onRequestFailed triggerId = %s, errorType = %s", str, kbgVar);
        eqe.a(this.a.b, 4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:182:0x0424, code lost:
        if (r5 != 3) goto L174;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0225, code lost:
        if (r0 != false) goto L97;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(kbs kbsVar) {
        lgq lgqVar;
        kbe kbeVar;
        kbd kbdVar;
        int i;
        long j;
        mwv mwvVar;
        mwv mwvVar2;
        String str;
        String str2;
        boolean contains;
        boolean contains2;
        int i2;
        int i3;
        eps epsVar = this.a;
        Activity activity = epsVar.b;
        if (activity != null) {
            kbe kbeVar2 = kbe.FIRST_CARD_NON_MODAL;
            kbd kbdVar2 = kbd.CARD;
            Integer num = 340;
            num.getClass();
            int i4 = epsVar.f;
            kbd kbdVar3 = kbd.SILENT;
            if (kbdVar3 != null) {
                kbdVar2 = kbdVar3;
            }
            pac pacVar = new pac(epsVar, null);
            kbk kbkVar = kbk.a;
            kcs kcsVar = new kcs();
            synchronized (kbk.b) {
                mns createBuilder = mtw.a.createBuilder();
                num.getClass();
                if (!createBuilder.b.isMutable()) {
                    createBuilder.o();
                }
                mtw mtwVar = (mtw) createBuilder.b;
                mtwVar.b |= 1;
                mtwVar.c = 340;
                kgj kgjVar = kcr.c;
                Context context = kcr.b;
                kcr.d();
                if (kbdVar2 != null) {
                    int ordinal = kbdVar2.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 2) {
                                i3 = 0;
                            } else {
                                i3 = 2;
                            }
                        } else {
                            i3 = 4;
                        }
                    } else {
                        i3 = 3;
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mtw mtwVar2 = (mtw) createBuilder.b;
                    mtwVar2.e = a.I(i3);
                    mtwVar2.b |= 2;
                }
                if (kbeVar2 != null) {
                    int ordinal2 = kbeVar2.ordinal();
                    if (ordinal2 != 0) {
                        if (ordinal2 != 1) {
                            i2 = 0;
                        } else {
                            i2 = 3;
                        }
                    } else {
                        i2 = 4;
                    }
                    if (!createBuilder.b.isMutable()) {
                        createBuilder.o();
                    }
                    mtw mtwVar3 = (mtw) createBuilder.b;
                    mtwVar3.f = a.I(i2);
                    mtwVar3.b |= 4;
                }
                if (kbk.b.get()) {
                    long j2 = kcu.a;
                    kbkVar.d(kbc.SURVEY_ALREADY_RUNNING, kbsVar);
                    createBuilder.ad(8);
                    kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                    return;
                }
                kbkVar.d = kbsVar;
                kbt kbtVar = kbt.POPUP;
                kbl kblVar = kbkVar.c;
                if (kbsVar.a() == null) {
                    long j3 = kcu.a;
                } else {
                    kblVar.d.put(kbsVar.a(), kbsVar);
                    kblVar.e.put(kbsVar.a(), kbtVar);
                }
                kbkVar.c.f.put(kbsVar.a(), pacVar);
                kbkVar.l = pacVar;
                hnd hndVar = kbkVar.k;
                long j4 = kbsVar.e;
                long j5 = kcu.a;
                if (hnd.K().toEpochMilli() - j4 > kcu.a) {
                    Log.w("SurveyController", "Cancelling show request since SurveyData was expired.");
                    kbkVar.d(kbc.SURVEY_EXPIRED, kbsVar);
                    createBuilder.ad(9);
                    kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                    return;
                }
                activity.getPackageName();
                if (kbkVar.i <= kbsVar.e) {
                    if (activity.isFinishing()) {
                        Log.w("SurveyController", "Cancelling show request since activity was finishing.");
                        kbkVar.d(kbc.CLIENT_ACTIVITY_WAS_FINISHING, kbsVar);
                        createBuilder.ad(4);
                        kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                        return;
                    } else if (activity.isDestroyed()) {
                        Log.w("SurveyController", "Cancelling show request since activity was destroyed.");
                        kbkVar.d(kbc.CLIENT_ACTIVITY_WAS_DESTROYED, kbsVar);
                        createBuilder.ad(3);
                        kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                        return;
                    } else {
                        mwn mwnVar = kbsVar.b;
                        if (mwnVar == null) {
                            Log.w("SurveyController", "Survey payload was null.");
                        } else if (mwnVar.g.size() == 0) {
                            Log.w("SurveyController", "Survey contains no questions. Survey trigger id: ".concat(String.valueOf(kbsVar.a)));
                            if (!TextUtils.isEmpty(kbsVar.d)) {
                                Log.w("SurveyController", "No survey available reason: ".concat(String.valueOf(kbsVar.d)));
                            }
                            lgq lgqVar2 = kbsVar.f;
                            if (lgqVar2 != null && !lgqVar2.isEmpty()) {
                                Log.w("SurveyController", "Backend errors are: ".concat(String.valueOf(String.valueOf(kbsVar.f))));
                            }
                        } else {
                            kgj kgjVar2 = kcr.c;
                            Context context2 = kcr.b;
                            kcr.d();
                            if (!kcu.m(activity)) {
                                mvt mvtVar = kbsVar.b.d;
                                if (mvtVar == null) {
                                    mvtVar = mvt.b;
                                }
                                moh mohVar = new moh(mvtVar.f, mvt.a);
                                if (kbdVar2 != null) {
                                    int ordinal3 = kbdVar2.ordinal();
                                    if (ordinal3 != 0) {
                                        if (ordinal3 != 1) {
                                            if (ordinal3 != 2) {
                                            }
                                            mvx mvxVar = kbsVar.b.e;
                                            if (mvxVar == null) {
                                                mvxVar = mvx.b;
                                            }
                                            moh mohVar2 = new moh(mvxVar.f, mvx.a);
                                            if (kbeVar2 != null) {
                                                int ordinal4 = kbeVar2.ordinal();
                                                if (ordinal4 != 0) {
                                                    if (ordinal4 == 1) {
                                                        contains2 = mohVar2.contains(mvw.PROMPT_STYLE_FIRST_CARD_NON_MODAL);
                                                    }
                                                } else {
                                                    contains2 = mohVar2.contains(mvw.PROMPT_STYLE_FIRST_CARD_MODAL);
                                                }
                                                if (contains2) {
                                                }
                                            }
                                            kbkVar.d(kbc.INVALID_PROMPT_STYLE, kbsVar);
                                            createBuilder.ad(11);
                                            kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                                            return;
                                        }
                                        contains = mohVar.contains(mvs.COMPLETION_STYLE_TOAST);
                                    } else {
                                        contains = mohVar.contains(mvs.COMPLETION_STYLE_CARD);
                                    }
                                }
                                kbkVar.d(kbc.INVALID_COMPLETION_STYLE, kbsVar);
                                createBuilder.ad(10);
                                kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                                return;
                            }
                            kbkVar.e = "";
                            int i5 = lgq.d;
                            kbkVar.f = lmc.a;
                            kbkVar.c.b.put(kbsVar.a(), kbkVar.f);
                            mwn mwnVar2 = kbsVar.b;
                            String str3 = kbsVar.a;
                            String a = kbsVar.a();
                            kbo kboVar = new kbo();
                            kboVar.b = kbkVar.e;
                            if (kcr.a()) {
                                lgqVar = (lgq) kbkVar.c.b.get(a);
                            } else {
                                lgqVar = kbkVar.f;
                            }
                            if (lgqVar != null && !lgqVar.isEmpty()) {
                                mns createBuilder2 = mwq.a.createBuilder();
                                int size = lgqVar.size();
                                int i6 = 0;
                                while (i6 < size) {
                                    lgq lgqVar3 = lgqVar;
                                    vq vqVar = (vq) lgqVar.get(i6);
                                    int i7 = size;
                                    mns createBuilder3 = mwp.a.createBuilder();
                                    int i8 = i4;
                                    String str4 = (String) vqVar.a;
                                    kbe kbeVar3 = kbeVar2;
                                    if (!createBuilder3.b.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    mnz mnzVar = createBuilder3.b;
                                    kbd kbdVar4 = kbdVar2;
                                    str4.getClass();
                                    ((mwp) mnzVar).b = str4;
                                    String str5 = (String) vqVar.b;
                                    if (!mnzVar.isMutable()) {
                                        createBuilder3.o();
                                    }
                                    str5.getClass();
                                    ((mwp) createBuilder3.b).c = str5;
                                    mwp mwpVar = (mwp) createBuilder3.m();
                                    if (!createBuilder2.b.isMutable()) {
                                        createBuilder2.o();
                                    }
                                    mwq mwqVar = (mwq) createBuilder2.b;
                                    mwpVar.getClass();
                                    moo mooVar = mwqVar.b;
                                    if (!mooVar.c()) {
                                        mwqVar.b = mnz.mutableCopy(mooVar);
                                    }
                                    mwqVar.b.add(mwpVar);
                                    i6++;
                                    i4 = i8;
                                    lgqVar = lgqVar3;
                                    size = i7;
                                    kbeVar2 = kbeVar3;
                                    kbdVar2 = kbdVar4;
                                }
                                kbeVar = kbeVar2;
                                kbdVar = kbdVar2;
                                i = i4;
                                PackageManager packageManager = activity.getPackageManager();
                                String str6 = "Unknown";
                                if (packageManager != null) {
                                    try {
                                        PackageInfo packageInfo = packageManager.getPackageInfo(activity.getPackageName(), 0);
                                        if (packageInfo != null) {
                                            if (!TextUtils.isEmpty(packageInfo.versionName)) {
                                                str6 = packageInfo.versionName;
                                            } else {
                                                str6 = Integer.toString(packageInfo.versionCode);
                                            }
                                        }
                                    } catch (PackageManager.NameNotFoundException e) {
                                        Log.e("SurveyUtils", "Exception while retrieving application information.", e);
                                    }
                                }
                                mns createBuilder4 = mwr.a.createBuilder();
                                mwq mwqVar2 = (mwq) createBuilder2.m();
                                if (!createBuilder4.b.isMutable()) {
                                    createBuilder4.o();
                                }
                                mnz mnzVar2 = createBuilder4.b;
                                mwr mwrVar = (mwr) mnzVar2;
                                mwqVar2.getClass();
                                mwrVar.c = mwqVar2;
                                mwrVar.b |= 1;
                                if (!mnzVar2.isMutable()) {
                                    createBuilder4.o();
                                }
                                str6.getClass();
                                ((mwr) createBuilder4.b).d = str6;
                                kboVar.c = (mwr) createBuilder4.m();
                            } else {
                                kbeVar = kbeVar2;
                                kbdVar = kbdVar2;
                                i = i4;
                            }
                            if (kcr.a()) {
                                Long l = (Long) kbkVar.c.c.get(str3);
                                if (l == null) {
                                    j = 0;
                                } else {
                                    j = l.longValue();
                                }
                            } else {
                                j = kbkVar.g;
                            }
                            kboVar.d = j;
                            kboVar.f = kbkVar.h;
                            if (kcu.m(activity)) {
                                mwj mwjVar = mwnVar2.c;
                                if (mwjVar == null) {
                                    mwjVar = mwj.a;
                                }
                                if (mwjVar.b) {
                                    Log.e("WearPayloadValidator", "Invitation card is not supported for wear surveys.");
                                } else {
                                    for (mwt mwtVar : mwnVar2.g) {
                                        int i9 = mwtVar.i;
                                        int J = mic.J(i9);
                                        if (J != 0) {
                                        }
                                        int J2 = mic.J(i9);
                                        if (J2 != 0 && J2 == 5) {
                                            int J3 = mic.J(i9);
                                            if (J3 != 0 && J3 == 5) {
                                                if (mwtVar.c == 6) {
                                                    mwvVar = (mwv) mwtVar.d;
                                                } else {
                                                    mwvVar = mwv.a;
                                                }
                                                int J4 = mic.J(mwvVar.b);
                                                if (J4 != 0 && J4 == 6) {
                                                }
                                                if (mwtVar.c == 6) {
                                                    mwvVar2 = (mwv) mwtVar.d;
                                                } else {
                                                    mwvVar2 = mwv.a;
                                                }
                                                int J5 = mic.J(mwvVar2.b);
                                                if (J5 != 0) {
                                                    if (J5 != 2) {
                                                        if (J5 != 3) {
                                                            if (J5 != 4) {
                                                                if (J5 != 5) {
                                                                    if (J5 == 6) {
                                                                        str = "RATING_TYPE_THUMBS_UP_THUMBS_DOWN";
                                                                    }
                                                                } else {
                                                                    str = "RATING_TYPE_NUMBERS";
                                                                }
                                                            } else {
                                                                str = "RATING_TYPE_STARS";
                                                            }
                                                        } else {
                                                            str = "RATING_TYPE_SMILEYS";
                                                        }
                                                    } else {
                                                        str = "RATING_TYPE_UNKNOWN";
                                                    }
                                                    Log.e("WearPayloadValidator", String.format("Rating type %s is not supported for wear surveys.", str));
                                                }
                                                str = "UNRECOGNIZED";
                                                Log.e("WearPayloadValidator", String.format("Rating type %s is not supported for wear surveys.", str));
                                            }
                                        }
                                        int J6 = mic.J(i9);
                                        if (J6 != 0) {
                                            if (J6 != 2) {
                                                if (J6 != 3) {
                                                    if (J6 != 4) {
                                                        if (J6 != 5) {
                                                            if (J6 == 6) {
                                                                str2 = "QUESTION_TYPE_OPEN_TEXT";
                                                            }
                                                        } else {
                                                            str2 = "QUESTION_TYPE_RATING";
                                                        }
                                                    } else {
                                                        str2 = "QUESTION_TYPE_MULTI_SELECT";
                                                    }
                                                } else {
                                                    str2 = "QUESTION_TYPE_SINGLE_SELECT";
                                                }
                                            } else {
                                                str2 = "QUESTION_TYPE_UNKNOWN";
                                            }
                                            Log.e("WearPayloadValidator", String.format("Question type %s is not supported for wear surveys.", str2));
                                        }
                                        str2 = "UNRECOGNIZED";
                                        Log.e("WearPayloadValidator", String.format("Question type %s is not supported for wear surveys.", str2));
                                    }
                                    kbk.b();
                                    String str7 = kbsVar.a;
                                    mxc mxcVar = kbsVar.c;
                                    Intent intent = new Intent();
                                    intent.setClassName(activity, "com.google.android.libraries.surveys.internal.wear.view.SurveyWearActivity");
                                    intent.putExtra("TriggerId", str7);
                                    intent.putExtra("SurveyPayload", mwnVar2.toByteArray());
                                    intent.putExtra("SurveySession", mxcVar.toByteArray());
                                    intent.putExtra("Answer", kboVar);
                                    activity.startActivity(intent);
                                    kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                                    return;
                                }
                                createBuilder.ad(7);
                                kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                                return;
                            }
                            kbk.b();
                            String str8 = kbkVar.j;
                            bd bj = ((ah) activity).bj();
                            if (bj.e("com.google.android.libraries.surveys.internal.PromptDialogFragment") == null) {
                                String str9 = kbsVar.a;
                                mxc mxcVar2 = kbsVar.c;
                                Bundle bundle = new Bundle();
                                bundle.putString("TriggerId", str9);
                                bundle.putByteArray("SurveyPayload", mwnVar2.toByteArray());
                                bundle.putByteArray("SurveySession", mxcVar2.toByteArray());
                                bundle.putParcelable("Answer", kboVar);
                                bundle.putInt("LogoResId", 0);
                                bundle.putSerializable("SurveyCompletionCode", kbdVar);
                                bundle.putSerializable("SurveyPromptCode", kbeVar);
                                bundle.putString("SurveyActivityClassName", str8);
                                bundle.putBoolean("keepNextButtonForLastQuestion", true);
                                bundle.putBoolean("isCarDisplayFullyReachable", true);
                                bundle.putBoolean("isCarDisplayRightOfUser", true);
                                ac B = ac.B(activity, "com.google.android.libraries.surveys.internal.view.PromptDialogFragment", bundle);
                                d dVar = new d(bj);
                                dVar.s(i, B, "com.google.android.libraries.surveys.internal.PromptDialogFragment");
                                dVar.j();
                            } else {
                                Log.w("SurveyNavigator", "PromptDialog was already open, bailing out.");
                            }
                            kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                            return;
                        }
                        kbkVar.d(kbc.INVALID_SURVEY_PAYLOAD, kbsVar);
                        createBuilder.ad(7);
                        kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                        return;
                    }
                }
                kgj kgjVar3 = kcr.c;
                Context context3 = kcr.b;
                kcr.d();
                Log.w("SurveyController", "Cancelling show request since SurveyData was older than oldest valid trigger request.");
                kbkVar.d(kbc.SURVEY_EXPIRED, kbsVar);
                createBuilder.ad(9);
                kbkVar.c((mtw) createBuilder.m(), kcsVar, activity);
                return;
            }
        }
        throw new IllegalArgumentException("Client activity is not set.");
    }
}
