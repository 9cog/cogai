package defpackage;

import android.content.ContentProviderClient;
import android.content.ContentUris;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.database.Cursor;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.RemoteException;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
/* compiled from: PG */
/* renamed from: vg  reason: default package */
/* loaded from: classes.dex */
public final class vg {
    public static final pz a = new pz(16);
    public static final ExecutorService b;
    public static final Object c;
    public static final qa d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new vj());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new qa();
    }

    public static String a(List list, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((vc) list.get(i2)).e);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0277, code lost:
        if (r1 == false) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0279, code lost:
        r1 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x027b, code lost:
        r0 = defpackage.wl.w(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x027f, code lost:
        if (r0 == null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0281, code lost:
        r1 = r0.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x0282, code lost:
        if (r1 != 0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0285, code lost:
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0286, code lost:
        if (r4 >= r1) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0288, code lost:
        r5 = r0[r4].d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x028c, code lost:
        if (r5 == 0) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x028e, code lost:
        if (r5 >= 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0290, code lost:
        r1 = -3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0292, code lost:
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0294, code lost:
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0297, code lost:
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0299, code lost:
        r1 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x029a, code lost:
        if (r1 == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x029c, code lost:
        r1 = new defpackage.kpr(r1, (byte[]) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02ae, code lost:
        if (r6.size() <= 1) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02b0, code lost:
        r0 = defpackage.uo.a;
        defpackage.wr.l("TypefaceCompat.createFromFontInfoWithFallback");
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02b7, code lost:
        r0 = r26.getContentResolver();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02bc, code lost:
        r7 = defpackage.ta.K((defpackage.vh[]) r6.get(0), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02c6, code lost:
        if (r7 != null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ca, code lost:
        r8 = new android.graphics.Typeface.CustomFallbackBuilder(r7);
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02d4, code lost:
        if (r9 >= r6.size()) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02d6, code lost:
        r5 = defpackage.ta.K((defpackage.vh[]) r6.get(r9), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02e0, code lost:
        if (r5 == null) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02e2, code lost:
        r8.addCustomFallback(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02e5, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02e8, code lost:
        r0 = r8.setStyle(defpackage.ta.J(r7, r28).getStyle()).build();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02f9, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02fa, code lost:
        android.util.Log.w("TypefaceCompatApi29Impl", "Font load failed", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0307, code lost:
        r0 = defpackage.wl.w(r6);
        r5 = defpackage.uo.a;
        defpackage.wr.l("TypefaceCompat.createFromFontInfo");
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0316, code lost:
        r0 = defpackage.ta.K(r0, r26.getContentResolver());
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x031a, code lost:
        if (r0 != null) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x031e, code lost:
        r0 = new android.graphics.Typeface.CustomFallbackBuilder(r0).setStyle(defpackage.ta.J(r0, r28).getStyle()).build();
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0334, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0335, code lost:
        android.util.Log.w("TypefaceCompatApi29Impl", "Font load failed", r0);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x033e A[Catch: all -> 0x0367, TryCatch #11 {all -> 0x0367, blocks: (B:3:0x000b, B:5:0x0015, B:7:0x001c, B:103:0x0230, B:133:0x029c, B:134:0x02a5, B:137:0x02b0, B:155:0x02fe, B:171:0x033e, B:172:0x034b, B:159:0x0307, B:169:0x0339, B:117:0x027b, B:119:0x0281, B:124:0x0288, B:129:0x0294, B:112:0x0272, B:177:0x0358, B:178:0x035b, B:179:0x035c, B:138:0x02b7, B:140:0x02bc, B:143:0x02ca, B:144:0x02d0, B:146:0x02d6, B:148:0x02e2, B:149:0x02e5, B:150:0x02e8, B:153:0x02fa, B:160:0x0312, B:161:0x0316, B:164:0x031e, B:167:0x0335), top: B:193:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x034b A[Catch: all -> 0x0367, TryCatch #11 {all -> 0x0367, blocks: (B:3:0x000b, B:5:0x0015, B:7:0x001c, B:103:0x0230, B:133:0x029c, B:134:0x02a5, B:137:0x02b0, B:155:0x02fe, B:171:0x033e, B:172:0x034b, B:159:0x0307, B:169:0x0339, B:117:0x027b, B:119:0x0281, B:124:0x0288, B:129:0x0294, B:112:0x0272, B:177:0x0358, B:178:0x035b, B:179:0x035c, B:138:0x02b7, B:140:0x02bc, B:143:0x02ca, B:144:0x02d0, B:146:0x02d6, B:148:0x02e2, B:149:0x02e5, B:150:0x02e8, B:153:0x02fa, B:160:0x0312, B:161:0x0316, B:164:0x031e, B:167:0x0335), top: B:193:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f6 A[Catch: all -> 0x0226, TRY_ENTER, TryCatch #9 {all -> 0x0357, blocks: (B:8:0x0023, B:9:0x002a, B:11:0x0030, B:14:0x0059, B:40:0x00e7, B:86:0x0205, B:102:0x022b, B:37:0x00dc, B:38:0x00e1, B:41:0x00ee, B:84:0x01f6, B:85:0x01f9, B:96:0x021f, B:97:0x0222, B:98:0x0225, B:12:0x0044, B:16:0x005e, B:18:0x0066, B:20:0x0070, B:22:0x0083, B:23:0x008f, B:24:0x0095, B:26:0x009b, B:35:0x00d4, B:30:0x00b7, B:32:0x00bd, B:34:0x00d1, B:36:0x00d7, B:105:0x0235, B:106:0x0255, B:107:0x0256, B:108:0x026c), top: B:187:0x0023 }] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kpr b(String str, Context context, List list, int i) {
        kpr kprVar;
        boolean z;
        ArrayList arrayList;
        Typeface typeface;
        Cursor cursor;
        String[] strArr;
        String[] strArr2;
        String str2;
        int i2;
        int i3;
        int i4;
        Uri withAppendedId;
        int i5;
        boolean z2;
        String str3 = "content";
        wr.l("getFontSync");
        try {
            Typeface typeface2 = (Typeface) a.a(str);
            if (typeface2 != null) {
                kprVar = new kpr(typeface2);
            } else {
                try {
                    pz pzVar = vb.a;
                    wr.l("FontProvider.getFontFamilyResult");
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            if (i7 < list.size()) {
                                vc vcVar = (vc) list.get(i7);
                                PackageManager packageManager = context.getPackageManager();
                                context.getResources();
                                wr.l("FontProvider.getProvider");
                                List list2 = vcVar.d;
                                va vaVar = new va(vcVar.a, vcVar.b, list2);
                                ProviderInfo providerInfo = (ProviderInfo) vb.a.a(vaVar);
                                if (providerInfo == null) {
                                    String str4 = vcVar.a;
                                    ProviderInfo resolveContentProvider = packageManager.resolveContentProvider(str4, i6);
                                    if (resolveContentProvider != null) {
                                        if (resolveContentProvider.packageName.equals(vcVar.b)) {
                                            Signature[] signatureArr = packageManager.getPackageInfo(resolveContentProvider.packageName, 64).signatures;
                                            ArrayList arrayList3 = new ArrayList();
                                            for (Signature signature : signatureArr) {
                                                arrayList3.add(signature.toByteArray());
                                            }
                                            Collections.sort(arrayList3, vb.b);
                                            int i8 = 0;
                                            while (true) {
                                                if (i8 < list2.size()) {
                                                    ArrayList arrayList4 = new ArrayList((Collection) list2.get(i8));
                                                    Collections.sort(arrayList4, vb.b);
                                                    if (arrayList3.size() == arrayList4.size()) {
                                                        for (int i9 = 0; i9 < arrayList3.size(); i9++) {
                                                            if (Arrays.equals((byte[]) arrayList3.get(i9), (byte[]) arrayList4.get(i9))) {
                                                            }
                                                        }
                                                        vb.a.b(vaVar, resolveContentProvider);
                                                        Trace.endSection();
                                                        providerInfo = resolveContentProvider;
                                                        break;
                                                    }
                                                    i8++;
                                                } else {
                                                    Trace.endSection();
                                                    providerInfo = null;
                                                    break;
                                                }
                                            }
                                        } else {
                                            throw new PackageManager.NameNotFoundException("Found content provider " + str4 + ", but package was not " + vcVar.b);
                                        }
                                    } else {
                                        throw new PackageManager.NameNotFoundException("No package found for authority: " + str4);
                                    }
                                }
                                if (providerInfo != null) {
                                    String str5 = providerInfo.authority;
                                    wr.l("FontProvider.query");
                                    ArrayList arrayList5 = new ArrayList();
                                    Uri build = new Uri.Builder().scheme(str3).authority(str5).build();
                                    Uri build2 = new Uri.Builder().scheme(str3).authority(str5).appendPath("file").build();
                                    ContentProviderClient acquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(build);
                                    try {
                                        strArr = new String[]{"_id", "file_id", "font_ttc_index", "font_variation_settings", "font_weight", "font_italic", "result_code"};
                                        wr.l("ContentQueryWrapper.query");
                                        strArr2 = new String[]{vcVar.c};
                                    } catch (Throwable th) {
                                        th = th;
                                        cursor = null;
                                    }
                                    try {
                                        if (acquireUnstableContentProviderClient != null) {
                                            try {
                                                cursor = acquireUnstableContentProviderClient.query(build, strArr, "query = ?", strArr2, null, null);
                                            } catch (RemoteException e) {
                                                Log.w("FontsProvider", "Unable to query the content provider", e);
                                            }
                                            if (cursor == null && cursor.getCount() > 0) {
                                                int columnIndex = cursor.getColumnIndex("result_code");
                                                arrayList5 = new ArrayList();
                                                int columnIndex2 = cursor.getColumnIndex("_id");
                                                int columnIndex3 = cursor.getColumnIndex("file_id");
                                                int columnIndex4 = cursor.getColumnIndex("font_ttc_index");
                                                int columnIndex5 = cursor.getColumnIndex("font_weight");
                                                str2 = str3;
                                                int columnIndex6 = cursor.getColumnIndex("font_italic");
                                                while (cursor.moveToNext()) {
                                                    if (columnIndex != -1) {
                                                        i2 = cursor.getInt(columnIndex);
                                                    } else {
                                                        i2 = 0;
                                                    }
                                                    if (columnIndex4 != -1) {
                                                        i3 = cursor.getInt(columnIndex4);
                                                    } else {
                                                        i3 = 0;
                                                    }
                                                    if (columnIndex3 == -1) {
                                                        i4 = columnIndex;
                                                        withAppendedId = ContentUris.withAppendedId(build, cursor.getLong(columnIndex2));
                                                    } else {
                                                        i4 = columnIndex;
                                                        withAppendedId = ContentUris.withAppendedId(build2, cursor.getLong(columnIndex3));
                                                    }
                                                    Uri uri = withAppendedId;
                                                    if (columnIndex5 != -1) {
                                                        i5 = cursor.getInt(columnIndex5);
                                                    } else {
                                                        i5 = 400;
                                                    }
                                                    int i10 = i5;
                                                    if (columnIndex6 != -1 && cursor.getInt(columnIndex6) == 1) {
                                                        z2 = true;
                                                    } else {
                                                        z2 = false;
                                                    }
                                                    arrayList5.add(new vh(uri, i3, i10, z2, i2));
                                                    columnIndex = i4;
                                                }
                                            } else {
                                                str2 = str3;
                                            }
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            wl.y(acquireUnstableContentProviderClient);
                                            vh[] vhVarArr = (vh[]) arrayList5.toArray(new vh[0]);
                                            Trace.endSection();
                                            arrayList2.add(vhVarArr);
                                            i7++;
                                            i6 = 0;
                                            str3 = str2;
                                        }
                                        if (cursor == null) {
                                        }
                                        str2 = str3;
                                        if (cursor != null) {
                                        }
                                        wl.y(acquireUnstableContentProviderClient);
                                        vh[] vhVarArr2 = (vh[]) arrayList5.toArray(new vh[0]);
                                        Trace.endSection();
                                        arrayList2.add(vhVarArr2);
                                        i7++;
                                        i6 = 0;
                                        str3 = str2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        wl.y(acquireUnstableContentProviderClient);
                                        throw th;
                                    }
                                    cursor = null;
                                } else {
                                    ?? singletonList = Collections.singletonList(null);
                                    Trace.endSection();
                                    z = true;
                                    arrayList = singletonList;
                                    break;
                                }
                            } else {
                                Trace.endSection();
                                z = false;
                                arrayList = arrayList2;
                                break;
                            }
                        }
                    } finally {
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    kprVar = new kpr(-1, (byte[]) null);
                }
            }
            return kprVar;
            typeface = null;
            Trace.endSection();
            if (typeface == null) {
                a.b(str, typeface);
                kprVar = new kpr(typeface);
            } else {
                kprVar = new kpr(-3, (byte[]) null);
            }
            return kprVar;
            typeface = null;
            Trace.endSection();
            if (typeface == null) {
            }
            return kprVar;
        } finally {
        }
    }
}
