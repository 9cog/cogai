.class public final synthetic Lcjw;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lclm;


# instance fields
.field public final synthetic a:Lckh;


# direct methods
.method public synthetic constructor <init>(Lckh;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcjw;->a:Lckh;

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
.method public final a(I)V
    .locals 7

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 2
    .line 3
    iget-object p0, p0, Lcjw;->a:Lckh;

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-eq p1, v0, :cond_1

    .line 7
    .line 8
    const/4 v0, 0x2

    .line 9
    if-eq p1, v0, :cond_0

    .line 10
    .line 11
    :try_start_0
    const-string p1, "CANCELLED"

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string p1, "FAILURE"

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const-string p1, "SUCCESS"

    .line 18
    .line 19
    :goto_0
    invoke-interface {p0, p1}, Lckh;->e(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :catch_0
    move-exception p0

    .line 24
    move-object v6, p0

    .line 25
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 26
    .line 27
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const-string v3, "createOptionalDownloadFinishedListener"

    .line 32
    .line 33
    const/16 v4, 0x22c

    .line 34
    .line 35
    const-string v1, "createOptionalDownloadFinishedListener(): error updating remote error listener."

    .line 36
    .line 37
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService"

    .line 38
    .line 39
    const-string v5, "CaptionsDownloadService.java"

    .line 40
    .line 41
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 42
    .line 43
    .line 44
    return-void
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
