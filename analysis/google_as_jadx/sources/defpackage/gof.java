package defpackage;
/* compiled from: PG */
/* renamed from: gof  reason: default package */
/* loaded from: classes.dex */
public enum gof implements mob {
    ANNOTATION_UNSPECIFIED(0),
    ADDRESS_ANNOTATION(1),
    DATE_TIME_ANNOTATION(2),
    WEBREF_ANNOTATION(3),
    EMAIL_ANNOTATION(4),
    PHONE_ANNOTATION(5),
    WEB_URL_ANNOTATION(6),
    FLIGHT_NUMBER_ANNOTATION(7),
    TEXT_ANNOTATION(8),
    IMAGE_ANNOTATION(9),
    DICTIONARY_ANNOTATION(10),
    DATE_ANNOTATION(12),
    CONVERT_ANNOTATION(13),
    TRANSLATE_ANNOTATION(14);
    
    public final int o;

    gof(int i) {
        this.o = i;
    }

    @Override // defpackage.mob
    public final int a() {
        return this.o;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.o);
    }
}
