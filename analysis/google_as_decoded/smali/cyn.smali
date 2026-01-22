.class public final Lcyn;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lcyq;

.field final synthetic b:Lpac;


# direct methods
.method public constructor <init>(Lcyq;Lpac;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcyn;->b:Lpac;

    .line 2
    .line 3
    iput-object p1, p0, Lcyn;->a:Lcyq;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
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
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 8

    .line 1
    sget-object v0, Lcyq;->a:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const-string v4, "onFailure"

    .line 8
    .line 9
    const/16 v5, 0x6e

    .line 10
    .line 11
    const-string v2, "downloadResourceInForeground(): Remote error downloading resources in foreground"

    .line 12
    .line 13
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel$2"

    .line 14
    .line 15
    const-string v6, "ForegroundDownloadViewModel.java"

    .line 16
    .line 17
    move-object v7, p1

    .line 18
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcyn;->a:Lcyq;

    .line 22
    .line 23
    iget-object p1, p1, Lcyq;->b:Labl;

    .line 24
    .line 25
    sget-object v0, Lcyp;->c:Lcyp;

    .line 26
    .line 27
    invoke-virtual {p1, v0}, Labl;->i(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    iget-object p0, p0, Lcyn;->b:Lpac;

    .line 31
    .line 32
    invoke-virtual {p0}, Lpac;->y()V

    .line 33
    .line 34
    .line 35
    return-void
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

.method public final synthetic b(Ljava/lang/Object;)V
    .locals 7

    .line 1
    check-cast p1, Lcky;

    .line 2
    .line 3
    :try_start_0
    iget-object p1, p1, Lcky;->b:Lckn;

    .line 4
    .line 5
    invoke-interface {p1}, Lckn;->h()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :catch_0
    move-exception p1

    .line 10
    move-object v6, p1

    .line 11
    sget-object p1, Lcyq;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {p1}, Llns;->g()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    const-string v3, "onSuccess"

    .line 18
    .line 19
    const/16 v4, 0x64

    .line 20
    .line 21
    const-string v1, "downloadResourceInForeground(): Remote error downloading resources in foreground"

    .line 22
    .line 23
    const-string v2, "com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel$2"

    .line 24
    .line 25
    const-string v5, "ForegroundDownloadViewModel.java"

    .line 26
    .line 27
    invoke-static/range {v0 .. v6}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    .line 29
    .line 30
    iget-object p1, p0, Lcyn;->a:Lcyq;

    .line 31
    .line 32
    iget-object p1, p1, Lcyq;->b:Labl;

    .line 33
    .line 34
    sget-object v0, Lcyp;->c:Lcyp;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Labl;->i(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lcyn;->b:Lpac;

    .line 40
    .line 41
    invoke-virtual {p0}, Lpac;->y()V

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
