package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum a implements q {
    Default("Default"),
    DisabledAction("DisabledAction"),
    KeepOnTop("KeepOnTop"),
    SilentAction("SilentAction"),
    SilentBackgroundAction("SilentBackgroundAction"),
    DismissAction("DismissAction"),
    InputField("InputField");
    
    static a[] valueList = (a[]) a.class.getEnumConstants();
    private final String safeName;

    a(String str) {
        this.safeName = str;
    }

    public static a i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'd')) {
            return p.a(str, length, 1, 'e') ? Default : p.a(str, length, 3, 'a') ? DisabledAction : DismissAction;
        } else if (p.a(str, length, 0, 's')) {
            return p.a(str, length, 6, 'a') ? SilentAction : SilentBackgroundAction;
        } else if (p.a(str, length, 0, 'k')) {
            return KeepOnTop;
        } else {
            if (p.a(str, length, 0, 'i')) {
                return InputField;
            }
            return null;
        }
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
