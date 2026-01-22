.class public Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiForegroundTaskService;
.super Lepb;
.source "PG"


# instance fields
.field public a:Ljava/util/Set;

.field public b:Lnco;

.field public c:Lnco;

.field public d:Lmar;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lepb;-><init>()V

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
.method protected final a()Landroid/app/Notification;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiForegroundTaskService;->b:Lnco;

    .line 2
    .line 3
    invoke-interface {v0}, Lnco;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lepa;

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiForegroundTaskService;->getApplicationContext()Landroid/content/Context;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {v0, p0}, Lepa;->a(Landroid/content/Context;)Landroid/app/Notification;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
    .line 18
.end method

.method protected final d()Lmar;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiForegroundTaskService;->d:Lmar;

    .line 2
    .line 3
    return-object p0
    .line 4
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

.method protected final e()Ljava/util/List;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiForegroundTaskService;->a:Ljava/util/Set;

    .line 2
    .line 3
    invoke-static {v0}, Llgq;->j(Ljava/util/Collection;)Llgq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, v0}, Leor;->a(Landroid/app/Service;Ljava/util/Collection;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    move-result-object p0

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

.method protected final f()Livr;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiForegroundTaskService;->c:Lnco;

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
.end method
