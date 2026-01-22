.class public abstract Lepc;
.super Leom;
.source "PG"


# instance fields
.field private b:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Leom;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lepc;->b:Z

    .line 6
    .line 7
    return-void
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
.method public final h()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lepc;->b:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lepc;->b:Z

    .line 7
    .line 8
    invoke-virtual {p0}, Leom;->bh()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;

    .line 13
    .line 14
    invoke-static {}, Ldyd;->b()Lmar;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iput-object v1, p0, Leom;->a:Lmar;

    .line 19
    .line 20
    check-cast v0, Lbkb;

    .line 21
    .line 22
    invoke-virtual {v0}, Lbkb;->a()Ljava/util/Set;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;->b:Ljava/util/Set;

    .line 27
    .line 28
    iget-object v1, v0, Lbkb;->e:Lbkc;

    .line 29
    .line 30
    iget-object v1, v1, Lbkc;->z:Lneh;

    .line 31
    .line 32
    invoke-static {v1}, Lnec;->b(Lneh;)Lnco;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iput-object v1, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;->c:Lnco;

    .line 37
    .line 38
    iget-object v0, v0, Lbkb;->e:Lbkc;

    .line 39
    .line 40
    iget-object v0, v0, Lbkc;->a:Lneh;

    .line 41
    .line 42
    invoke-interface {v0}, Lneh;->a()Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    check-cast v0, Landroid/content/Context;

    .line 47
    .line 48
    iput-object v0, p0, Lcom/google/android/apps/miphone/aiai/common/superpacks/impl/AiAiPersistentDownloadJobService;->d:Landroid/content/Context;

    .line 49
    .line 50
    :cond_0
    return-void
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

.method public final onCreate()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Leom;->h()V

    .line 2
    .line 3
    .line 4
    invoke-super {p0}, Leom;->onCreate()V

    .line 5
    .line 6
    .line 7
    return-void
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
