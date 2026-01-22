.class public final synthetic Lcff;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcfh;


# direct methods
.method public synthetic constructor <init>(Lcfh;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcff;->a:Lcfh;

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
.method public final run()V
    .locals 5

    .line 1
    iget-object p0, p0, Lcff;->a:Lcfh;

    .line 2
    .line 3
    iget-object v0, p0, Lcfh;->d:Lman;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lcfh;->a:Llph;

    .line 8
    .line 9
    invoke-virtual {v0}, Llns;->e()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Llpe;

    .line 14
    .line 15
    const-string v1, "cancelPolling"

    .line 16
    .line 17
    const/16 v2, 0x5a

    .line 18
    .line 19
    const-string v3, "com/google/android/apps/miphone/aiai/captions/audiosource/impl/AudioModeMonitorImpl"

    .line 20
    .line 21
    const-string v4, "AudioModeMonitorImpl.java"

    .line 22
    .line 23
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llpe;

    .line 28
    .line 29
    const-string v1, "AudioModeMonitorImpl: Cancelling polling"

    .line 30
    .line 31
    invoke-interface {v0, v1}, Llpe;->s(Ljava/lang/String;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcfh;->d:Lman;

    .line 35
    .line 36
    const/4 v1, 0x0

    .line 37
    invoke-interface {v0, v1}, Lman;->cancel(Z)Z

    .line 38
    .line 39
    .line 40
    const/4 v0, 0x0

    .line 41
    iput-object v0, p0, Lcfh;->d:Lman;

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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
