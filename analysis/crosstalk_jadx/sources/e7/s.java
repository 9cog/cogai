package e7;

import android.os.Build;
import android.os.Bundle;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLCredentialContract;
import f7.k;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class s {

    /* renamed from: a  reason: collision with root package name */
    public final f7.k f8522a;

    /* renamed from: b  reason: collision with root package name */
    private f f8523b;

    /* renamed from: c  reason: collision with root package name */
    final k.c f8524c;

    /* loaded from: classes.dex */
    class a implements k.c {
        a() {
        }

        @Override // f7.k.c
        public void onMethodCall(f7.j jVar, k.d dVar) {
            Bundle bundle;
            if (s.this.f8523b == null) {
                return;
            }
            String str = jVar.f8863a;
            Object obj = jVar.f8864b;
            r6.b.f("TextInputChannel", "Received '" + str + "' message.");
            str.hashCode();
            char c10 = 65535;
            switch (str.hashCode()) {
                case -1779068172:
                    if (str.equals("TextInput.setPlatformViewClient")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -1015421462:
                    if (str.equals("TextInput.setEditingState")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -37561188:
                    if (str.equals("TextInput.setClient")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 270476819:
                    if (str.equals("TextInput.hide")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 270803918:
                    if (str.equals("TextInput.show")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 649192816:
                    if (str.equals("TextInput.sendAppPrivateCommand")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 1204752139:
                    if (str.equals("TextInput.setEditableSizeAndTransform")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 1727570905:
                    if (str.equals("TextInput.finishAutofillContext")) {
                        c10 = 7;
                        break;
                    }
                    break;
                case 1904427655:
                    if (str.equals("TextInput.clearClient")) {
                        c10 = '\b';
                        break;
                    }
                    break;
                case 2113369584:
                    if (str.equals("TextInput.requestAutofill")) {
                        c10 = '\t';
                        break;
                    }
                    break;
            }
            try {
                switch (c10) {
                    case 0:
                        JSONObject jSONObject = (JSONObject) obj;
                        s.this.f8523b.c(jSONObject.getInt("platformViewId"), jSONObject.optBoolean("usesVirtualDisplay", false));
                        dVar.success(null);
                        return;
                    case 1:
                        s.this.f8523b.i(e.a((JSONObject) obj));
                        dVar.success(null);
                        return;
                    case 2:
                        try {
                            JSONArray jSONArray = (JSONArray) obj;
                            s.this.f8523b.h(jSONArray.getInt(0), b.a(jSONArray.getJSONObject(1)));
                            dVar.success(null);
                            return;
                        } catch (NoSuchFieldException e10) {
                            e = e10;
                            dVar.error("error", e.getMessage(), null);
                            return;
                        }
                    case 3:
                        s.this.f8523b.j();
                        break;
                    case 4:
                        s.this.f8523b.a();
                        break;
                    case 5:
                        JSONObject jSONObject2 = (JSONObject) obj;
                        String string = jSONObject2.getString("action");
                        String string2 = jSONObject2.getString("data");
                        if (string2 == null || string2.isEmpty()) {
                            bundle = null;
                        } else {
                            bundle = new Bundle();
                            bundle.putString("data", string2);
                        }
                        s.this.f8523b.b(string, bundle);
                        dVar.success(null);
                        return;
                    case 6:
                        JSONObject jSONObject3 = (JSONObject) obj;
                        double d10 = jSONObject3.getDouble("width");
                        double d11 = jSONObject3.getDouble("height");
                        JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                        double[] dArr = new double[16];
                        for (int i10 = 0; i10 < 16; i10++) {
                            dArr[i10] = jSONArray2.getDouble(i10);
                        }
                        s.this.f8523b.d(d10, d11, dArr);
                        dVar.success(null);
                        return;
                    case 7:
                        s.this.f8523b.f(((Boolean) obj).booleanValue());
                        break;
                    case '\b':
                        s.this.f8523b.g();
                        break;
                    case '\t':
                        s.this.f8523b.e();
                        break;
                    default:
                        dVar.notImplemented();
                        return;
                }
                dVar.success(null);
            } catch (JSONException e11) {
                e = e11;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f8526a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f8527b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f8528c;

        /* renamed from: d  reason: collision with root package name */
        public final boolean f8529d;

        /* renamed from: e  reason: collision with root package name */
        public final boolean f8530e;

        /* renamed from: f  reason: collision with root package name */
        public final d f8531f;

        /* renamed from: g  reason: collision with root package name */
        public final c f8532g;

        /* renamed from: h  reason: collision with root package name */
        public final Integer f8533h;

        /* renamed from: i  reason: collision with root package name */
        public final String f8534i;

        /* renamed from: j  reason: collision with root package name */
        public final a f8535j;

        /* renamed from: k  reason: collision with root package name */
        public final String[] f8536k;

        /* renamed from: l  reason: collision with root package name */
        public final b[] f8537l;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a  reason: collision with root package name */
            public final String f8538a;

            /* renamed from: b  reason: collision with root package name */
            public final String[] f8539b;

            /* renamed from: c  reason: collision with root package name */
            public final e f8540c;

            /* renamed from: d  reason: collision with root package name */
            public final String f8541d;

            public a(String str, String[] strArr, String str2, e eVar) {
                this.f8538a = str;
                this.f8539b = strArr;
                this.f8541d = str2;
                this.f8540c = eVar;
            }

            public static a a(JSONObject jSONObject) {
                String string = jSONObject.getString("uniqueIdentifier");
                JSONArray jSONArray = jSONObject.getJSONArray("hints");
                String string2 = jSONObject.isNull("hintText") ? null : jSONObject.getString("hintText");
                JSONObject jSONObject2 = jSONObject.getJSONObject("editingValue");
                String[] strArr = new String[jSONArray.length()];
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    strArr[i10] = b(jSONArray.getString(i10));
                }
                return new a(string, strArr, string2, e.a(jSONObject2));
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:45:0x00a3, code lost:
                if (r16.equals("familyName") == false) goto L7;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            private static String b(String str) {
                char c10 = 26;
                if (Build.VERSION.SDK_INT < 26) {
                    return str;
                }
                str.hashCode();
                switch (str.hashCode()) {
                    case -2058889126:
                        if (str.equals("birthdayYear")) {
                            c10 = 0;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1917283616:
                        if (str.equals("oneTimeCode")) {
                            c10 = 1;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1844815832:
                        if (str.equals("creditCardExpirationMonth")) {
                            c10 = 2;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1825589953:
                        if (str.equals("telephoneNumberNational")) {
                            c10 = 3;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1821235109:
                        if (str.equals("newPassword")) {
                            c10 = 4;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1757573738:
                        if (str.equals("creditCardSecurityCode")) {
                            c10 = 5;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1682373820:
                        if (str.equals("creditCardExpirationDay")) {
                            c10 = 6;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1658955742:
                        if (str.equals("fullStreetAddress")) {
                            c10 = 7;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1567118045:
                        if (str.equals("telephoneNumberDevice")) {
                            c10 = '\b';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1476752575:
                        if (str.equals("countryName")) {
                            c10 = '\t';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1413737489:
                        if (str.equals("middleInitial")) {
                            c10 = '\n';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1377792129:
                        if (str.equals("addressCity")) {
                            c10 = 11;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1249512767:
                        if (str.equals("gender")) {
                            c10 = '\f';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1186060294:
                        if (str.equals("postalAddressExtendedPostalCode")) {
                            c10 = '\r';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -1151034798:
                        if (str.equals("creditCardNumber")) {
                            c10 = 14;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -835992323:
                        if (str.equals("namePrefix")) {
                            c10 = 15;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -818219584:
                        if (str.equals("middleName")) {
                            c10 = 16;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -747304516:
                        if (str.equals("nameSuffix")) {
                            c10 = 17;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -613980922:
                        if (str.equals("creditCardExpirationDate")) {
                            c10 = 18;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -613352043:
                        if (str.equals("creditCardExpirationYear")) {
                            c10 = 19;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -549230602:
                        if (str.equals("telephoneNumberCountryCode")) {
                            c10 = 20;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case -265713450:
                        if (str.equals(URLCredentialContract.FeedEntry.COLUMN_NAME_USERNAME)) {
                            c10 = 21;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 3373707:
                        if (str.equals("name")) {
                            c10 = 22;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 96619420:
                        if (str.equals("email")) {
                            c10 = 23;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 253202685:
                        if (str.equals("addressState")) {
                            c10 = 24;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 588174851:
                        if (str.equals("birthdayMonth")) {
                            c10 = 25;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 798554127:
                        break;
                    case 892233837:
                        if (str.equals("telephoneNumber")) {
                            c10 = 27;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 991032982:
                        if (str.equals("newUsername")) {
                            c10 = 28;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1069376125:
                        if (str.equals("birthday")) {
                            c10 = 29;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1216985755:
                        if (str.equals(URLCredentialContract.FeedEntry.COLUMN_NAME_PASSWORD)) {
                            c10 = 30;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1469046696:
                        if (str.equals("givenName")) {
                            c10 = 31;
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1662667945:
                        if (str.equals("postalAddress")) {
                            c10 = ' ';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 1921869058:
                        if (str.equals("postalAddressExtended")) {
                            c10 = '!';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 2011152728:
                        if (str.equals("postalCode")) {
                            c10 = '\"';
                            break;
                        }
                        c10 = 65535;
                        break;
                    case 2011773919:
                        if (str.equals("birthdayDay")) {
                            c10 = '#';
                            break;
                        }
                        c10 = 65535;
                        break;
                    default:
                        c10 = 65535;
                        break;
                }
                switch (c10) {
                    case 0:
                        return "birthDateYear";
                    case 1:
                        return "smsOTPCode";
                    case 2:
                        return "creditCardExpirationMonth";
                    case 3:
                        return "phoneNational";
                    case 4:
                        return "newPassword";
                    case 5:
                        return "creditCardSecurityCode";
                    case 6:
                        return "creditCardExpirationDay";
                    case 7:
                        return "streetAddress";
                    case '\b':
                        return "phoneNumberDevice";
                    case '\t':
                        return "addressCountry";
                    case '\n':
                        return "personMiddleInitial";
                    case 11:
                        return "addressLocality";
                    case '\f':
                        return "gender";
                    case '\r':
                        return "extendedPostalCode";
                    case 14:
                        return "creditCardNumber";
                    case 15:
                        return "personNamePrefix";
                    case 16:
                        return "personMiddleName";
                    case 17:
                        return "personNameSuffix";
                    case 18:
                        return "creditCardExpirationDate";
                    case 19:
                        return "creditCardExpirationYear";
                    case 20:
                        return "phoneCountryCode";
                    case 21:
                        return URLCredentialContract.FeedEntry.COLUMN_NAME_USERNAME;
                    case 22:
                        return "personName";
                    case 23:
                        return "emailAddress";
                    case 24:
                        return "addressRegion";
                    case 25:
                        return "birthDateMonth";
                    case 26:
                        return "personFamilyName";
                    case 27:
                        return "phoneNumber";
                    case 28:
                        return "newUsername";
                    case 29:
                        return "birthDateFull";
                    case 30:
                        return URLCredentialContract.FeedEntry.COLUMN_NAME_PASSWORD;
                    case 31:
                        return "personGivenName";
                    case ' ':
                        return "postalAddress";
                    case '!':
                        return "extendedAddress";
                    case '\"':
                        return "postalCode";
                    case '#':
                        return "birthDateDay";
                    default:
                        return str;
                }
            }
        }

        public b(boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, d dVar, c cVar, Integer num, String str, a aVar, String[] strArr, b[] bVarArr) {
            this.f8526a = z9;
            this.f8527b = z10;
            this.f8528c = z11;
            this.f8529d = z12;
            this.f8530e = z13;
            this.f8531f = dVar;
            this.f8532g = cVar;
            this.f8533h = num;
            this.f8534i = str;
            this.f8535j = aVar;
            this.f8536k = strArr;
            this.f8537l = bVarArr;
        }

        public static b a(JSONObject jSONObject) {
            b[] bVarArr;
            String string = jSONObject.getString("inputAction");
            if (string != null) {
                if (jSONObject.isNull("fields")) {
                    bVarArr = null;
                } else {
                    JSONArray jSONArray = jSONObject.getJSONArray("fields");
                    int length = jSONArray.length();
                    b[] bVarArr2 = new b[length];
                    for (int i10 = 0; i10 < length; i10++) {
                        bVarArr2[i10] = a(jSONArray.getJSONObject(i10));
                    }
                    bVarArr = bVarArr2;
                }
                Integer b10 = b(string);
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray2 = jSONObject.isNull("contentCommitMimeTypes") ? null : jSONObject.getJSONArray("contentCommitMimeTypes");
                if (jSONArray2 != null) {
                    for (int i11 = 0; i11 < jSONArray2.length(); i11++) {
                        arrayList.add(jSONArray2.optString(i11));
                    }
                }
                return new b(jSONObject.optBoolean("obscureText"), jSONObject.optBoolean("autocorrect", true), jSONObject.optBoolean("enableSuggestions"), jSONObject.optBoolean("enableIMEPersonalizedLearning"), jSONObject.optBoolean("enableDeltaModel"), d.i(jSONObject.getString("textCapitalization")), c.a(jSONObject.getJSONObject("inputType")), b10, jSONObject.isNull("actionLabel") ? null : jSONObject.getString("actionLabel"), jSONObject.isNull("autofill") ? null : a.a(jSONObject.getJSONObject("autofill")), (String[]) arrayList.toArray(new String[arrayList.size()]), bVarArr);
            }
            throw new JSONException("Configuration JSON missing 'inputAction' property.");
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
            if (r12.equals("TextInputAction.done") == false) goto L3;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private static Integer b(String str) {
            str.hashCode();
            char c10 = 1;
            switch (str.hashCode()) {
                case -810971940:
                    if (str.equals("TextInputAction.unspecified")) {
                        c10 = 0;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -737377923:
                    break;
                case -737089298:
                    if (str.equals("TextInputAction.next")) {
                        c10 = 2;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -737080013:
                    if (str.equals("TextInputAction.none")) {
                        c10 = 3;
                        break;
                    }
                    c10 = 65535;
                    break;
                case -736940669:
                    if (str.equals("TextInputAction.send")) {
                        c10 = 4;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 469250275:
                    if (str.equals("TextInputAction.search")) {
                        c10 = 5;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1241689507:
                    if (str.equals("TextInputAction.go")) {
                        c10 = 6;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 1539450297:
                    if (str.equals("TextInputAction.newline")) {
                        c10 = 7;
                        break;
                    }
                    c10 = 65535;
                    break;
                case 2110497650:
                    if (str.equals("TextInputAction.previous")) {
                        c10 = '\b';
                        break;
                    }
                    c10 = 65535;
                    break;
                default:
                    c10 = 65535;
                    break;
            }
            switch (c10) {
                case 0:
                    return 0;
                case 1:
                    return 6;
                case 2:
                    return 5;
                case 3:
                    return 1;
                case 4:
                    return 4;
                case 5:
                    return 3;
                case 6:
                    return 2;
                case 7:
                    return 1;
                case '\b':
                    return 7;
                default:
                    return 0;
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final g f8542a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f8543b;

        /* renamed from: c  reason: collision with root package name */
        public final boolean f8544c;

        public c(g gVar, boolean z9, boolean z10) {
            this.f8542a = gVar;
            this.f8543b = z9;
            this.f8544c = z10;
        }

        public static c a(JSONObject jSONObject) {
            return new c(g.i(jSONObject.getString("name")), jSONObject.optBoolean("signed", false), jSONObject.optBoolean("decimal", false));
        }
    }

    /* loaded from: classes.dex */
    public enum d {
        CHARACTERS("TextCapitalization.characters"),
        WORDS("TextCapitalization.words"),
        SENTENCES("TextCapitalization.sentences"),
        NONE("TextCapitalization.none");
        
        private final String encodedName;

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
            throw new NoSuchFieldException("No such TextCapitalization: " + str);
        }
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public final String f8545a;

        /* renamed from: b  reason: collision with root package name */
        public final int f8546b;

        /* renamed from: c  reason: collision with root package name */
        public final int f8547c;

        /* renamed from: d  reason: collision with root package name */
        public final int f8548d;

        /* renamed from: e  reason: collision with root package name */
        public final int f8549e;

        public e(String str, int i10, int i11, int i12, int i13) {
            if (!(i10 == -1 && i11 == -1) && (i10 < 0 || i11 < 0)) {
                throw new IndexOutOfBoundsException("invalid selection: (" + String.valueOf(i10) + ", " + String.valueOf(i11) + ")");
            } else if (!(i12 == -1 && i13 == -1) && (i12 < 0 || i12 > i13)) {
                throw new IndexOutOfBoundsException("invalid composing range: (" + String.valueOf(i12) + ", " + String.valueOf(i13) + ")");
            } else if (i13 > str.length()) {
                throw new IndexOutOfBoundsException("invalid composing start: " + String.valueOf(i12));
            } else if (i10 > str.length()) {
                throw new IndexOutOfBoundsException("invalid selection start: " + String.valueOf(i10));
            } else if (i11 > str.length()) {
                throw new IndexOutOfBoundsException("invalid selection end: " + String.valueOf(i11));
            } else {
                this.f8545a = str;
                this.f8546b = i10;
                this.f8547c = i11;
                this.f8548d = i12;
                this.f8549e = i13;
            }
        }

        public static e a(JSONObject jSONObject) {
            return new e(jSONObject.getString("text"), jSONObject.getInt("selectionBase"), jSONObject.getInt("selectionExtent"), jSONObject.getInt("composingBase"), jSONObject.getInt("composingExtent"));
        }

        public boolean b() {
            int i10 = this.f8548d;
            return i10 >= 0 && this.f8549e > i10;
        }

        public boolean c() {
            return this.f8546b >= 0;
        }
    }

    /* loaded from: classes.dex */
    public interface f {
        void a();

        void b(String str, Bundle bundle);

        void c(int i10, boolean z9);

        void d(double d10, double d11, double[] dArr);

        void e();

        void f(boolean z9);

        void g();

        void h(int i10, b bVar);

        void i(e eVar);

        void j();
    }

    /* loaded from: classes.dex */
    public enum g {
        TEXT("TextInputType.text"),
        DATETIME("TextInputType.datetime"),
        NAME("TextInputType.name"),
        POSTAL_ADDRESS("TextInputType.address"),
        NUMBER("TextInputType.number"),
        PHONE("TextInputType.phone"),
        MULTILINE("TextInputType.multiline"),
        EMAIL_ADDRESS("TextInputType.emailAddress"),
        URL("TextInputType.url"),
        VISIBLE_PASSWORD("TextInputType.visiblePassword"),
        NONE("TextInputType.none");
        
        private final String encodedName;

        g(String str) {
            this.encodedName = str;
        }

        static g i(String str) {
            g[] values;
            for (g gVar : values()) {
                if (gVar.encodedName.equals(str)) {
                    return gVar;
                }
            }
            throw new NoSuchFieldException("No such TextInputType: " + str);
        }
    }

    public s(t6.a aVar) {
        a aVar2 = new a();
        this.f8524c = aVar2;
        f7.k kVar = new f7.k(aVar, "flutter/textinput", f7.g.f8862a);
        this.f8522a = kVar;
        kVar.e(aVar2);
    }

    private static HashMap<Object, Object> c(ArrayList<io.flutter.plugin.editing.e> arrayList) {
        HashMap<Object, Object> hashMap = new HashMap<>();
        JSONArray jSONArray = new JSONArray();
        Iterator<io.flutter.plugin.editing.e> it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().b());
        }
        hashMap.put("deltas", jSONArray);
        return hashMap;
    }

    private static HashMap<Object, Object> d(String str, int i10, int i11, int i12, int i13) {
        HashMap<Object, Object> hashMap = new HashMap<>();
        hashMap.put("text", str);
        hashMap.put("selectionBase", Integer.valueOf(i10));
        hashMap.put("selectionExtent", Integer.valueOf(i11));
        hashMap.put("composingBase", Integer.valueOf(i12));
        hashMap.put("composingExtent", Integer.valueOf(i13));
        return hashMap;
    }

    public void b(int i10, Map<String, Object> map) {
        r6.b.f("TextInputChannel", "Sending 'commitContent' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.commitContent", map));
    }

    public void e(int i10) {
        r6.b.f("TextInputChannel", "Sending 'done' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.done"));
    }

    public void f(int i10) {
        r6.b.f("TextInputChannel", "Sending 'go' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.go"));
    }

    public void g(int i10) {
        r6.b.f("TextInputChannel", "Sending 'newline' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.newline"));
    }

    public void h(int i10) {
        r6.b.f("TextInputChannel", "Sending 'next' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.next"));
    }

    public void i(int i10, String str, Bundle bundle) {
        HashMap hashMap = new HashMap();
        hashMap.put("action", str);
        if (bundle != null) {
            HashMap hashMap2 = new HashMap();
            for (String str2 : bundle.keySet()) {
                Object obj = bundle.get(str2);
                if (obj instanceof byte[]) {
                    hashMap2.put(str2, bundle.getByteArray(str2));
                } else if (obj instanceof Byte) {
                    hashMap2.put(str2, Byte.valueOf(bundle.getByte(str2)));
                } else if (obj instanceof char[]) {
                    hashMap2.put(str2, bundle.getCharArray(str2));
                } else if (obj instanceof Character) {
                    hashMap2.put(str2, Character.valueOf(bundle.getChar(str2)));
                } else if (obj instanceof CharSequence[]) {
                    hashMap2.put(str2, bundle.getCharSequenceArray(str2));
                } else if (obj instanceof CharSequence) {
                    hashMap2.put(str2, bundle.getCharSequence(str2));
                } else if (obj instanceof float[]) {
                    hashMap2.put(str2, bundle.getFloatArray(str2));
                } else if (obj instanceof Float) {
                    hashMap2.put(str2, Float.valueOf(bundle.getFloat(str2)));
                }
            }
            hashMap.put("data", hashMap2);
        }
        this.f8522a.c("TextInputClient.performPrivateCommand", Arrays.asList(Integer.valueOf(i10), hashMap));
    }

    public void j(int i10) {
        r6.b.f("TextInputChannel", "Sending 'previous' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.previous"));
    }

    public void k() {
        this.f8522a.c("TextInputClient.requestExistingInputState", null);
    }

    public void l(int i10) {
        r6.b.f("TextInputChannel", "Sending 'search' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.search"));
    }

    public void m(int i10) {
        r6.b.f("TextInputChannel", "Sending 'send' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.send"));
    }

    public void n(f fVar) {
        this.f8523b = fVar;
    }

    public void o(int i10) {
        r6.b.f("TextInputChannel", "Sending 'unspecified' message.");
        this.f8522a.c("TextInputClient.performAction", Arrays.asList(Integer.valueOf(i10), "TextInputAction.unspecified"));
    }

    public void p(int i10, String str, int i11, int i12, int i13, int i14) {
        r6.b.f("TextInputChannel", "Sending message to update editing state: \nText: " + str + "\nSelection start: " + i11 + "\nSelection end: " + i12 + "\nComposing start: " + i13 + "\nComposing end: " + i14);
        this.f8522a.c("TextInputClient.updateEditingState", Arrays.asList(Integer.valueOf(i10), d(str, i11, i12, i13, i14)));
    }

    public void q(int i10, ArrayList<io.flutter.plugin.editing.e> arrayList) {
        r6.b.f("TextInputChannel", "Sending message to update editing state with deltas: \nNumber of deltas: " + arrayList.size());
        this.f8522a.c("TextInputClient.updateEditingStateWithDeltas", Arrays.asList(Integer.valueOf(i10), c(arrayList)));
    }

    public void r(int i10, HashMap<String, e> hashMap) {
        r6.b.f("TextInputChannel", "Sending message to update editing state for " + String.valueOf(hashMap.size()) + " field(s).");
        HashMap hashMap2 = new HashMap();
        for (Map.Entry<String, e> entry : hashMap.entrySet()) {
            e value = entry.getValue();
            hashMap2.put(entry.getKey(), d(value.f8545a, value.f8546b, value.f8547c, -1, -1));
        }
        this.f8522a.c("TextInputClient.updateEditingStateWithTag", Arrays.asList(Integer.valueOf(i10), hashMap2));
    }
}
