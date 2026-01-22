.class public Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;
.super Lepc;
.source "PG"


# static fields
.field private static final e:Llph;


# instance fields
.field public b:Ljava/util/Set;

.field public c:Lnco;

.field public d:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lfme;->a:Llph;

    .line 2
    .line 3
    sput-object v0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;->e:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lepc;-><init>()V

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
.method protected final a()Landroid/app/job/JobScheduler;
    .locals 1

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;->d:Landroid/content/Context;

    .line 2
    .line 3
    const-class v0, Landroid/app/job/JobScheduler;

    .line 4
    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroid/app/job/JobScheduler;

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
.end method

.method protected final f()Ljava/util/Set;
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;->b:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {p0}, Llhz;->G(Ljava/util/Collection;)Llhz;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    sget-object v0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;->e:Llph;

    .line 8
    .line 9
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "getDownloadProtocolPlugins"

    .line 14
    .line 15
    const/16 v2, 0x27

    .line 16
    .line 17
    const-string v3, "com/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService"

    .line 18
    .line 19
    const-string v4, "AiAiPersistentDownloadJobService.java"

    .line 20
    .line 21
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    check-cast v0, Llpe;

    .line 26
    .line 27
    const-string v1, "Download plugins: %s"

    .line 28
    .line 29
    invoke-interface {v0, v1, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    return-object p0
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

.method protected final i(Landroid/content/Context;)Livr;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;->c:Lnco;

    .line 2
    .line 3
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Livr;

    .line 8
    .line 9
    return-object p0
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
