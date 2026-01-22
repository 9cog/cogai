.class public final synthetic Lbtg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbtp;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
    .line 6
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Lbub;

    .line 2
    .line 3
    sget-object p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->a:Llph;

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    sget-object p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->a:Llph;

    .line 9
    .line 10
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 11
    .line 12
    .line 13
    move-result-object p0

    .line 14
    check-cast p0, Llpe;

    .line 15
    .line 16
    const-string v0, "com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService"

    .line 17
    .line 18
    const-string v1, "onStopProximityUpdates"

    .line 19
    .line 20
    const-string v2, "AiAiAttentionService.java"

    .line 21
    .line 22
    const/16 v3, 0xbe

    .line 23
    .line 24
    invoke-interface {p0, v0, v1, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    check-cast p0, Llpe;

    .line 29
    .line 30
    const-string v0, "Stop proximity updates."

    .line 31
    .line 32
    invoke-interface {p0, v0}, Llpe;->s(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1}, Lbjo;->a()Landroid/os/Parcel;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    const/4 v0, 0x2

    .line 40
    invoke-virtual {p1, v0, p0}, Lbjo;->d(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :catch_0
    move-exception p0

    .line 45
    move-object v6, p0

    .line 46
    sget-object p0, Lcom/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService;->a:Llph;

    .line 47
    .line 48
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const-string v3, "onStopProximityUpdates"

    .line 53
    .line 54
    const/16 v4, 0xc1

    .line 55
    .line 56
    const-string v1, "Failed to stop proximity detection."

    .line 57
    .line 58
    const-string v2, "com/google/android/apps/miphone/aiai/attention/service/AiAiAttentionService"

    .line 59
    .line 60
    const-string v5, "AiAiAttentionService.java"

    .line 61
    .line 62
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 63
    .line 64
    .line 65
    return-void
    .line 66
    .line 67
    .line 68
    .line 69
.end method
