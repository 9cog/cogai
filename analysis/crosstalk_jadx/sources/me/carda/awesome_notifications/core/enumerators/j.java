package me.carda.awesome_notifications.core.enumerators;
/* loaded from: classes.dex */
public enum j implements q {
    Default("Default"),
    BigPicture("BigPicture"),
    BigText("BigText"),
    Inbox("Inbox"),
    ProgressBar("ProgressBar"),
    Messaging("Messaging"),
    MessagingGroup("MessagingGroup"),
    MediaPlayer("MediaPlayer");
    
    static j[] valueList = (j[]) j.class.getEnumConstants();
    private final String safeName;

    j(String str) {
        this.safeName = str;
    }

    public static j i(String str) {
        int length;
        if (str == null || (length = str.length()) == 0) {
            return null;
        }
        if (p.a(str, length, 0, 'd')) {
            return Default;
        }
        if (p.a(str, length, 0, 'b')) {
            return p.a(str, length, 3, 'p') ? BigPicture : BigText;
        } else if (p.a(str, length, 0, 'm')) {
            return p.a(str, length, 2, 'd') ? MediaPlayer : p.a(str, length, 9, 'g') ? MessagingGroup : Messaging;
        } else if (p.a(str, length, 0, 'i')) {
            return Inbox;
        } else {
            if (p.a(str, length, 0, 'p')) {
                return ProgressBar;
            }
            return null;
        }
    }

    @Override // me.carda.awesome_notifications.core.enumerators.q
    public String g() {
        return this.safeName;
    }
}
