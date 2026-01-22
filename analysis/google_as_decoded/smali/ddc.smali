.class final Lddc;
.super Landroid/content/BroadcastReceiver;
.source "PG"


# instance fields
.field final synthetic a:Lddf;


# direct methods
.method public constructor <init>(Lddf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lddc;->a:Lddf;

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
    .locals 4

    .line 1
    iget-object p0, p0, Lddc;->a:Lddf;

    .line 2
    .line 3
    iget-object p1, p0, Lddf;->d:Lcfb;

    .line 4
    .line 5
    invoke-interface {p1}, Lcfb;->a()Lcfd;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    invoke-virtual {p0, p1}, Lddf;->h(Lcfd;)Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_0

    .line 14
    .line 15
    sget-object p2, Lddf;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {p2}, Llns;->f()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p2

    .line 21
    check-cast p2, Llpe;

    .line 22
    .line 23
    const-string v0, "onDockStateChanged"

    .line 24
    .line 25
    const/16 v1, 0x1ef

    .line 26
    .line 27
    const-string v2, "com/google/android/apps/miphone/aiai/captions/trigger/impl/CaptionsTriggerImpl"

    .line 28
    .line 29
    const-string v3, "CaptionsTriggerImpl.java"

    .line 30
    .line 31
    invoke-interface {p2, v2, v0, v1, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    check-cast p2, Llpe;

    .line 36
    .line 37
    const-string v0, "onDockStateChanged(): Not docked in car - starting Captions"

    .line 38
    .line 39
    invoke-interface {p2, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, Lhgz;->at(Ljava/lang/Object;)V

    .line 43
    .line 44
    .line 45
    const/4 p2, 0x0

    .line 46
    invoke-virtual {p0, p2, p2, p1}, Lddf;->d(ZZLcfd;)V

    .line 47
    .line 48
    .line 49
    :cond_0
    return-void
    .line 50
.end method
