.class final Ldcd;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# instance fields
.field final synthetic a:Ldce;


# direct methods
.method public constructor <init>(Ldce;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ldcd;->a:Ldce;

    .line 2
    .line 3
    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 3

    .line 1
    const-string p1, "android.intent.extra.DOCK_STATE"

    .line 2
    .line 3
    const/4 v0, -0x1

    .line 4
    invoke-virtual {p2, p1, v0}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const/4 p2, 0x2

    .line 9
    if-ne p1, p2, :cond_0

    .line 10
    .line 11
    iget-object p0, p0, Ldcd;->a:Ldce;

    .line 12
    .line 13
    sget-object p1, Ldce;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Llpe;

    .line 20
    .line 21
    const-string p2, "onDockedInCarEvent"

    .line 22
    .line 23
    const/16 v0, 0xa5

    .line 24
    .line 25
    const-string v1, "com/google/android/apps/miphone/aiai/captions/teardown/impl/CaptionsTeardownImpl"

    .line 26
    .line 27
    const-string v2, "CaptionsTeardownImpl.java"

    .line 28
    .line 29
    invoke-interface {p1, v1, p2, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Llpe;

    .line 34
    .line 35
    const-string p2, "onDockedInCarEvent(): Docked in car, closing captions"

    .line 36
    .line 37
    invoke-interface {p1, p2}, Llpe;->s(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    invoke-virtual {p0}, Ldce;->e()V

    .line 41
    .line 42
    .line 43
    :cond_0
    return-void
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
.end method
