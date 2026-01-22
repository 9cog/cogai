package com.google.knowledge.cerebra.sense.textclassifier.tclib;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.textclassifier.TextClassificationContext;
import androidx.core.app.RemoteActionCompat;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.ActionsSuggestionsModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.AnnotatorModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.DocumentsAnnotatorModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.GuardedNativeModels;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.LangIdModel;
import com.google.knowledge.cerebra.sense.textclassifier.lib3.RemoteActionTemplate;
import com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLibImpl;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
/* compiled from: PG */
/* loaded from: classes.dex */
public final class TextClassifierLibImpl extends TextClassifierLib {
    private Date B;
    private mko C;
    private boolean D;
    private final nzl E;
    public final man d;
    public final mjp e;
    public final mkr f;
    public final mih g;
    public final mjc h;
    public AnnotatorModel l;
    public GuardedNativeModels m;
    public DocumentsAnnotatorModel n;
    public LangIdModel o;
    public ActionsSuggestionsModel p;
    public boolean r;
    public nzl s;
    public nzl t;
    public nzl u;
    private final Context w;
    private final mjf x;
    private final mjf y;
    private static final long v = TimeUnit.HOURS.toMillis(1);
    public static final lgq a = lgq.s("address", "email", "phone", "url", "date", "datetime", "flight");
    public static final lgq c = lgq.v("view_calendar", "view_map", "track_flight", "open_url", "send_sms", "call_phone", "send_email", "text_reply", "create_reminder", "share_location", "add_contact", "copy", new String[0]);
    public final ReadWriteLock i = new ReentrantReadWriteLock();
    public final ReadWriteLock j = new ReentrantReadWriteLock();
    public final ReadWriteLock k = new ReentrantReadWriteLock();
    private final ReadWriteLock z = new ReentrantReadWriteLock();
    private final Object A = new Object();
    public final Object q = new Object();

    public TextClassifierLibImpl(Context context, mkr mkrVar, nzl nzlVar, kzi kziVar) {
        hgz.at(context);
        this.w = context;
        this.f = mkrVar;
        this.E = nzlVar;
        mjp mjpVar = new mjp(new pac(this), kziVar);
        this.e = mjpVar;
        mjf mjeVar = new mje(new mkm(this, 4), new lab(this) { // from class: mkg
            public final /* synthetic */ TextClassifierLibImpl a;

            {
                this.a = this;
            }

            @Override // defpackage.lab
            public final Object a() {
                TextClassifierLibImpl textClassifierLibImpl;
                Object h;
                if (r2 != 0) {
                    textClassifierLibImpl = this.a;
                    textClassifierLibImpl.j.readLock().lock();
                    try {
                        LangIdModel langIdModel = textClassifierLibImpl.o;
                        if (langIdModel == null) {
                            h = kyi.a;
                        } else {
                            h = kzi.h(Float.valueOf(langIdModel.nativeGetLangIdThreshold(langIdModel.a)));
                        }
                        return h;
                    } finally {
                    }
                }
                textClassifierLibImpl = this.a;
                textClassifierLibImpl.j.readLock().lock();
                try {
                    return kzi.g(textClassifierLibImpl.t);
                } finally {
                }
            }
        }, new lab(this) { // from class: mkg
            public final /* synthetic */ TextClassifierLibImpl a;

            {
                this.a = this;
            }

            @Override // defpackage.lab
            public final Object a() {
                TextClassifierLibImpl textClassifierLibImpl;
                Object h;
                if (r2 != 0) {
                    textClassifierLibImpl = this.a;
                    textClassifierLibImpl.j.readLock().lock();
                    try {
                        LangIdModel langIdModel = textClassifierLibImpl.o;
                        if (langIdModel == null) {
                            h = kyi.a;
                        } else {
                            h = kzi.h(Float.valueOf(langIdModel.nativeGetLangIdThreshold(langIdModel.a)));
                        }
                        return h;
                    } finally {
                    }
                }
                textClassifierLibImpl = this.a;
                textClassifierLibImpl.j.readLock().lock();
                try {
                    return kzi.g(textClassifierLibImpl.t);
                } finally {
                }
            }
        });
        this.x = mjeVar;
        this.y = mkrVar.b.isEmpty() ? mjeVar : new mjs(mkrVar.b);
        this.g = new mih();
        this.h = new mjc();
        this.d = lys.g(mjpVar.a(), new mkm(this, 1), lzj.a);
    }

    public static TextClassifierLibImpl n(Context context, mkr mkrVar, maq maqVar) {
        return new TextClassifierLibImpl(context, mkrVar, new nzl(context, (byte[]) null), kzi.h(maqVar));
    }

    private static long q(Long l) {
        if (l == null) {
            return System.currentTimeMillis();
        }
        return l.longValue();
    }

    private static miy r(AnnotatorModel.ClassificationResult classificationResult, int i, int i2) {
        char c2;
        miq miqVar = new miq();
        miqVar.a = classificationResult.a;
        miqVar.b(classificationResult.b);
        mit mitVar = new mit();
        String str = classificationResult.a;
        int hashCode = str.hashCode();
        if (hashCode != -1298275357) {
            if (hashCode != 96801) {
                if (hashCode == 951526432 && str.equals("contact")) {
                    c2 = 1;
                }
                c2 = 65535;
            } else {
                if (str.equals("app")) {
                    c2 = 2;
                }
                c2 = 65535;
            }
        } else {
            if (str.equals("entity")) {
                c2 = 0;
            }
            c2 = 65535;
        }
        if (c2 != 0) {
            if (c2 != 1) {
                if (c2 == 2) {
                    String str2 = classificationResult.n;
                    if (str2 != null) {
                        mitVar.n = str2;
                    }
                    String str3 = classificationResult.o;
                    if (str3 != null) {
                        mitVar.o = str3;
                    }
                }
            } else {
                String str4 = classificationResult.e;
                if (str4 != null) {
                    mitVar.d = str4;
                }
                String str5 = classificationResult.f;
                if (str5 != null) {
                    mitVar.e = str5;
                }
                String str6 = classificationResult.g;
                if (str6 != null) {
                    mitVar.f = str6;
                }
                String str7 = classificationResult.h;
                if (str7 != null) {
                    mitVar.g = str7;
                }
                String str8 = classificationResult.i;
                if (str8 != null) {
                    mitVar.h = str8;
                }
                String str9 = classificationResult.j;
                if (str9 != null) {
                    mitVar.i = str9;
                }
                String str10 = classificationResult.k;
                if (str10 != null) {
                    mitVar.j = str10;
                }
                String str11 = classificationResult.l;
                if (str11 != null) {
                    mitVar.k = str11;
                }
                String str12 = classificationResult.m;
                if (str12 != null) {
                    mitVar.m = str12;
                }
            }
        } else {
            byte[] bArr = classificationResult.d;
            String str13 = classificationResult.m;
            try {
                mnl mnlVar = mnl.a;
                mpt mptVar = mpt.a;
                mib mibVar = (mib) mnz.parseFrom(mib.a, bArr, mnl.a);
                if (!mibVar.e.isEmpty()) {
                    mitVar.a = mibVar.e;
                }
                if (!mibVar.f.isEmpty()) {
                    mitVar.b = mibVar.f;
                }
                for (String str14 : mibVar.g) {
                    mitVar.c(str14);
                }
                int i3 = mibVar.b;
                if ((i3 & 4) != 0 && (i3 & 8) != 0) {
                    mitVar.c = new lsf(lsc.b(mibVar.h), lsc.b(mibVar.i));
                }
                if ((i3 & 16) != 0) {
                    mitVar.p = Float.valueOf(mibVar.j);
                }
                if (mibVar.d.isEmpty()) {
                    lnr listIterator = mgb.l(mibVar).listIterator();
                    while (listIterator.hasNext()) {
                        gog gogVar = (gog) listIterator.next();
                        goi goiVar = gogVar.c;
                        if (goiVar == null) {
                            goiVar = goi.a;
                        }
                        goj gojVar = goiVar.f;
                        if (gojVar == null) {
                            gojVar = goj.a;
                        }
                        if (a.C(gojVar.b) == 2) {
                            lgl lglVar = new lgl();
                            goi goiVar2 = gogVar.c;
                            if (goiVar2 == null) {
                                goiVar2 = goi.a;
                            }
                            String str15 = goiVar2.c;
                            String str16 = "";
                            if (gojVar.b == 1) {
                                str16 = (String) gojVar.c;
                            }
                            mitVar.d(mgb.s(str15, Uri.parse(str16), lglVar, null));
                        }
                    }
                } else {
                    for (mve mveVar : mibVar.d) {
                        int i4 = lgq.d;
                        lgl lglVar2 = new lgl();
                        String str17 = mveVar.c;
                        Uri parse = Uri.parse(mveVar.d);
                        String str18 = mveVar.f;
                        for (mvc mvcVar : new moh(mveVar.e, mve.a)) {
                            int i5 = mvcVar.o;
                            lgy lgyVar = miw.a;
                            Integer valueOf = Integer.valueOf(i5);
                            if (!lgyVar.containsKey(valueOf)) {
                                lglVar2.h(miv.ACTION_UNSPECIFIED);
                            } else {
                                lglVar2.h((miv) miw.a.get(valueOf));
                            }
                        }
                        mitVar.d(mgb.s(str17, parse, lglVar2, str18));
                    }
                }
                if (str13 != null && !str13.isEmpty()) {
                    mitVar.m = str13;
                }
                for (mva mvaVar : mibVar.k) {
                    mitVar.b(new mis(mvaVar.b, mvaVar.c, mvaVar.d, mvaVar.e));
                }
            } catch (mor e) {
                throw new IllegalStateException("Invalid model data.", e);
            }
        }
        Bundle bundle = new Bundle();
        mix a2 = mitVar.a();
        bundle.putString("textclassifier.extras.KG_MID", a2.a);
        bundle.putString("textclassifier.extras.KG_TITLE", a2.b);
        bundle.putStringArrayList("textclassifier.extras.KG_COLLECTION_HRIDS", new ArrayList<>(a2.c));
        bundle.putSerializable("textclassifier.extras.KG_LAT_LNG", a2.d);
        bundle.putParcelableArrayList("textclassifier.extras.KG_DEEPLINKS", new ArrayList<>(a2.e));
        bundle.putString("textclassifier.extras.CONTACT_NAME", a2.f);
        bundle.putString("textclassifier.extras.CONTACT_GIVEN_NAME", a2.g);
        bundle.putString("textclassifier.extras.CONTACT_FAMILY_NAME", a2.h);
        bundle.putString("textclassifier.extras.CONTACT_NICKNAME", a2.i);
        bundle.putString("textclassifier.extras.CONTACT_EMAIL_ADDRESS", a2.j);
        bundle.putString("textclassifier.extras.CONTACT_PHONE_NUMBER", a2.k);
        bundle.putString("textclassifier.extras.CONTACT_ACCOUNT_TYPE", a2.l);
        bundle.putString("textclassifier.extras.CONTACT_ACCOUNT_NAME", a2.m);
        bundle.putString("textclassifier.extras.CONTACT_ID", a2.o);
        bundle.putString("textclassifier.extras.CONTACT_ALTERNATE_NAME", a2.n);
        bundle.putString("textclassifier.extras.APP_NAME", a2.p);
        bundle.putString("textclassifier.extras.APP_PACKAGE_NAME", a2.q);
        Float f = a2.r;
        if (f != null) {
            bundle.putFloat("textclassifier.extras.KG_TOPICALITY_SCORE", f.floatValue());
        }
        lgh lghVar = a2.s;
        if (lghVar != null && !lghVar.isEmpty()) {
            bundle.putParcelableArrayList("textclassifier.extras.BROADER_USER_INTERESTS", new ArrayList<>(a2.s));
        }
        miqVar.h = bundle;
        miqVar.i = i;
        miqVar.j = i2;
        if (classificationResult.a.equals("date") || classificationResult.a.equals("datetime")) {
            miqVar.b = Long.valueOf(classificationResult.c.a);
            int i6 = classificationResult.c.b;
            lgy lgyVar2 = mir.i;
            Integer valueOf2 = Integer.valueOf(i6);
            hgz.ad(lgyVar2.containsKey(valueOf2), "Unknown datetime granularity value: %s", i6);
            miqVar.c = (mir) mir.i.get(valueOf2);
        }
        if (classificationResult.a.equals("number") || classificationResult.a.equals("percentage")) {
            miqVar.d = Long.valueOf(classificationResult.s);
            miqVar.e = Double.valueOf(classificationResult.t);
        }
        if (classificationResult.a.equals("duration")) {
            miqVar.f = Long.valueOf(classificationResult.r);
        }
        byte[] bArr2 = classificationResult.p;
        if (bArr2 != null) {
            miqVar.g = (byte[]) bArr2.clone();
        }
        return miqVar.a();
    }

    private static String s(uu uuVar) {
        if (uuVar == null) {
            return "";
        }
        return uuVar.d();
    }

    private final void t() {
        Date date = new Date();
        synchronized (this.A) {
            boolean z = false;
            if (this.B != null && date.getTime() < this.B.getTime() + v) {
                z = true;
            }
            mko mkoVar = new mko(tx.b((Context) this.E.a, "android.permission.READ_CONTACTS"));
            if (z && mkoVar.equals(this.C)) {
                return;
            }
            this.B = date;
            this.C = mkoVar;
            final man a2 = this.e.a();
            a2.c(new Runnable() { // from class: mjn
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        man.this.get();
                    } catch (Throwable th) {
                        Log.w("TCRefreshRunner", "Refresh run failed.", th);
                    }
                }
            }, lzj.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final mka u(AnnotatorModel.ClassificationResult[] classificationResultArr, String str, int i, int i2) {
        int length;
        lgq l;
        lgq lgqVar;
        boolean z;
        goj gojVar;
        int i3;
        String str2;
        int i4;
        Intent intent;
        Bundle bundle;
        int length2;
        vq vqVar;
        kzi h;
        ArrayList arrayList = new ArrayList();
        pt ptVar = new pt();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String substring = str.substring(i, i2);
        if (classificationResultArr == null) {
            Log.e("TextClassifierLibImpl", "[classifyText] nativeClassifier.classifyText returns null!");
        } else {
            int i5 = 0;
            while (true) {
                length = classificationResultArr.length;
                if (i5 >= length) {
                    break;
                }
                AnnotatorModel.ClassificationResult classificationResult = classificationResultArr[i5];
                arrayList.add(classificationResult.a);
                ptVar.put(classificationResult.a, Float.valueOf(classificationResult.b));
                arrayList2.add(r(classificationResult, i, i2));
                i5++;
            }
            if (length > 0) {
                AnnotatorModel.ClassificationResult classificationResult2 = classificationResultArr[0];
                if ("entity".equals(classificationResult2.a)) {
                    byte[] bArr = classificationResult2.d;
                    if (bArr == null) {
                        int i6 = lgq.d;
                        l = lmc.a;
                    } else {
                        try {
                            mnl mnlVar = mnl.a;
                            mpt mptVar = mpt.a;
                            mib mibVar = (mib) mnz.parseFrom(mib.a, bArr, mnl.a);
                            int i7 = lgq.d;
                            lgl lglVar = new lgl();
                            if (mibVar.d.isEmpty()) {
                                lgq l2 = mgb.l(mibVar);
                                int i8 = ((lmc) l2).c;
                                int i9 = 0;
                                while (i9 < i8) {
                                    gog gogVar = (gog) l2.get(i9);
                                    if (gogVar.b.isEmpty()) {
                                        lgqVar = l2;
                                        i3 = i8;
                                    } else {
                                        goi goiVar = gogVar.c;
                                        if (goiVar == null) {
                                            goiVar = goi.a;
                                        }
                                        goj gojVar2 = goiVar.f;
                                        if (gojVar2 == null) {
                                            gojVar2 = goj.a;
                                        }
                                        lgqVar = l2;
                                        if (a.C(gojVar2.b) != 2) {
                                            goj gojVar3 = goiVar.f;
                                            if (gojVar3 == null) {
                                                gojVar3 = goj.a;
                                            }
                                            if (a.C(gojVar3.b) != 1) {
                                                z = false;
                                                hgz.aa(z);
                                                hgz.aa(goiVar.b.isEmpty());
                                                gojVar = goiVar.f;
                                                if (gojVar == null) {
                                                    gojVar = goj.a;
                                                }
                                                i3 = i8;
                                                if (gojVar.b != 1) {
                                                    str2 = (String) gojVar.c;
                                                } else {
                                                    str2 = "";
                                                }
                                                Intent D = mic.D(str2);
                                                D.setFlags(268435456);
                                                if (!goiVar.e.isEmpty()) {
                                                    D.setAction(goiVar.e);
                                                }
                                                if (goiVar.c.isEmpty() && !goiVar.d.isEmpty()) {
                                                    D.setClassName(goiVar.c, goiVar.d);
                                                } else if (!goiVar.c.isEmpty()) {
                                                    D.setPackage(goiVar.c);
                                                }
                                                if (!goiVar.g.isEmpty()) {
                                                    D.setType(goiVar.g);
                                                }
                                                i4 = goiVar.h;
                                                if (i4 != 0) {
                                                    D.setFlags(i4);
                                                }
                                                if (!goiVar.i) {
                                                    D = Intent.createChooser(D, null);
                                                    D.setFlags(268435456);
                                                }
                                                Intent intent2 = D;
                                                String str3 = gogVar.b;
                                                lglVar.h(new mhl(str3, null, str3, null, intent2, intent2.hashCode()));
                                            }
                                        }
                                        z = true;
                                        hgz.aa(z);
                                        hgz.aa(goiVar.b.isEmpty());
                                        gojVar = goiVar.f;
                                        if (gojVar == null) {
                                        }
                                        i3 = i8;
                                        if (gojVar.b != 1) {
                                        }
                                        Intent D2 = mic.D(str2);
                                        D2.setFlags(268435456);
                                        if (!goiVar.e.isEmpty()) {
                                        }
                                        if (goiVar.c.isEmpty()) {
                                        }
                                        if (!goiVar.c.isEmpty()) {
                                        }
                                        if (!goiVar.g.isEmpty()) {
                                        }
                                        i4 = goiVar.h;
                                        if (i4 != 0) {
                                        }
                                        if (!goiVar.i) {
                                        }
                                        Intent intent22 = D2;
                                        String str32 = gogVar.b;
                                        lglVar.h(new mhl(str32, null, str32, null, intent22, intent22.hashCode()));
                                    }
                                    i9++;
                                    l2 = lgqVar;
                                    i8 = i3;
                                }
                            } else {
                                for (mve mveVar : mibVar.d) {
                                    if (!mveVar.f.isEmpty()) {
                                        Intent D3 = mic.D(mveVar.d);
                                        D3.setFlags(524288);
                                        D3.setAction("android.intent.action.VIEW");
                                        if (!mveVar.c.isEmpty()) {
                                            D3.setPackage(mveVar.c);
                                        }
                                        Optional findFirst = Collection.EL.stream(new moh(mveVar.e, mve.a)).findFirst();
                                        if (findFirst.isPresent()) {
                                            D3.putExtra("deeplink-action-intent", ((mvc) findFirst.get()).o);
                                        }
                                        String str4 = mveVar.f;
                                        lglVar.h(new mhl(str4, null, str4, null, D3, D3.hashCode()));
                                    }
                                }
                            }
                            l = lglVar.f();
                        } catch (mor e) {
                            throw new IllegalStateException("Invalid model data.", e);
                        }
                    }
                } else {
                    RemoteActionTemplate[] remoteActionTemplateArr = classificationResult2.q;
                    if (remoteActionTemplateArr == null) {
                        int i10 = lgq.d;
                        l = lmc.a;
                    } else {
                        l = mic.l(remoteActionTemplateArr);
                    }
                }
                lnr listIterator = l.listIterator();
                while (listIterator.hasNext()) {
                    par b = ((mhl) listIterator.next()).b(this.w);
                    if (b != null) {
                        arrayList3.add(b.a);
                        arrayList4.add(b.b);
                    }
                }
            }
        }
        mjy mjyVar = new mjy();
        mjyVar.d(substring);
        mjyVar.a = mhn.c(this.w, str, i, i2, lgq.n(kzi.g(this.s), this.x.a()));
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            String str5 = (String) arrayList.get(i11);
            mjyVar.c(str5, ((Float) ptVar.get(str5)).floatValue());
        }
        int size2 = arrayList3.size();
        for (int i12 = 0; i12 < size2; i12++) {
            mjyVar.b((RemoteActionCompat) arrayList3.get(i12));
        }
        Bundle bundle2 = new Bundle();
        this.j.readLock().lock();
        try {
            LangIdModel langIdModel = this.o;
            if (langIdModel == null) {
                h = kyi.a;
            } else {
                int a2 = langIdModel.a();
                this.j.readLock().unlock();
                Iterator it = arrayList4.iterator();
                while (true) {
                    if (it.hasNext()) {
                        intent = (Intent) it.next();
                        if (intent != null && "android.intent.action.TRANSLATE".equals(intent.getAction())) {
                            break;
                        }
                    } else {
                        intent = null;
                        break;
                    }
                }
                if (intent == null) {
                    h = kyi.a;
                } else {
                    Bundle bundleExtra = intent.getBundleExtra("android.view.textclassifier.extra.FROM_TEXT_CLASSIFIER");
                    if (bundleExtra != null && (bundle = bundleExtra.getBundle("text-languages")) != null) {
                        String[] stringArray = bundle.getStringArray("entity-type");
                        float[] floatArray = bundle.getFloatArray("score");
                        if (stringArray != null && floatArray != null && (length2 = stringArray.length) != 0 && length2 == floatArray.length) {
                            int i13 = 0;
                            for (int i14 = 1; i14 < stringArray.length; i14++) {
                                if (floatArray[i13] < floatArray[i14]) {
                                    i13 = i14;
                                }
                            }
                            vqVar = new vq(stringArray[i13], Float.valueOf(floatArray[i13]));
                            if (vqVar != null) {
                                h = kyi.a;
                            } else {
                                Object obj = vqVar.a;
                                float floatValue = ((Float) vqVar.b).floatValue();
                                Bundle bundle3 = new Bundle();
                                bundle3.putString("entity-type", (String) obj);
                                bundle3.putFloat("score", floatValue);
                                bundle3.putInt("model-version", a2);
                                bundle3.putString("model-name", a.ak(a2, "langId_v"));
                                h = kzi.h(bundle3);
                            }
                        }
                    }
                    vqVar = null;
                    if (vqVar != null) {
                    }
                }
            }
            if (h.e()) {
                bundle2.putBundle("foreign-language", (Bundle) h.b());
            }
            mgb.r(arrayList2, bundle2);
            bundle2.putParcelableArrayList("actions-intents", new ArrayList<>(arrayList4));
            mjyVar.b = bundle2;
            return mjyVar.a();
        } finally {
            this.j.readLock().unlock();
        }
    }

    @Override // defpackage.mkd
    public final mka a(mjz mjzVar) {
        return l(new mjx(mjzVar, (kzi) kyi.a, true));
    }

    @Override // defpackage.mkd
    public final mkw b(mpe mpeVar) {
        lgy lgyVar = mjw.a;
        return i(new mjw(mpeVar, kyi.a, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v26, types: [android.os.Parcelable, java.lang.Object] */
    @Override // defpackage.mkd
    public final mio c(min minVar) {
        ActionsSuggestionsModel.ConversationMessage[] conversationMessageArr;
        long longValue;
        int intValue;
        long j;
        mio a2;
        int i;
        java.util.Collection collection;
        ActionsSuggestionsModel.ActionSuggestion[] actionSuggestionArr;
        int i2;
        lgq l;
        par b;
        try {
            this.d.get();
            t();
            this.i.readLock().lock();
            this.k.readLock().lock();
            try {
                if (this.p == null) {
                    int i3 = lgq.d;
                    a2 = mio.a(lmc.a).a();
                } else {
                    List<mik> list = minVar.a;
                    mjf mjfVar = this.y;
                    ArrayList arrayList = new ArrayList();
                    for (mik mikVar : list) {
                        if (!TextUtils.isEmpty(mikVar.e)) {
                            arrayList.add(mikVar);
                        }
                    }
                    int i4 = 0;
                    if (arrayList.isEmpty()) {
                        conversationMessageArr = new ActionsSuggestionsModel.ConversationMessage[0];
                    } else {
                        ArrayDeque arrayDeque = new ArrayDeque();
                        kyz kyzVar = mif.a;
                        pt ptVar = new pt();
                        int i5 = 1;
                        for (int size = arrayList.size() - 1; size >= 0; size--) {
                            mik mikVar2 = (mik) arrayList.get(size);
                            Long l2 = mikVar2.d;
                            if (l2 == null) {
                                longValue = 0;
                            } else {
                                longValue = l2.longValue();
                            }
                            kyy kyyVar = new kyy(mif.a, mikVar2.c);
                            if (mif.b.equals(kyyVar)) {
                                intValue = 0;
                            } else {
                                Integer num = (Integer) ptVar.get(kyyVar);
                                if (num == null) {
                                    num = Integer.valueOf(i5);
                                    ptVar.put(kyyVar, num);
                                    i5++;
                                }
                                intValue = num.intValue();
                            }
                            arrayDeque.push(new ActionsSuggestionsModel.ConversationMessage(intValue, mikVar2.e.toString(), longValue, TimeZone.getDefault().getID(), mjfVar.b(mikVar2.e)));
                        }
                        conversationMessageArr = (ActionsSuggestionsModel.ConversationMessage[]) arrayDeque.toArray(new ActionsSuggestionsModel.ConversationMessage[arrayDeque.size()]);
                    }
                    if (conversationMessageArr.length == 0) {
                        int i6 = lgq.d;
                        a2 = mio.a(lmc.a).a();
                    } else {
                        ActionsSuggestionsModel.Conversation conversation = new ActionsSuggestionsModel.Conversation(conversationMessageArr);
                        ActionsSuggestionsModel actionsSuggestionsModel = this.p;
                        Context context = this.w;
                        String n = mic.n(context);
                        AnnotatorModel annotatorModel = this.l;
                        long j2 = actionsSuggestionsModel.a;
                        if (annotatorModel != null) {
                            j = annotatorModel.a();
                        } else {
                            j = 0;
                        }
                        ActionsSuggestionsModel.ActionSuggestions nativeSuggestActions = actionsSuggestionsModel.nativeSuggestActions(j2, conversation, null, j, context, n, true);
                        java.util.Collection b2 = minVar.b.b(c);
                        ArrayList<mii> arrayList2 = new ArrayList();
                        ActionsSuggestionsModel.ActionSuggestion[] actionSuggestionArr2 = nativeSuggestActions.a;
                        int length = actionSuggestionArr2.length;
                        int i7 = 0;
                        while (i7 < length) {
                            ActionsSuggestionsModel.ActionSuggestion actionSuggestion = actionSuggestionArr2[i7];
                            String str = actionSuggestion.b;
                            if (!b2.contains(str)) {
                                collection = b2;
                                actionSuggestionArr = actionSuggestionArr2;
                                i2 = length;
                            } else {
                                ArrayList arrayList3 = new ArrayList();
                                ActionsSuggestionsModel.Slot[] slotArr = actionSuggestion.g;
                                if (slotArr != null) {
                                    int length2 = slotArr.length;
                                    int i8 = i4;
                                    while (i8 < length2) {
                                        ActionsSuggestionsModel.Slot slot = slotArr[i8];
                                        arrayList3.add(new mjr(slot.a, slot.b, slot.c, slot.d, slot.e));
                                        i8++;
                                        slotArr = slotArr;
                                        b2 = b2;
                                        actionSuggestionArr2 = actionSuggestionArr2;
                                        length = length;
                                    }
                                }
                                collection = b2;
                                actionSuggestionArr = actionSuggestionArr2;
                                i2 = length;
                                hgz.at(str);
                                float f = actionSuggestion.c;
                                String str2 = actionSuggestion.a;
                                lgq j3 = lgq.j(arrayList3);
                                Bundle bundle = new Bundle();
                                RemoteActionTemplate[] remoteActionTemplateArr = actionSuggestion.f;
                                if (remoteActionTemplateArr == null) {
                                    l = lmc.a;
                                } else {
                                    l = mic.l(remoteActionTemplateArr);
                                }
                                Object obj = null;
                                if (!l.isEmpty() && (b = ((mhl) l.get(0)).b(this.w)) != null) {
                                    obj = b.a;
                                    bundle.putParcelable("action-intent", b.b);
                                }
                                bundle.putByteArray("serialized-entities-data", actionSuggestion.e);
                                bundle.putParcelable("entities-extras", mic.k(actionSuggestion.d));
                                arrayList2.add(mgb.w(str, (RemoteActionCompat) obj, str2, f, bundle, j3));
                            }
                            i7++;
                            b2 = collection;
                            actionSuggestionArr2 = actionSuggestionArr;
                            length = i2;
                            i4 = 0;
                        }
                        pt ptVar2 = new pt();
                        for (mii miiVar : arrayList2) {
                            Pair a3 = mic.a(miiVar);
                            if (a3 != null) {
                                if (ptVar2.containsKey(a3)) {
                                    i = ((Integer) ptVar2.get(a3)).intValue();
                                } else {
                                    i = 0;
                                }
                                ptVar2.put(a3, Integer.valueOf(i + 1));
                            }
                        }
                        List arrayList4 = new ArrayList();
                        for (mii miiVar2 : arrayList2) {
                            Pair a4 = mic.a(miiVar2);
                            if (a4 != null && ((Integer) ptVar2.get(a4)).intValue() != 1) {
                            }
                            arrayList4.add(miiVar2);
                        }
                        if (minVar.c >= 0) {
                            int size2 = arrayList4.size();
                            int i9 = minVar.c;
                            if (size2 > i9) {
                                arrayList4 = arrayList4.subList(0, i9);
                            }
                        }
                        Context context2 = this.w;
                        List<mik> list2 = minVar.a;
                        kzi g = kzi.g(this.u);
                        kzi g2 = kzi.g(this.s);
                        kzi a5 = this.y.a();
                        int i10 = lgq.d;
                        lgl lglVar = new lgl();
                        for (mik mikVar3 : list2) {
                            lglVar.h(Integer.valueOf(Arrays.hashCode(new Object[]{mikVar3.c, mikVar3.e, mikVar3.d})));
                        }
                        String b3 = mhn.b(Arrays.hashCode(new Object[]{lglVar, context2.getPackageName()}), lgq.o(g, g2, a5));
                        mij a6 = mio.a(arrayList4);
                        a6.b = b3;
                        a6.b(nativeSuggestActions.b);
                        a2 = a6.a();
                    }
                }
                return a2;
            } finally {
                this.i.readLock().unlock();
                this.k.readLock().unlock();
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            throw new IllegalStateException("Failed to initialize.", e);
        }
    }

    @Override // defpackage.mkd
    public final mky d(mkx mkxVar) {
        return j(new mjx(mkxVar, (kzi) kyi.a, true));
    }

    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final man f() {
        return this.d;
    }

    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final man g() {
        return lys.g(lys.h(this.d, new lzc() { // from class: mki
            @Override // defpackage.lzc
            public final man a(Object obj) {
                TextClassifierLibImpl textClassifierLibImpl = (TextClassifierLibImpl) obj;
                return TextClassifierLibImpl.this.e.a();
            }
        }, lzj.a), new mkj(0), lzj.a);
    }

    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public long getNativeGuardedNativeModelsPointer() {
        return this.m.a();
    }

    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final mku h(mkt mktVar) {
        lgq lgqVar;
        LangIdModel.LanguageResult[] nativeDetectLanguages;
        hgz.at(mktVar);
        try {
            this.d.get();
            t();
            String charSequence = mktVar.a.toString();
            this.j.readLock().lock();
            try {
                LangIdModel langIdModel = this.o;
                lgl lglVar = null;
                if (langIdModel != null) {
                    for (LangIdModel.LanguageResult languageResult : langIdModel.nativeDetectLanguages(langIdModel.a, charSequence)) {
                        Locale locale = new Locale(languageResult.a);
                        float f = languageResult.b;
                        if (lglVar == null) {
                            int i = lgq.d;
                            lglVar = new lgl();
                        }
                        lglVar.h(new mks(locale, f));
                    }
                }
                if (lglVar != null) {
                    lgqVar = lglVar.f();
                } else {
                    int i2 = lgq.d;
                    lgqVar = lmc.a;
                }
                return new mku(lgqVar);
            } finally {
                this.j.readLock().unlock();
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            throw new IllegalStateException("Failed to initialize.", e);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.CharSequence, java.lang.Object] */
    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final mkw i(mjw mjwVar) {
        ArrayList arrayList;
        ArrayList<List> arrayList2;
        float f;
        double d;
        double d2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        TextClassifierLibImpl textClassifierLibImpl = this;
        try {
            textClassifierLibImpl.d.get();
            t();
            mpe mpeVar = mjwVar.d;
            String charSequence = mpeVar.b.toString();
            String s = s((uu) mpeVar.c);
            hgz.at(charSequence);
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            java.util.Collection b = ((mkc) mjwVar.d.d).b(a);
            textClassifierLibImpl.i.readLock().lock();
            try {
                if (textClassifierLibImpl.l != null) {
                    try {
                        long q = q(null);
                        String id = TimeZone.getDefault().getID();
                        kzi kziVar = mjwVar.b;
                        if (kziVar.e()) {
                            Location location = (Location) kziVar.b();
                            d = location.getLatitude();
                            d2 = location.getLongitude();
                            if (location.hasAccuracy()) {
                                f = location.getAccuracy();
                            } else {
                                f = 0.0f;
                            }
                        } else {
                            f = 0.0f;
                            d = 180.0d;
                            d2 = 360.0d;
                        }
                        AnnotatorModel annotatorModel = textClassifierLibImpl.l;
                        ArrayList arrayList7 = arrayList5;
                        ArrayList arrayList8 = arrayList6;
                        AnnotatorModel.AnnotatedSpan[] nativeAnnotate = annotatorModel.nativeAnnotate(annotatorModel.a, charSequence, new AnnotatorModel.AnnotationOptions(q, id, s, textClassifierLibImpl.x.b(charSequence), b, ((mke) mjw.a.getOrDefault(Integer.valueOf(((Bundle) mjwVar.d.a).deepCopy().getInt("textclassifier.extras.ANNOTATION_USECASE")), mke.SMART)).c, d, d2, f, mjwVar.c));
                        if (nativeAnnotate == null) {
                            Log.e("TextClassifierLibImpl", "[generateLinks] nativeClassifier.annotate returns null!");
                        } else {
                            int length = nativeAnnotate.length;
                            int i = 0;
                            while (i < length) {
                                AnnotatorModel.AnnotatedSpan annotatedSpan = nativeAnnotate[i];
                                pt ptVar = new pt();
                                AnnotatorModel.ClassificationResult[] classificationResultArr = annotatedSpan.c;
                                if (classificationResultArr.length == 0) {
                                    arrayList3 = arrayList7;
                                    arrayList4 = arrayList8;
                                } else {
                                    ArrayList arrayList9 = new ArrayList();
                                    for (AnnotatorModel.ClassificationResult classificationResult : classificationResultArr) {
                                        ptVar.put(classificationResult.a, Float.valueOf(classificationResult.b));
                                        arrayList9.add(r(classificationResult, annotatedSpan.a, annotatedSpan.b));
                                    }
                                    arrayList3 = arrayList7;
                                    mgb.q(annotatedSpan.a, annotatedSpan.b, ptVar, arrayList3);
                                    arrayList4 = arrayList8;
                                    arrayList4.add(arrayList9);
                                }
                                i++;
                                arrayList8 = arrayList4;
                                arrayList7 = arrayList3;
                            }
                        }
                        arrayList = arrayList7;
                        arrayList2 = arrayList8;
                    } catch (Throwable th) {
                        th = th;
                        textClassifierLibImpl = this;
                        textClassifierLibImpl.i.readLock().unlock();
                        throw th;
                    }
                } else {
                    arrayList = arrayList5;
                    arrayList2 = arrayList6;
                }
                ArrayList<Bundle> arrayList10 = new ArrayList();
                for (List list : arrayList2) {
                    Bundle bundle = new Bundle();
                    mgb.r(list, bundle);
                    arrayList10.add(bundle);
                }
                Bundle bundle2 = new Bundle();
                ArrayList<? extends Parcelable> arrayList11 = new ArrayList<>();
                for (Bundle bundle3 : arrayList10) {
                    hgz.at(bundle3);
                    arrayList11.add(bundle3.deepCopy());
                }
                bundle2.putParcelableArrayList("gms.textclassifier.text_link_extras", arrayList11);
                mkw p = mgb.p(charSequence, arrayList, bundle2);
                this.i.readLock().unlock();
                return p;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            throw new IllegalStateException("Failed to initialize.", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x013b A[Catch: all -> 0x0248, TryCatch #1 {all -> 0x0248, blocks: (B:5:0x0039, B:7:0x0041, B:9:0x0045, B:11:0x0057, B:13:0x006d, B:17:0x0087, B:21:0x0098, B:23:0x00d8, B:26:0x00e0, B:28:0x00e6, B:30:0x00ec, B:36:0x00ff, B:38:0x013b, B:40:0x0141, B:42:0x0156, B:50:0x01a0, B:54:0x01ac, B:58:0x01b4, B:59:0x01bb, B:61:0x01c1, B:62:0x01d5, B:43:0x0164, B:45:0x0169, B:46:0x018d, B:48:0x0197, B:20:0x0094), top: B:87:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0156 A[Catch: all -> 0x0248, TryCatch #1 {all -> 0x0248, blocks: (B:5:0x0039, B:7:0x0041, B:9:0x0045, B:11:0x0057, B:13:0x006d, B:17:0x0087, B:21:0x0098, B:23:0x00d8, B:26:0x00e0, B:28:0x00e6, B:30:0x00ec, B:36:0x00ff, B:38:0x013b, B:40:0x0141, B:42:0x0156, B:50:0x01a0, B:54:0x01ac, B:58:0x01b4, B:59:0x01bb, B:61:0x01c1, B:62:0x01d5, B:43:0x0164, B:45:0x0169, B:46:0x018d, B:48:0x0197, B:20:0x0094), top: B:87:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0164 A[Catch: all -> 0x0248, TryCatch #1 {all -> 0x0248, blocks: (B:5:0x0039, B:7:0x0041, B:9:0x0045, B:11:0x0057, B:13:0x006d, B:17:0x0087, B:21:0x0098, B:23:0x00d8, B:26:0x00e0, B:28:0x00e6, B:30:0x00ec, B:36:0x00ff, B:38:0x013b, B:40:0x0141, B:42:0x0156, B:50:0x01a0, B:54:0x01ac, B:58:0x01b4, B:59:0x01bb, B:61:0x01c1, B:62:0x01d5, B:43:0x0164, B:45:0x0169, B:46:0x018d, B:48:0x0197, B:20:0x0094), top: B:87:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c1 A[Catch: all -> 0x0248, LOOP:0: B:59:0x01bb->B:61:0x01c1, LOOP_END, TryCatch #1 {all -> 0x0248, blocks: (B:5:0x0039, B:7:0x0041, B:9:0x0045, B:11:0x0057, B:13:0x006d, B:17:0x0087, B:21:0x0098, B:23:0x00d8, B:26:0x00e0, B:28:0x00e6, B:30:0x00ec, B:36:0x00ff, B:38:0x013b, B:40:0x0141, B:42:0x0156, B:50:0x01a0, B:54:0x01ac, B:58:0x01b4, B:59:0x01bb, B:61:0x01c1, B:62:0x01d5, B:43:0x0164, B:45:0x0169, B:46:0x018d, B:48:0x0197, B:20:0x0094), top: B:87:0x0039 }] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r10v8, types: [java.util.Map] */
    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final mky j(mjx mjxVar) {
        mkb mkbVar;
        double d;
        double d2;
        float f;
        String widgetType;
        int i;
        int i2;
        int i3;
        int i4;
        Context context;
        int i5;
        int i6;
        AnnotatorModel.ClassificationResult[] b;
        ArrayList arrayList;
        pt ptVar;
        mka mkaVar;
        boolean z;
        int i7;
        int i8;
        try {
            this.d.get();
            Object obj = mjxVar.b;
            t();
            mkx mkxVar = (mkx) obj;
            String charSequence = mkxVar.a.toString();
            String s = s(mkxVar.d);
            ArrayList<String> arrayList2 = new ArrayList();
            pt ptVar2 = new pt();
            ArrayList arrayList3 = new ArrayList();
            this.i.readLock().lock();
            int i9 = mkxVar.b;
            int i10 = mkxVar.c;
            try {
                mkb mkbVar2 = null;
                mka mkaVar2 = null;
                if (charSequence.length() > 0 && this.l != null) {
                    String b2 = this.x.b(charSequence);
                    Object obj2 = mjxVar.c;
                    if (((kzi) obj2).e()) {
                        Location location = (Location) ((kzi) obj2).b();
                        d = location.getLatitude();
                        double longitude = location.getLongitude();
                        if (location.hasAccuracy()) {
                            f = location.getAccuracy();
                        } else {
                            f = 0.0f;
                        }
                        d2 = longitude;
                    } else {
                        d = 180.0d;
                        d2 = 360.0d;
                        f = 0.0f;
                    }
                    double d3 = d;
                    TextClassificationContext textClassificationContext = ((mkx) mjxVar.b).f;
                    if (textClassificationContext == null) {
                        widgetType = "webview";
                    } else {
                        widgetType = textClassificationContext.getWidgetType();
                    }
                    AnnotatorModel annotatorModel = this.l;
                    ArrayList arrayList4 = arrayList3;
                    pt ptVar3 = ptVar2;
                    int[] nativeSuggestSelection = annotatorModel.nativeSuggestSelection(annotatorModel.a, charSequence, i9, i10, widgetType, new AnnotatorModel.SelectionOptions(s, b2, mke.SMART.c, d3, d2, f, mjxVar.a));
                    boolean z2 = true;
                    if (nativeSuggestSelection != null && (i7 = nativeSuggestSelection[0]) < (i8 = nativeSuggestSelection[1]) && i7 >= 0 && i8 <= charSequence.length()) {
                        int i11 = nativeSuggestSelection[0];
                        i = i9;
                        if (i11 <= i) {
                            int i12 = nativeSuggestSelection[1];
                            i2 = i10;
                            if (i12 >= i2) {
                                i4 = i11;
                                i3 = i12;
                                Calendar calendar = Calendar.getInstance();
                                AnnotatorModel annotatorModel2 = this.l;
                                AnnotatorModel.ClassificationOptions classificationOptions = new AnnotatorModel.ClassificationOptions(calendar.getTimeInMillis(), calendar.getTimeZone().getID(), s, b2, mke.SMART.c, d3, d2, f, uu.b().d(), mjxVar.a);
                                if (((mkx) obj).e) {
                                    context = this.w;
                                } else {
                                    context = null;
                                }
                                i5 = i4;
                                i6 = i3;
                                b = annotatorModel2.b(charSequence, i5, i6, classificationOptions, context, mic.n(this.w));
                                if (b == null) {
                                    Log.e("TextClassifierLibImpl", "[suggestSelection] nativeClassifier.classifyText returns null!");
                                    mkaVar = null;
                                    arrayList = arrayList4;
                                    ptVar = ptVar3;
                                } else {
                                    int length = b.length;
                                    int i13 = 0;
                                    while (i13 < length) {
                                        AnnotatorModel.ClassificationResult classificationResult = b[i13];
                                        arrayList2.add(classificationResult.a);
                                        pt ptVar4 = ptVar3;
                                        ptVar4.put(classificationResult.a, Float.valueOf(classificationResult.b));
                                        ArrayList arrayList5 = arrayList4;
                                        arrayList5.add(r(classificationResult, i5, i6));
                                        i13++;
                                        arrayList4 = arrayList5;
                                        ptVar3 = ptVar4;
                                    }
                                    arrayList = arrayList4;
                                    ptVar = ptVar3;
                                    if (((mkx) obj).e) {
                                        calendar.getTimeInMillis();
                                        mkaVar2 = u(b, charSequence, i5, i6);
                                    }
                                    mkaVar = mkaVar2;
                                }
                                pt ptVar5 = new pt();
                                if (i5 >= 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                hgz.aa(z);
                                if (i6 <= i5) {
                                    z2 = false;
                                }
                                hgz.aa(z2);
                                for (String str : arrayList2) {
                                    mgb.o(str, ((Float) ptVar.get(str)).floatValue(), ptVar5);
                                }
                                Bundle bundle = new Bundle();
                                mgb.r(arrayList, bundle);
                                return mgb.n(i5, i6, ptVar5, mhn.c(this.w, charSequence, i5, i6, lgq.n(kzi.g(this.s), this.x.a())), mkaVar, bundle);
                            }
                            i3 = i2;
                            i4 = i;
                            Calendar calendar2 = Calendar.getInstance();
                            AnnotatorModel annotatorModel22 = this.l;
                            AnnotatorModel.ClassificationOptions classificationOptions2 = new AnnotatorModel.ClassificationOptions(calendar2.getTimeInMillis(), calendar2.getTimeZone().getID(), s, b2, mke.SMART.c, d3, d2, f, uu.b().d(), mjxVar.a);
                            if (((mkx) obj).e) {
                            }
                            i5 = i4;
                            i6 = i3;
                            b = annotatorModel22.b(charSequence, i5, i6, classificationOptions2, context, mic.n(this.w));
                            if (b == null) {
                            }
                            pt ptVar52 = new pt();
                            if (i5 >= 0) {
                            }
                            hgz.aa(z);
                            if (i6 <= i5) {
                            }
                            hgz.aa(z2);
                            while (r2.hasNext()) {
                            }
                            Bundle bundle2 = new Bundle();
                            mgb.r(arrayList, bundle2);
                            return mgb.n(i5, i6, ptVar52, mhn.c(this.w, charSequence, i5, i6, lgq.n(kzi.g(this.s), this.x.a())), mkaVar, bundle2);
                        }
                    } else {
                        i = i9;
                    }
                    i2 = i10;
                    i3 = i2;
                    i4 = i;
                    Calendar calendar22 = Calendar.getInstance();
                    AnnotatorModel annotatorModel222 = this.l;
                    AnnotatorModel.ClassificationOptions classificationOptions22 = new AnnotatorModel.ClassificationOptions(calendar22.getTimeInMillis(), calendar22.getTimeZone().getID(), s, b2, mke.SMART.c, d3, d2, f, uu.b().d(), mjxVar.a);
                    if (((mkx) obj).e) {
                    }
                    i5 = i4;
                    i6 = i3;
                    b = annotatorModel222.b(charSequence, i5, i6, classificationOptions22, context, mic.n(this.w));
                    if (b == null) {
                    }
                    pt ptVar522 = new pt();
                    if (i5 >= 0) {
                    }
                    hgz.aa(z);
                    if (i6 <= i5) {
                    }
                    hgz.aa(z2);
                    while (r2.hasNext()) {
                    }
                    Bundle bundle22 = new Bundle();
                    mgb.r(arrayList, bundle22);
                    return mgb.n(i5, i6, ptVar522, mhn.c(this.w, charSequence, i5, i6, lgq.n(kzi.g(this.s), this.x.a())), mkaVar, bundle22);
                }
                this.i.readLock().unlock();
                Context context2 = this.w;
                synchronized (mkb.a) {
                    WeakReference weakReference = (WeakReference) mkb.b.get(context2);
                    if (weakReference != null) {
                        mkbVar2 = (mkb) weakReference.get();
                    }
                    if (mkbVar2 == null) {
                        mkbVar = new mkb(context2);
                        mkb.b.put(context2, new WeakReference(mkbVar));
                    } else {
                        mkbVar = mkbVar2;
                    }
                }
                return mkbVar.c.d(mkxVar);
            } finally {
                this.i.readLock().unlock();
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            throw new IllegalStateException("Failed to initialize.", e);
        }
    }

    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final void k(mhp mhpVar, mhw mhwVar) {
        this.f.a.a(mhpVar, mhwVar);
    }

    @Override // com.google.knowledge.cerebra.sense.textclassifier.tclib.TextClassifierLib
    public final mka l(mjx mjxVar) {
        AnnotatorModel.ClassificationResult[] classificationResultArr;
        double d;
        float f;
        double d2;
        try {
            this.d.get();
            Object obj = mjxVar.c;
            t();
            ReadWriteLock readWriteLock = this.i;
            mjz mjzVar = (mjz) obj;
            Long l = mjzVar.e;
            uu uuVar = mjzVar.d;
            String charSequence = mjzVar.a.toString();
            String s = s(uuVar);
            long q = q(l);
            readWriteLock.readLock().lock();
            try {
                if (this.l != null) {
                    Object obj2 = mjxVar.b;
                    if (((kzi) obj2).e()) {
                        Location location = (Location) ((kzi) obj2).b();
                        double latitude = location.getLatitude();
                        double longitude = location.getLongitude();
                        if (location.hasAccuracy()) {
                            f = location.getAccuracy();
                        } else {
                            f = 0.0f;
                        }
                        d2 = longitude;
                        d = latitude;
                    } else {
                        d = 180.0d;
                        f = 0.0f;
                        d2 = 360.0d;
                    }
                    AnnotatorModel annotatorModel = this.l;
                    int i = ((mjz) obj).b;
                    int i2 = ((mjz) obj).c;
                    AnnotatorModel.ClassificationOptions classificationOptions = new AnnotatorModel.ClassificationOptions(q, TimeZone.getDefault().getID(), s, this.x.b(charSequence), mke.SMART.c, d, d2, f, uu.b().d(), mjxVar.a);
                    Context context = this.w;
                    classificationResultArr = annotatorModel.b(charSequence, i, i2, classificationOptions, context, mic.n(context));
                } else {
                    classificationResultArr = null;
                }
                return u(classificationResultArr, charSequence, ((mjz) obj).b, ((mjz) obj).c);
            } finally {
                this.i.readLock().unlock();
            }
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            throw new IllegalStateException("Failed to initialize.", e);
        }
    }

    public final man m(maq maqVar) {
        synchronized (this.q) {
            if (this.D) {
                return mgb.I(mkn.a);
            } else if (this.r) {
                this.D = true;
                return maqVar.b(new Callable() { // from class: mkf
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        lub lubVar = new lub();
                        final TextClassifierLibImpl textClassifierLibImpl = TextClassifierLibImpl.this;
                        lubVar.c(new Closeable() { // from class: mkh
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                int i = r2;
                                if (i != 0) {
                                    if (i != 1) {
                                        textClassifierLibImpl.o();
                                        return;
                                    } else {
                                        textClassifierLibImpl.p();
                                        return;
                                    }
                                }
                                TextClassifierLibImpl textClassifierLibImpl2 = textClassifierLibImpl;
                                textClassifierLibImpl2.j.writeLock().lock();
                                try {
                                    LangIdModel langIdModel = textClassifierLibImpl2.o;
                                    if (langIdModel != null) {
                                        langIdModel.close();
                                        textClassifierLibImpl2.o = null;
                                        textClassifierLibImpl2.t = null;
                                    }
                                } finally {
                                    textClassifierLibImpl2.j.writeLock().unlock();
                                }
                            }
                        });
                        lubVar.c(new Closeable() { // from class: mkh
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                int i = r2;
                                if (i != 0) {
                                    if (i != 1) {
                                        textClassifierLibImpl.o();
                                        return;
                                    } else {
                                        textClassifierLibImpl.p();
                                        return;
                                    }
                                }
                                TextClassifierLibImpl textClassifierLibImpl2 = textClassifierLibImpl;
                                textClassifierLibImpl2.j.writeLock().lock();
                                try {
                                    LangIdModel langIdModel = textClassifierLibImpl2.o;
                                    if (langIdModel != null) {
                                        langIdModel.close();
                                        textClassifierLibImpl2.o = null;
                                        textClassifierLibImpl2.t = null;
                                    }
                                } finally {
                                    textClassifierLibImpl2.j.writeLock().unlock();
                                }
                            }
                        });
                        lubVar.c(new Closeable() { // from class: mkh
                            @Override // java.io.Closeable, java.lang.AutoCloseable
                            public final void close() {
                                int i = r2;
                                if (i != 0) {
                                    if (i != 1) {
                                        textClassifierLibImpl.o();
                                        return;
                                    } else {
                                        textClassifierLibImpl.p();
                                        return;
                                    }
                                }
                                TextClassifierLibImpl textClassifierLibImpl2 = textClassifierLibImpl;
                                textClassifierLibImpl2.j.writeLock().lock();
                                try {
                                    LangIdModel langIdModel = textClassifierLibImpl2.o;
                                    if (langIdModel != null) {
                                        langIdModel.close();
                                        textClassifierLibImpl2.o = null;
                                        textClassifierLibImpl2.t = null;
                                    }
                                } finally {
                                    textClassifierLibImpl2.j.writeLock().unlock();
                                }
                            }
                        });
                        lubVar.c(textClassifierLibImpl.m);
                        lubVar.c(textClassifierLibImpl.f.c);
                        lubVar.c(textClassifierLibImpl.f.d);
                        lubVar.c(textClassifierLibImpl.f.e);
                        lubVar.c(textClassifierLibImpl.f.f);
                        lubVar.c(textClassifierLibImpl.f.g);
                        lubVar.c(textClassifierLibImpl.f.h);
                        lubVar.c(textClassifierLibImpl.f.i);
                        lubVar.c(textClassifierLibImpl.g);
                        lubVar.c(textClassifierLibImpl.n);
                        lubVar.c(textClassifierLibImpl.f.j);
                        lubVar.close();
                        return mkn.a;
                    }
                });
            } else {
                synchronized (this.A) {
                    this.B = new Date();
                }
                if (this.m == null) {
                    try {
                        this.m = new GuardedNativeModels();
                    } catch (UnsatisfiedLinkError e) {
                        return mgb.H(e);
                    }
                }
                this.z.writeLock().lock();
                try {
                    try {
                        if (this.n == null) {
                            this.n = new DocumentsAnnotatorModel();
                        }
                        this.z.writeLock().unlock();
                        man manVar = mai.a;
                        Objects.requireNonNull(this.g);
                        Objects.requireNonNull(this.h);
                        man g = lys.g(mgb.F(manVar, manVar, manVar, manVar, maqVar.b(new Callable() { // from class: mkk
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return null;
                            }
                        }), maqVar.b(new Callable() { // from class: mkk
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return null;
                            }
                        })), new kza() { // from class: mkl
                            /* JADX WARN: Code restructure failed: missing block: B:21:0x0053, code lost:
                                if (r5.a == false) goto L23;
                             */
                            @Override // defpackage.kza
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object a(Object obj) {
                                mia miaVar;
                                List list = (List) obj;
                                TextClassifierLibImpl textClassifierLibImpl = TextClassifierLibImpl.this;
                                try {
                                    mjl a2 = textClassifierLibImpl.f.c.a();
                                    mjl a3 = textClassifierLibImpl.f.f.a();
                                    mjl a4 = textClassifierLibImpl.f.h.a();
                                    mjl a5 = textClassifierLibImpl.f.i.a();
                                    try {
                                        mjl a6 = textClassifierLibImpl.f.g.a();
                                        int i = 0;
                                        if (!a2.a && !a3.a && !a6.a) {
                                            mih mihVar = textClassifierLibImpl.g;
                                            boolean z = mihVar.b;
                                            mihVar.b = false;
                                            if (!z) {
                                                mjc mjcVar = textClassifierLibImpl.h;
                                                boolean z2 = mjcVar.a;
                                                mjcVar.a = false;
                                                if (!z2) {
                                                    if (!a4.a) {
                                                    }
                                                }
                                            }
                                        }
                                        Object obj2 = a2.b;
                                        mla mlaVar = (mla) a3.b;
                                        Object obj3 = a6.b;
                                        mhx mhxVar = textClassifierLibImpl.g.a;
                                        ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) a4.b;
                                        ParcelFileDescriptor parcelFileDescriptor2 = (ParcelFileDescriptor) a5.b;
                                        Object obj4 = textClassifierLibImpl.h.b;
                                        if (mlaVar == null) {
                                            miaVar = null;
                                        } else {
                                            mns createBuilder = mia.a.createBuilder();
                                            lgq e2 = mlaVar.e();
                                            int size = e2.size();
                                            while (i < size) {
                                                mkz mkzVar = (mkz) e2.get(i);
                                                mns createBuilder2 = mhz.a.createBuilder();
                                                String e3 = mkzVar.e();
                                                lgq lgqVar = e2;
                                                if (!createBuilder2.b.isMutable()) {
                                                    createBuilder2.o();
                                                }
                                                mhz mhzVar = (mhz) createBuilder2.b;
                                                e3.getClass();
                                                int i2 = size;
                                                mhzVar.b |= 1;
                                                mhzVar.c = e3;
                                                String m = mgb.m(mkzVar.c());
                                                if (!createBuilder2.b.isMutable()) {
                                                    createBuilder2.o();
                                                }
                                                mhz mhzVar2 = (mhz) createBuilder2.b;
                                                m.getClass();
                                                mhzVar2.b |= 2;
                                                mhzVar2.d = m;
                                                String m2 = mgb.m(mkzVar.a());
                                                if (!createBuilder2.b.isMutable()) {
                                                    createBuilder2.o();
                                                }
                                                mhz mhzVar3 = (mhz) createBuilder2.b;
                                                m2.getClass();
                                                mhzVar3.b |= 4;
                                                mhzVar3.e = m2;
                                                if (mkzVar.b() != null) {
                                                    String m3 = mgb.m(mkzVar.b());
                                                    if (!createBuilder2.b.isMutable()) {
                                                        createBuilder2.o();
                                                    }
                                                    mhz mhzVar4 = (mhz) createBuilder2.b;
                                                    m3.getClass();
                                                    mhzVar4.b |= 8;
                                                    mhzVar4.f = m3;
                                                }
                                                if (mkzVar.d() != null) {
                                                    String m4 = mgb.m(mkzVar.d());
                                                    if (!createBuilder2.b.isMutable()) {
                                                        createBuilder2.o();
                                                    }
                                                    mhz mhzVar5 = (mhz) createBuilder2.b;
                                                    m4.getClass();
                                                    mhzVar5.b |= 16;
                                                    mhzVar5.g = m4;
                                                }
                                                mhz mhzVar6 = (mhz) createBuilder2.m();
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mia miaVar2 = (mia) createBuilder.b;
                                                mhzVar6.getClass();
                                                moo mooVar = miaVar2.c;
                                                if (!mooVar.c()) {
                                                    miaVar2.c = mnz.mutableCopy(mooVar);
                                                }
                                                miaVar2.c.add(mhzVar6);
                                                i++;
                                                e2 = lgqVar;
                                                size = i2;
                                            }
                                            if (mlaVar.a() != null) {
                                                String m5 = mgb.m(mlaVar.a());
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mia miaVar3 = (mia) createBuilder.b;
                                                m5.getClass();
                                                miaVar3.b |= 1;
                                                miaVar3.d = m5;
                                            }
                                            if (mlaVar.d() != null) {
                                                String m6 = mgb.m(mlaVar.d());
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mia miaVar4 = (mia) createBuilder.b;
                                                m6.getClass();
                                                miaVar4.b |= 2;
                                                miaVar4.e = m6;
                                            }
                                            if (mlaVar.b() != null) {
                                                String m7 = mgb.m(mlaVar.b());
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mia miaVar5 = (mia) createBuilder.b;
                                                m7.getClass();
                                                miaVar5.b |= 4;
                                                miaVar5.f = m7;
                                            }
                                            if (mlaVar.c() != null) {
                                                String m8 = mgb.m(mlaVar.c());
                                                if (!createBuilder.b.isMutable()) {
                                                    createBuilder.o();
                                                }
                                                mia miaVar6 = (mia) createBuilder.b;
                                                m8.getClass();
                                                miaVar6.b |= 8;
                                                miaVar6.g = m8;
                                            }
                                            miaVar = (mia) createBuilder.m();
                                        }
                                        if (obj2 == null) {
                                            textClassifierLibImpl.p();
                                        } else {
                                            try {
                                                AnnotatorModel annotatorModel = new AnnotatorModel((AssetFileDescriptor) obj2);
                                                if (miaVar != null) {
                                                    if (!annotatorModel.nativeInitializeKnowledgeEngine(annotatorModel.a, miaVar.toByteArray())) {
                                                        throw new IllegalArgumentException("Couldn't initialize the KG engine");
                                                    }
                                                }
                                                if (obj3 != null && !annotatorModel.nativeInitializePersonNameEngine(annotatorModel.a, ((AssetFileDescriptor) obj3).getParcelFileDescriptor().getFd(), ((AssetFileDescriptor) obj3).getStartOffset(), ((AssetFileDescriptor) obj3).getLength())) {
                                                    throw new IllegalArgumentException("Couldn't initialize the person name engine");
                                                }
                                                int nativeGetVersionWithOffset = AnnotatorModel.nativeGetVersionWithOffset(((AssetFileDescriptor) obj2).getParcelFileDescriptor().getFd(), ((AssetFileDescriptor) obj2).getStartOffset(), ((AssetFileDescriptor) obj2).getLength());
                                                String nativeGetLocalesWithOffset = AnnotatorModel.nativeGetLocalesWithOffset(((AssetFileDescriptor) obj2).getParcelFileDescriptor().getFd(), ((AssetFileDescriptor) obj2).getStartOffset(), ((AssetFileDescriptor) obj2).getLength());
                                                textClassifierLibImpl.m.c(annotatorModel);
                                                textClassifierLibImpl.i.writeLock().lock();
                                                try {
                                                    textClassifierLibImpl.p();
                                                    textClassifierLibImpl.l = annotatorModel;
                                                    textClassifierLibImpl.s = new nzl(nativeGetVersionWithOffset, nativeGetLocalesWithOffset);
                                                    Object obj5 = textClassifierLibImpl.s.a;
                                                } finally {
                                                    textClassifierLibImpl.i.writeLock().unlock();
                                                }
                                            } catch (IllegalArgumentException e4) {
                                                throw new mjk("Could not load model from ".concat(obj2.toString()), e4);
                                            }
                                        }
                                        a6.close();
                                        a5.close();
                                        a4.close();
                                        a3.close();
                                        a2.close();
                                        return mkn.a;
                                    } catch (Throwable th) {
                                        try {
                                            a5.close();
                                        } catch (Throwable th2) {
                                            th.addSuppressed(th2);
                                        }
                                        throw th;
                                    }
                                } catch (mjk e5) {
                                    throw new mjq("Failed to load the native annotator.", e5);
                                }
                            }
                        }, maqVar);
                        man g2 = lys.g(mai.a, new mkm(this, 0), maqVar);
                        man manVar2 = mai.a;
                        return lys.g(mgb.F(g, g2, lys.g(mgb.F(manVar2, manVar2), new mkm(this, 2), maqVar), lys.g(mgb.F(g, g2), new mkm(this, 3), maqVar)), new mkj(2), maqVar);
                    } catch (Throwable th) {
                        this.z.writeLock().unlock();
                        throw th;
                    }
                } catch (UnsatisfiedLinkError e2) {
                    man H = mgb.H(e2);
                    this.z.writeLock().unlock();
                    return H;
                }
            }
        }
    }

    public final void o() {
        this.k.writeLock().lock();
        try {
            ActionsSuggestionsModel actionsSuggestionsModel = this.p;
            if (actionsSuggestionsModel != null) {
                actionsSuggestionsModel.close();
                this.p = null;
                this.u = null;
            }
        } finally {
            this.k.writeLock().unlock();
        }
    }

    public final void p() {
        this.i.writeLock().lock();
        try {
            AnnotatorModel annotatorModel = this.l;
            if (annotatorModel != null) {
                annotatorModel.close();
                this.l = null;
                this.s = null;
            }
        } finally {
            this.i.writeLock().unlock();
        }
    }
}
