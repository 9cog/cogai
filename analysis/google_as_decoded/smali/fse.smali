.class public final Lfse;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Z

.field public c:Ljava/lang/String;

.field public d:Z

.field public e:Ljava/lang/String;

.field public f:Z

.field public g:Ljava/lang/String;

.field public h:Z

.field public i:Ljava/lang/String;

.field public j:I


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 4

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "userInteraction"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    iput-boolean v3, p0, Lfse;->a:Z

    goto :goto_1

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfse;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput v3, p0, Lfse;->j:I

    goto :goto_0

    :cond_1
    const-string v1, "value"

    .line 5
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ldor;->K(I)I

    move-result v0

    iput v0, p0, Lfse;->j:I

    if-nez v0, :cond_2

    .line 6
    :goto_0
    iput-boolean v3, p0, Lfse;->a:Z

    .line 7
    :cond_2
    :goto_1
    const-string v0, "overviewSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_3

    iput-boolean v3, p0, Lfse;->b:Z

    goto :goto_2

    .line 8
    :cond_3
    iput-boolean v2, p0, Lfse;->b:Z

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfse;->c:Ljava/lang/String;

    .line 10
    :goto_2
    const-string v0, "taskSnapshotSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_4

    iput-boolean v3, p0, Lfse;->d:Z

    goto :goto_3

    .line 11
    :cond_4
    iput-boolean v2, p0, Lfse;->d:Z

    .line 12
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfse;->e:Ljava/lang/String;

    .line 13
    :goto_3
    const-string v0, "taskAppComponentName"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_5

    iput-boolean v3, p0, Lfse;->f:Z

    goto :goto_4

    .line 14
    :cond_5
    iput-boolean v2, p0, Lfse;->f:Z

    .line 15
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfse;->g:Ljava/lang/String;

    .line 16
    :goto_4
    const-string v0, "interactionSessionId"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6

    iput-boolean v3, p0, Lfse;->h:Z

    return-void

    :cond_6
    iput-boolean v2, p0, Lfse;->h:Z

    .line 17
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lfse;->i:Ljava/lang/String;

    return-void
.end method
