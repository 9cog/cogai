package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: myj  reason: default package */
/* loaded from: classes.dex */
public enum myj implements mob {
    QP_UNKNOWN(0),
    QP_STOP_ALARM(1),
    QP_SNOOZE_ALARM(2),
    QP_STOP_TIMER(3),
    QP_ANSWER_CALL(4),
    QP_DECLINE_CALL(5),
    QP_SILENCE_CALL(15),
    QP_SET_ALARM(6),
    QP_CANCEL_ALARM(7),
    QP_SET_LIGHT_ON_OFF(8),
    QP_SET_LIGHT_BRIGHTNESS(9),
    QP_SET_TIMER(10),
    QP_CANCEL_TIMER(11),
    QP_GET_TIME(12),
    QP_GET_WEATHER(13);
    
    public final int p;

    myj(int i) {
        this.p = i;
    }

    public static myj b(int i) {
        switch (i) {
            case 0:
                return QP_UNKNOWN;
            case 1:
                return QP_STOP_ALARM;
            case 2:
                return QP_SNOOZE_ALARM;
            case 3:
                return QP_STOP_TIMER;
            case 4:
                return QP_ANSWER_CALL;
            case Barcode.PRODUCT /* 5 */:
                return QP_DECLINE_CALL;
            case Barcode.SMS /* 6 */:
                return QP_SET_ALARM;
            case Barcode.TEXT /* 7 */:
                return QP_CANCEL_ALARM;
            case 8:
                return QP_SET_LIGHT_ON_OFF;
            case Barcode.WIFI /* 9 */:
                return QP_SET_LIGHT_BRIGHTNESS;
            case Barcode.GEO /* 10 */:
                return QP_SET_TIMER;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return QP_CANCEL_TIMER;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return QP_GET_TIME;
            case Barcode.BOARDING_PASS /* 13 */:
                return QP_GET_WEATHER;
            case 14:
            default:
                return null;
            case 15:
                return QP_SILENCE_CALL;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.p;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.p);
    }
}
