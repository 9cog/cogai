package defpackage;
/* compiled from: PG */
/* renamed from: hej  reason: default package */
/* loaded from: classes.dex */
public enum hej {
    SYSTEMUI("systemui"),
    TEXTCLASSIFIER("textclassifier"),
    AICORE("aicore"),
    DEVICE_PERSONALIZATION_SERVICES("device_personalization_services");
    
    public final String e;

    hej(String str) {
        this.e = str;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.e;
    }
}
