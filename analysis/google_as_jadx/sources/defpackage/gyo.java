package defpackage;
/* compiled from: PG */
/* renamed from: gyo  reason: default package */
/* loaded from: classes.dex */
public final class gyo implements dyw {
    public static final dyt a = new dyu(gyo.class, "message_state");
    public static final dyt b = new dyu(gyo.class, "running_message_state");
    public static final dyt c = new dyu(gyo.class, "latest_message_state");
    public static final dyt d = new dyu(gyo.class, "zero_state");
    public static final dyt e = new dyu(gyo.class, "all_message_state");
    public final gyn f;

    public gyo(gyn gynVar) {
        this.f = gynVar;
    }

    public static gyo a(bqq bqqVar) {
        return (gyo) bqqVar.c(bqqVar.a(), c);
    }

    public static gyo b(bqq bqqVar) {
        return (gyo) bqqVar.c(bqqVar.a(), a);
    }

    public static gyo c(bqq bqqVar) {
        return (gyo) bqqVar.c(bqqVar.a(), d);
    }
}
