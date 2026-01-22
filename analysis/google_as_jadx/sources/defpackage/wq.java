package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import com.google.android.libraries.barhopper.Barcode;
import java.lang.reflect.Method;
import java.util.Objects;
/* compiled from: PG */
/* renamed from: wq  reason: default package */
/* loaded from: classes.dex */
public final class wq {
    public static CharSequence a(View view) {
        return view.getAccessibilityPaneTitle();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, float f) {
        try {
            view.setFrameContentVelocity(f);
        } catch (LinkageError unused) {
        }
    }

    public static final ace f(Class cls) {
        ogo.e(cls, "modelClass");
        try {
            Object newInstance = cls.getDeclaredConstructor(null).newInstance(null);
            ogo.d(newInstance, "{\n            modelClass…).newInstance()\n        }");
            return (ace) newInstance;
        } catch (IllegalAccessException e) {
            Objects.toString(cls);
            throw new RuntimeException("Cannot create an instance of ".concat(String.valueOf(cls)), e);
        } catch (InstantiationException e2) {
            Objects.toString(cls);
            throw new RuntimeException("Cannot create an instance of ".concat(String.valueOf(cls)), e2);
        } catch (NoSuchMethodException e3) {
            Objects.toString(cls);
            throw new RuntimeException("Cannot create an instance of ".concat(String.valueOf(cls)), e3);
        }
    }

    public static final Method g() {
        return (Method) ajx.c.a();
    }

    public static final Method h() {
        return (Method) ajx.b.a();
    }

    public static final ajo i(Context context) {
        ogo.e(context, "context");
        return new ajo(context);
    }

    public static final void j(ajs ajsVar, Object[] objArr) {
        long j;
        if (objArr != null) {
            int i = 0;
            while (i < objArr.length) {
                Object obj = objArr[i];
                i++;
                if (obj == null) {
                    ajsVar.f(i);
                } else if (obj instanceof byte[]) {
                    ajsVar.c(i, (byte[]) obj);
                } else if (obj instanceof Float) {
                    ajsVar.d(i, ((Number) obj).floatValue());
                } else if (obj instanceof Double) {
                    ajsVar.d(i, ((Number) obj).doubleValue());
                } else if (obj instanceof Long) {
                    ajsVar.e(i, ((Number) obj).longValue());
                } else if (obj instanceof Integer) {
                    ajsVar.e(i, ((Number) obj).intValue());
                } else if (obj instanceof Short) {
                    ajsVar.e(i, ((Number) obj).shortValue());
                } else if (obj instanceof Byte) {
                    ajsVar.e(i, ((Number) obj).byteValue());
                } else if (obj instanceof String) {
                    ajsVar.g(i, (String) obj);
                } else if (obj instanceof Boolean) {
                    if (true != ((Boolean) obj).booleanValue()) {
                        j = 0;
                    } else {
                        j = 1;
                    }
                    ajsVar.e(i, j);
                } else {
                    throw new IllegalArgumentException("Cannot bind " + obj + " at index " + i + " Supported types: Null, ByteArray, Float, Double, Long, Int, Short, Byte, String");
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final msi k(String str) {
        char c;
        switch (str.hashCode()) {
            case -2101779112:
                if (str.equals("text_reply")) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case -2011425818:
                if (str.equals("webref_consumer_good")) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case -2006664855:
                if (str.equals("webref_work_of_art")) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case -1814411494:
                if (str.equals("webref_event")) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case -1772467395:
                if (str.equals("restaurant")) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case -1337382092:
                if (str.equals("webref_entity_other")) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case -1271823248:
                if (str.equals("flight")) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case -1232009037:
                if (str.equals("webref_organization")) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case -1214348328:
                if (str.equals("ner_entity_other")) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case -1159567795:
                if (str.equals("restaurant_name")) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -1159365892:
                if (str.equals("restaurant_type")) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case -1147692044:
                if (str.equals("address")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -991716523:
                if (str.equals("person")) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -686110273:
                if (str.equals("athlete")) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -286998682:
                if (str.equals("consumer_good")) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case -112568619:
                if (str.equals("webref_person")) {
                    c = 27;
                    break;
                }
                c = 65535;
                break;
            case 96867:
                if (str.equals("art")) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case 116079:
                if (str.equals("url")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 3076014:
                if (str.equals("date")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 3556653:
                if (str.equals("text")) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 96619420:
                if (str.equals("email")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 96891546:
                if (str.equals("event")) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case 104079552:
                if (str.equals("money")) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 106642798:
                if (str.equals("phone")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 109770977:
                if (str.equals("store")) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case 282135325:
                if (str.equals("sports_team")) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 447049878:
                if (str.equals("dictionary")) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 653622069:
                if (str.equals("webref_location")) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case 843889169:
                if (str.equals("musician")) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1139818224:
                if (str.equals("indoor_lodging")) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 1178922291:
                if (str.equals("organization")) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 1344556884:
                if (str.equals("authentication_code")) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 1793702779:
                if (str.equals("datetime")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 1901043637:
                if (str.equals("location")) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                return msi.ADDRESS;
            case 1:
                return msi.EMAIL;
            case 2:
                return msi.PHONE;
            case 3:
                return msi.URL;
            case 4:
                return msi.DATE;
            case Barcode.PRODUCT /* 5 */:
                return msi.DATE_TIME;
            case Barcode.SMS /* 6 */:
                return msi.FLIGHT_NUMBER;
            case Barcode.TEXT /* 7 */:
                return msi.DICTIONARY;
            case '\b':
                return msi.MONEY;
            case Barcode.WIFI /* 9 */:
                return msi.MUSICIAN;
            case Barcode.GEO /* 10 */:
                return msi.ATHLETE;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return msi.SPORTS_TEAM;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return msi.RESTAURANT;
            case Barcode.BOARDING_PASS /* 13 */:
                return msi.RESTAURANT_NAME;
            case 14:
                return msi.RESTAURANT_TYPE;
            case 15:
                return msi.INDOOR_LODGING;
            case 16:
                return msi.STORE;
            case 17:
                return msi.AUTH_CODE;
            case 18:
                return msi.TEXT;
            case 19:
                return msi.TEXT_REPLY;
            case 20:
                return msi.ART;
            case 21:
                return msi.CONSUMER_GOOD;
            case 22:
                return msi.EVENT;
            case 23:
                return msi.LOCATION;
            case 24:
                return msi.ORGANIZATION;
            case 25:
                return msi.PERSON;
            case 26:
                return msi.NER_ENTITY_OTHER;
            case 27:
                return msi.WEBREF_PERSON;
            case 28:
                return msi.WEBREF_LOCATION;
            case 29:
                return msi.WEBREF_EVENT;
            case 30:
                return msi.WEBREF_WORK_OF_ART;
            case 31:
                return msi.WEBREF_ORGANIZATION;
            case ' ':
                return msi.WEBREF_CONSUMER_GOOD;
            case '!':
                return msi.WEBREF_ENTITY_OTHER;
            default:
                return msi.SUGGESTION_UNKNOWN;
        }
    }

    public static final fnk l(mns mnsVar) {
        return new fnk((fnq) mnsVar.m());
    }

    public static /* synthetic */ int m(double d) {
        long doubleToLongBits = Double.doubleToLongBits(d);
        return (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
    }

    public static final bkq n(String str) {
        ogo.e(str, "key");
        bkq bkqVar = (bkq) bkq.a.get(str);
        if (bkqVar == null) {
            return null;
        }
        return bkqVar;
    }

    public static boolean o(CharSequence charSequence) {
        if (charSequence != null && charSequence.length() != 0) {
            return false;
        }
        return true;
    }

    public static final ajx p(ndp ndpVar, SQLiteDatabase sQLiteDatabase) {
        ogo.e(ndpVar, "refHolder");
        ogo.e(sQLiteDatabase, "sqLiteDatabase");
        Object obj = ndpVar.a;
        if (obj != null) {
            ogo.e(sQLiteDatabase, "sqLiteDatabase");
            ajx ajxVar = (ajx) obj;
            if (ogo.i(ajxVar.d, sQLiteDatabase)) {
                return ajxVar;
            }
        }
        ajx ajxVar2 = new ajx(sQLiteDatabase);
        ndpVar.a = ajxVar2;
        return ajxVar2;
    }
}
