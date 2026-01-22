package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: gbe  reason: default package */
/* loaded from: classes.dex */
public enum gbe implements mob {
    SCENARIO_UNKNOWN(0),
    TEST_CONFIG(1),
    SCREEN_MESSAGES_ADDRESSES_TO_NAVIGATION(2),
    SCREEN_MESSAGES_URLS_TO_BROWSERS(3),
    SCREEN_AUTH_CODES_FROM_MESSAGES(4),
    SCREEN_RESEARCH_MUSIC(5),
    SCREEN_RESEARCH_PRODUCT(21),
    SCREEN_MESSAGES_TO_PHONE_NUMBER_FIELD(12),
    SCREEN_MESSAGES_TO_RESTAURANT(14),
    NOTIFICATION_AUTH_CODES(6),
    CLIPBOARD_TO_NAVIGATION(7),
    CLIPBOARD_TO_MUSIC(8),
    CLIPBOARD_TO_BROWSER(9),
    CLIPBOARD_TO_PHONE_NUMBER_FIELD(11),
    CLIPBOARD_TEXT_ENTITIES(10),
    CLIPBOARD_TO_EMAIL_FIELD(13),
    CLIPBOARD_TO_RESTAURANT(15),
    CHAT_SMART_REPLY(16),
    ENTITY_INFERENCES_TO_MUSIC(17),
    ENTITY_INFERENCES_TO_RESTAURANT(18),
    CHAT_GREETING(19),
    CHAT_SMART_ACTION(20),
    QUERY_SUGGEST_TO_SEARCH_FIELD(23),
    SCREENSHOT_MEMORY_SHOPPING_SUGGEST(24),
    SCREENSHOT_MEMORY_MUSIC_SUGGEST(25),
    SCREENSHOT_MEMORY_VIDEO_SUGGEST(26),
    SCREENSHOT_MEMORY_LOCATION_SUGGEST(27);
    
    public final int B;

    gbe(int i) {
        this.B = i;
    }

    public static gbe b(int i) {
        switch (i) {
            case 0:
                return SCENARIO_UNKNOWN;
            case 1:
                return TEST_CONFIG;
            case 2:
                return SCREEN_MESSAGES_ADDRESSES_TO_NAVIGATION;
            case 3:
                return SCREEN_MESSAGES_URLS_TO_BROWSERS;
            case 4:
                return SCREEN_AUTH_CODES_FROM_MESSAGES;
            case Barcode.PRODUCT /* 5 */:
                return SCREEN_RESEARCH_MUSIC;
            case Barcode.SMS /* 6 */:
                return NOTIFICATION_AUTH_CODES;
            case Barcode.TEXT /* 7 */:
                return CLIPBOARD_TO_NAVIGATION;
            case 8:
                return CLIPBOARD_TO_MUSIC;
            case Barcode.WIFI /* 9 */:
                return CLIPBOARD_TO_BROWSER;
            case Barcode.GEO /* 10 */:
                return CLIPBOARD_TEXT_ENTITIES;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return CLIPBOARD_TO_PHONE_NUMBER_FIELD;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return SCREEN_MESSAGES_TO_PHONE_NUMBER_FIELD;
            case Barcode.BOARDING_PASS /* 13 */:
                return CLIPBOARD_TO_EMAIL_FIELD;
            case 14:
                return SCREEN_MESSAGES_TO_RESTAURANT;
            case 15:
                return CLIPBOARD_TO_RESTAURANT;
            case 16:
                return CHAT_SMART_REPLY;
            case 17:
                return ENTITY_INFERENCES_TO_MUSIC;
            case 18:
                return ENTITY_INFERENCES_TO_RESTAURANT;
            case 19:
                return CHAT_GREETING;
            case 20:
                return CHAT_SMART_ACTION;
            case 21:
                return SCREEN_RESEARCH_PRODUCT;
            case 22:
            default:
                return null;
            case 23:
                return QUERY_SUGGEST_TO_SEARCH_FIELD;
            case 24:
                return SCREENSHOT_MEMORY_SHOPPING_SUGGEST;
            case 25:
                return SCREENSHOT_MEMORY_MUSIC_SUGGEST;
            case 26:
                return SCREENSHOT_MEMORY_VIDEO_SUGGEST;
            case 27:
                return SCREENSHOT_MEMORY_LOCATION_SUGGEST;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.B;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.B);
    }
}
