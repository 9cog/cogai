.class public final synthetic Lcyj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcyj;->a:Landroid/content/Context;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lcky;

    .line 2
    .line 3
    sget-object v0, Lcyq;->a:Llph;

    .line 4
    .line 5
    :try_start_0
    iget-object v0, p1, Lcky;->b:Lckn;

    .line 6
    .line 7
    invoke-interface {v0}, Lckn;->n()Z

    .line 8
    .line 9
    .line 10
    move-result v0
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    move-object v7, v0

    .line 14
    sget-object v0, Lcyq;->a:Llph;

    .line 15
    .line 16
    invoke-virtual {v0}, Llns;->g()Lloq;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v4, "isDownloadingInForeground"

    .line 21
    .line 22
    const/16 v5, 0x80

    .line 23
    .line 24
    const-string v2, "isDownloadingInForeground(): Remote error checking if download is in progress"

    .line 25
    .line 26
    const-string v3, "com/google/android/apps/miphone/aiai/captions/settingsui/data/ForegroundDownloadViewModel"

    .line 27
    .line 28
    const-string v6, "ForegroundDownloadViewModel.java"

    .line 29
    .line 30
    invoke-static/range {v1 .. v7}, La;->at(Lloq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;CLjava/lang/String;Ljava/lang/Throwable;)V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    :goto_0
    iget-object p0, p0, Lcyj;->a:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {p0, p1}, Lckz;->c(Landroid/content/Context;Lcky;)V

    .line 37
    .line 38
    .line 39
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    return-object p0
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
