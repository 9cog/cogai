.class final Lckb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lckr;


# direct methods
.method public constructor <init>(Lckr;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lckb;->a:Lckr;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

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
.method public final a(Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    :try_start_0
    iget-object p0, p0, Lckb;->a:Lckr;

    .line 2
    .line 3
    invoke-virtual {p0}, Lbjo;->a()Landroid/os/Parcel;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    const/4 v0, 0x2

    .line 8
    invoke-virtual {p0, v0, p1}, Lbjo;->z(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :catch_0
    move-exception p0

    .line 13
    move-object v6, p0

    .line 14
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    const-string v3, "onFailure"

    .line 21
    .line 22
    const/16 v4, 0x117

    .line 23
    .line 24
    const-string v1, "Failed to trigger onDownloadSizeResult failure callback"

    .line 25
    .line 26
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$2$1"

    .line 27
    .line 28
    const-string v5, "CaptionsDownloadService.java"

    .line 29
    .line 30
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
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

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Ljava/lang/Long;

    .line 2
    .line 3
    :try_start_0
    iget-object p0, p0, Lckb;->a:Lckr;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0}, Lbjo;->a()Landroid/os/Parcel;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 14
    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p0, v0, p1}, Lbjo;->z(ILandroid/os/Parcel;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catch_0
    move-exception p0

    .line 22
    move-object v6, p0

    .line 23
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService;->a:Llph;

    .line 24
    .line 25
    invoke-virtual {p0}, Llns;->g()Lloq;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const-string v3, "onSuccess"

    .line 30
    .line 31
    const/16 v4, 0x10d

    .line 32
    .line 33
    const-string v1, "Failed to trigger onDownloadSizeResult success callback"

    .line 34
    .line 35
    const-string v2, "com/google/android/apps/miphone/aiai/captions/downloadservice/CaptionsDownloadService$2$1"

    .line 36
    .line 37
    const-string v5, "CaptionsDownloadService.java"

    .line 38
    .line 39
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    .line 41
    .line 42
    return-void
    .line 43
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
