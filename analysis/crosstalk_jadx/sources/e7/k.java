package e7;

import f7.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8438a;

    /* renamed from: b  reason: collision with root package name */
    private h f8439b;

    /* renamed from: c  reason: collision with root package name */
    final k.c f8440c;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:69:0x0143 A[Catch: JSONException -> 0x024c, TryCatch #11 {JSONException -> 0x024c, blocks: (B:6:0x002c, B:7:0x0030, B:56:0x00db, B:57:0x00e0, B:58:0x00eb, B:59:0x00f0, B:60:0x0109, B:61:0x0119, B:63:0x011d, B:67:0x0137, B:69:0x0143, B:65:0x0122, B:70:0x0150, B:71:0x015a, B:80:0x018c, B:81:0x0197, B:109:0x0218, B:114:0x0232, B:78:0x0183, B:79:0x0187, B:88:0x01bb, B:95:0x01d9, B:100:0x01f5, B:107:0x0212, B:112:0x022c, B:117:0x0246, B:9:0x0035, B:12:0x0040, B:15:0x004b, B:18:0x0057, B:21:0x0063, B:24:0x006e, B:27:0x0079, B:30:0x0083, B:33:0x008d, B:36:0x0097, B:39:0x00a1, B:42:0x00ab, B:45:0x00b6, B:48:0x00c1, B:51:0x00cc, B:97:0x01de), top: B:130:0x002c, inners: #1, #2, #5, #8 }] */
        @Override // f7.k.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onMethodCall(f7.j jVar, k.d dVar) {
            String message;
            String str;
            e i10;
            CharSequence g10;
            if (k.this.f8439b == null) {
                return;
            }
            String str2 = jVar.f8863a;
            Object obj = jVar.f8864b;
            r6.b.f("PlatformChannel", "Received '" + str2 + "' message.");
            char c10 = 65535;
            try {
                switch (str2.hashCode()) {
                    case -1501580720:
                        if (str2.equals("SystemNavigator.setFrameworkHandlesBack")) {
                            c10 = '\t';
                            break;
                        }
                        break;
                    case -931781241:
                        if (str2.equals("Share.invoke")) {
                            c10 = 14;
                            break;
                        }
                        break;
                    case -766342101:
                        if (str2.equals("SystemNavigator.pop")) {
                            c10 = '\n';
                            break;
                        }
                        break;
                    case -720677196:
                        if (str2.equals("Clipboard.setData")) {
                            c10 = '\f';
                            break;
                        }
                        break;
                    case -577225884:
                        if (str2.equals("SystemChrome.setSystemUIChangeListener")) {
                            c10 = 6;
                            break;
                        }
                        break;
                    case -548468504:
                        if (str2.equals("SystemChrome.setApplicationSwitcherDescription")) {
                            c10 = 3;
                            break;
                        }
                        break;
                    case -247230243:
                        if (str2.equals("HapticFeedback.vibrate")) {
                            c10 = 1;
                            break;
                        }
                        break;
                    case -215273374:
                        if (str2.equals("SystemSound.play")) {
                            c10 = 0;
                            break;
                        }
                        break;
                    case 241845679:
                        if (str2.equals("SystemChrome.restoreSystemUIOverlays")) {
                            c10 = 7;
                            break;
                        }
                        break;
                    case 875995648:
                        if (str2.equals("Clipboard.hasStrings")) {
                            c10 = '\r';
                            break;
                        }
                        break;
                    case 1128339786:
                        if (str2.equals("SystemChrome.setEnabledSystemUIMode")) {
                            c10 = 5;
                            break;
                        }
                        break;
                    case 1390477857:
                        if (str2.equals("SystemChrome.setSystemUIOverlayStyle")) {
                            c10 = '\b';
                            break;
                        }
                        break;
                    case 1514180520:
                        if (str2.equals("Clipboard.getData")) {
                            c10 = 11;
                            break;
                        }
                        break;
                    case 1674312266:
                        if (str2.equals("SystemChrome.setEnabledSystemUIOverlays")) {
                            c10 = 4;
                            break;
                        }
                        break;
                    case 2119655719:
                        if (str2.equals("SystemChrome.setPreferredOrientations")) {
                            c10 = 2;
                            break;
                        }
                        break;
                }
                switch (c10) {
                    case 0:
                        try {
                            k.this.f8439b.h(i.i((String) obj));
                            dVar.success(null);
                            return;
                        } catch (NoSuchFieldException e10) {
                            message = e10.getMessage();
                            dVar.error("error", message, null);
                            return;
                        }
                    case 1:
                        try {
                            k.this.f8439b.k(g.i((String) obj));
                            dVar.success(null);
                            return;
                        } catch (NoSuchFieldException e11) {
                            message = e11.getMessage();
                            dVar.error("error", message, null);
                            return;
                        }
                    case 2:
                        try {
                            k.this.f8439b.r(k.this.h((JSONArray) obj));
                            dVar.success(null);
                            return;
                        } catch (NoSuchFieldException | JSONException e12) {
                            message = e12.getMessage();
                            dVar.error("error", message, null);
                            return;
                        }
                    case 3:
                        try {
                            k.this.f8439b.n(k.this.g((JSONObject) obj));
                            dVar.success(null);
                            return;
                        } catch (JSONException e13) {
                            message = e13.getMessage();
                            dVar.error("error", message, null);
                            return;
                        }
                    case 4:
                        try {
                            k.this.f8439b.i(k.this.k((JSONArray) obj));
                            dVar.success(null);
                            return;
                        } catch (NoSuchFieldException | JSONException e14) {
                            message = e14.getMessage();
                            dVar.error("error", message, null);
                            return;
                        }
                    case 5:
                        try {
                            k.this.f8439b.o(k.this.j((String) obj));
                            dVar.success(null);
                            return;
                        } catch (NoSuchFieldException | JSONException e15) {
                            message = e15.getMessage();
                            dVar.error("error", message, null);
                            return;
                        }
                    case 6:
                        k.this.f8439b.p();
                        dVar.success(null);
                        return;
                    case 7:
                        k.this.f8439b.q();
                        dVar.success(null);
                        return;
                    case '\b':
                        try {
                            k.this.f8439b.j(k.this.i((JSONObject) obj));
                            dVar.success(null);
                            return;
                        } catch (NoSuchFieldException | JSONException e16) {
                            message = e16.getMessage();
                            dVar.error("error", message, null);
                            return;
                        }
                    case '\t':
                        k.this.f8439b.f(((Boolean) obj).booleanValue());
                        dVar.success(null);
                        return;
                    case '\n':
                        k.this.f8439b.a();
                        dVar.success(null);
                        return;
                    case 11:
                        String str3 = (String) obj;
                        if (str3 != null) {
                            try {
                                i10 = e.i(str3);
                            } catch (NoSuchFieldException unused) {
                                dVar.error("error", "No such clipboard content format: " + str, null);
                            }
                            g10 = k.this.f8439b.g(i10);
                            if (g10 != null) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("text", g10);
                                dVar.success(jSONObject);
                                return;
                            }
                            dVar.success(null);
                            return;
                        }
                        i10 = null;
                        g10 = k.this.f8439b.g(i10);
                        if (g10 != null) {
                        }
                        dVar.success(null);
                        return;
                    case '\f':
                        k.this.f8439b.l(((JSONObject) obj).getString("text"));
                        dVar.success(null);
                        return;
                    case '\r':
                        boolean s9 = k.this.f8439b.s();
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("value", s9);
                        dVar.success(jSONObject2);
                        return;
                    case 14:
                        k.this.f8439b.m((String) obj);
                        dVar.success(null);
                        return;
                    default:
                        dVar.notImplemented();
                        return;
                }
            } catch (JSONException e17) {
                dVar.error("error", "JSON error: " + e17.getMessage(), null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8442a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f8443b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f8444c;

        static {
            int[] iArr = new int[EnumC0113k.values().length];
            f8444c = iArr;
            try {
                iArr[EnumC0113k.LEAN_BACK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8444c[EnumC0113k.IMMERSIVE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8444c[EnumC0113k.IMMERSIVE_STICKY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8444c[EnumC0113k.EDGE_TO_EDGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[l.values().length];
            f8443b = iArr2;
            try {
                iArr2[l.TOP_OVERLAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8443b[l.BOTTOM_OVERLAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[f.values().length];
            f8442a = iArr3;
            try {
                iArr3[f.PORTRAIT_UP.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8442a[f.PORTRAIT_DOWN.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8442a[f.LANDSCAPE_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8442a[f.LANDSCAPE_RIGHT.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f8445a;

        /* renamed from: b  reason: collision with root package name */
        public final String f8446b;

        public c(int i10, String str) {
            this.f8445a = i10;
            this.f8446b = str;
        }
    }

    /* loaded from: classes.dex */
    public enum d {
        LIGHT("Brightness.light"),
        DARK("Brightness.dark");
        
        private String encodedName;

        d(String str) {
            this.encodedName = str;
        }

        static d i(String str) {
            d[] values;
            for (d dVar : values()) {
                if (dVar.encodedName.equals(str)) {
                    return dVar;
                }
            }
            throw new NoSuchFieldException("No such Brightness: " + str);
        }
    }

    /* loaded from: classes.dex */
    public enum e {
        PLAIN_TEXT("text/plain");
        
        private String encodedName;

        e(String str) {
            this.encodedName = str;
        }

        static e i(String str) {
            e[] values;
            for (e eVar : values()) {
                if (eVar.encodedName.equals(str)) {
                    return eVar;
                }
            }
            throw new NoSuchFieldException("No such ClipboardContentFormat: " + str);
        }
    }

    /* loaded from: classes.dex */
    public enum f {
        PORTRAIT_UP("DeviceOrientation.portraitUp"),
        PORTRAIT_DOWN("DeviceOrientation.portraitDown"),
        LANDSCAPE_LEFT("DeviceOrientation.landscapeLeft"),
        LANDSCAPE_RIGHT("DeviceOrientation.landscapeRight");
        
        private String encodedName;

        f(String str) {
            this.encodedName = str;
        }

        static f i(String str) {
            f[] values;
            for (f fVar : values()) {
                if (fVar.encodedName.equals(str)) {
                    return fVar;
                }
            }
            throw new NoSuchFieldException("No such DeviceOrientation: " + str);
        }
    }

    /* loaded from: classes.dex */
    public enum g {
        STANDARD(null),
        LIGHT_IMPACT("HapticFeedbackType.lightImpact"),
        MEDIUM_IMPACT("HapticFeedbackType.mediumImpact"),
        HEAVY_IMPACT("HapticFeedbackType.heavyImpact"),
        SELECTION_CLICK("HapticFeedbackType.selectionClick");
        
        private final String encodedName;

        g(String str) {
            this.encodedName = str;
        }

        static g i(String str) {
            g[] values;
            for (g gVar : values()) {
                String str2 = gVar.encodedName;
                if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                    return gVar;
                }
            }
            throw new NoSuchFieldException("No such HapticFeedbackType: " + str);
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        void a();

        void f(boolean z9);

        CharSequence g(e eVar);

        void h(i iVar);

        void i(List<l> list);

        void j(j jVar);

        void k(g gVar);

        void l(String str);

        void m(String str);

        void n(c cVar);

        void o(EnumC0113k enumC0113k);

        void p();

        void q();

        void r(int i10);

        boolean s();
    }

    /* loaded from: classes.dex */
    public enum i {
        CLICK("SystemSoundType.click"),
        ALERT("SystemSoundType.alert");
        
        private final String encodedName;

        i(String str) {
            this.encodedName = str;
        }

        static i i(String str) {
            i[] values;
            for (i iVar : values()) {
                if (iVar.encodedName.equals(str)) {
                    return iVar;
                }
            }
            throw new NoSuchFieldException("No such SoundType: " + str);
        }
    }

    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public final Integer f8447a;

        /* renamed from: b  reason: collision with root package name */
        public final d f8448b;

        /* renamed from: c  reason: collision with root package name */
        public final Boolean f8449c;

        /* renamed from: d  reason: collision with root package name */
        public final Integer f8450d;

        /* renamed from: e  reason: collision with root package name */
        public final d f8451e;

        /* renamed from: f  reason: collision with root package name */
        public final Integer f8452f;

        /* renamed from: g  reason: collision with root package name */
        public final Boolean f8453g;

        public j(Integer num, d dVar, Boolean bool, Integer num2, d dVar2, Integer num3, Boolean bool2) {
            this.f8447a = num;
            this.f8448b = dVar;
            this.f8449c = bool;
            this.f8450d = num2;
            this.f8451e = dVar2;
            this.f8452f = num3;
            this.f8453g = bool2;
        }
    }

    /* renamed from: e7.k$k  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0113k {
        LEAN_BACK("SystemUiMode.leanBack"),
        IMMERSIVE("SystemUiMode.immersive"),
        IMMERSIVE_STICKY("SystemUiMode.immersiveSticky"),
        EDGE_TO_EDGE("SystemUiMode.edgeToEdge");
        
        private String encodedName;

        EnumC0113k(String str) {
            this.encodedName = str;
        }

        static EnumC0113k i(String str) {
            EnumC0113k[] values;
            for (EnumC0113k enumC0113k : values()) {
                if (enumC0113k.encodedName.equals(str)) {
                    return enumC0113k;
                }
            }
            throw new NoSuchFieldException("No such SystemUiMode: " + str);
        }
    }

    /* loaded from: classes.dex */
    public enum l {
        TOP_OVERLAYS("SystemUiOverlay.top"),
        BOTTOM_OVERLAYS("SystemUiOverlay.bottom");
        
        private String encodedName;

        l(String str) {
            this.encodedName = str;
        }

        static l i(String str) {
            l[] values;
            for (l lVar : values()) {
                if (lVar.encodedName.equals(str)) {
                    return lVar;
                }
            }
            throw new NoSuchFieldException("No such SystemUiOverlay: " + str);
        }
    }

    public k(t6.a aVar) {
        a aVar2 = new a();
        this.f8440c = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/platform", f7.g.f8862a);
        this.f8438a = kVar;
        kVar.e(aVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c g(JSONObject jSONObject) {
        int i10 = jSONObject.getInt("primaryColor");
        if (i10 != 0) {
            i10 |= -16777216;
        }
        return new c(i10, jSONObject.getString("label"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0053 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int h(JSONArray jSONArray) {
        boolean z9 = false;
        boolean z10 = false;
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            int i11 = b.f8442a[f.i(jSONArray.getString(i10)).ordinal()];
            if (i11 == 1) {
                z9 |= true;
            } else if (i11 == 2) {
                z9 |= true;
            } else if (i11 == 3) {
                z9 |= true;
            } else if (i11 == 4) {
                z9 |= true;
            }
            if (!z10) {
                z10 = z9;
            }
        }
        if (z9) {
            switch (z9) {
                case true:
                    return 0;
                case true:
                case true:
                case true:
                case true:
                case true:
                case true:
                case true:
                    if (!z10) {
                        if (!z10) {
                            return !z10 ? 1 : 8;
                        }
                        return 9;
                    }
                    return 0;
                case true:
                    return 9;
                case true:
                    return 12;
                case true:
                    return 8;
                case true:
                    return 11;
                case true:
                    return 2;
                case true:
                    return 13;
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public j i(JSONObject jSONObject) {
        return new j(!jSONObject.isNull("statusBarColor") ? Integer.valueOf(jSONObject.getInt("statusBarColor")) : null, !jSONObject.isNull("statusBarIconBrightness") ? d.i(jSONObject.getString("statusBarIconBrightness")) : null, !jSONObject.isNull("systemStatusBarContrastEnforced") ? Boolean.valueOf(jSONObject.getBoolean("systemStatusBarContrastEnforced")) : null, !jSONObject.isNull("systemNavigationBarColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarColor")) : null, !jSONObject.isNull("systemNavigationBarIconBrightness") ? d.i(jSONObject.getString("systemNavigationBarIconBrightness")) : null, !jSONObject.isNull("systemNavigationBarDividerColor") ? Integer.valueOf(jSONObject.getInt("systemNavigationBarDividerColor")) : null, jSONObject.isNull("systemNavigationBarContrastEnforced") ? null : Boolean.valueOf(jSONObject.getBoolean("systemNavigationBarContrastEnforced")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public EnumC0113k j(String str) {
        int i10 = b.f8444c[EnumC0113k.i(str).ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? EnumC0113k.EDGE_TO_EDGE : EnumC0113k.EDGE_TO_EDGE : EnumC0113k.IMMERSIVE_STICKY : EnumC0113k.IMMERSIVE : EnumC0113k.LEAN_BACK;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<l> k(JSONArray jSONArray) {
        l lVar;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            int i11 = b.f8443b[l.i(jSONArray.getString(i10)).ordinal()];
            if (i11 == 1) {
                lVar = l.TOP_OVERLAYS;
            } else if (i11 == 2) {
                lVar = l.BOTTOM_OVERLAYS;
            }
            arrayList.add(lVar);
        }
        return arrayList;
    }

    public void l(h hVar) {
        this.f8439b = hVar;
    }

    public void m(boolean z9) {
        r6.b.f("PlatformChannel", "Sending 'systemUIChange' message.");
        this.f8438a.c("SystemChrome.systemUIChange", Arrays.asList(Boolean.valueOf(z9)));
    }
}
