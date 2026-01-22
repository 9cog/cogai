.class public final Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterService;
.super Ljrr;
.source "PG"


# instance fields
.field public a:Ljrq;

.field private final b:Lnkt;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljrr;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lnkt;

    .line 5
    .line 6
    invoke-direct {v0}, Lnkt;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterService;->b:Lnkt;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 0

    .line 1
    invoke-super {p0, p1}, Ljrr;->onBind(Landroid/content/Intent;)Landroid/os/IBinder;

    .line 2
    .line 3
    .line 4
    iget-object p0, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterService;->b:Lnkt;

    .line 5
    .line 6
    iget-object p0, p0, Lnkt;->a:Landroid/os/IBinder;

    .line 7
    .line 8
    invoke-static {p0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 9
    .line 10
    .line 11
    return-object p0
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

.method public final onCreate()V
    .locals 4

    .line 1
    invoke-super {p0}, Ljrr;->onCreate()V

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Lnko;->b(Landroid/content/Context;)Lnko;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Lnks;

    .line 9
    .line 10
    iget-object v2, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterService;->b:Lnkt;

    .line 11
    .line 12
    invoke-direct {v1, v0, v2}, Lnks;-><init>(Lnko;Lnkt;)V

    .line 13
    .line 14
    .line 15
    iget-object v0, v1, Lnks;->a:Lnxd;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterService;->a:Ljrq;

    .line 18
    .line 19
    const-string v3, "bindableService"

    .line 20
    .line 21
    invoke-static {v2, v3}, La;->x(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-static {v2}, Ljro;->q(Ljrm;)Lpar;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    iget-object v0, v0, Lnxd;->r:Lnzl;

    .line 29
    .line 30
    iget-object v0, v0, Lnzl;->a:Ljava/lang/Object;

    .line 31
    .line 32
    iget-object v3, v2, Lpar;->b:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v3, Lnjz;

    .line 35
    .line 36
    iget-object v3, v3, Lnjz;->a:Ljava/lang/String;

    .line 37
    .line 38
    check-cast v0, Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-virtual {v0, v3, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v1}, Lnhd;->a()Lnju;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    new-instance v1, Lmbv;

    .line 48
    .line 49
    iget-object v2, p0, Lcom/google/android/libraries/speech/modelmanager/languagepack/ui/grpc/DownloadActivityStarterService;->b:Lnkt;

    .line 50
    .line 51
    invoke-direct {v1, v0, v2, p0}, Lmbv;-><init>(Lnju;Lnkt;Labc;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1}, Lmbv;->b()Landroid/os/IBinder;

    .line 55
    .line 56
    .line 57
    return-void
    .line 58
    .line 59
.end method
