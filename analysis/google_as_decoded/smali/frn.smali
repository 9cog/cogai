.class public final Lfrn;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Z

.field public c:Z

.field public d:F

.field public e:Lfss;

.field public f:Lfsw;

.field public g:Lmjc;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;)V
    .locals 5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "appActionSuggestion"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v1, :cond_0

    iput-boolean v2, p0, Lfrn;->a:Z

    goto :goto_0

    .line 3
    :cond_0
    iput-boolean v3, p0, Lfrn;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput-object v4, p0, Lfrn;->e:Lfss;

    goto :goto_0

    :cond_1
    new-instance v1, Lfss;

    .line 5
    invoke-direct {v1, v0, v4}, Lfss;-><init>(Landroid/os/Bundle;[B)V

    iput-object v1, p0, Lfrn;->e:Lfss;

    .line 6
    :goto_0
    const-string v0, "appIcon"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    iput-boolean v2, p0, Lfrn;->b:Z

    goto :goto_1

    .line 7
    :cond_2
    iput-boolean v3, p0, Lfrn;->b:Z

    .line 8
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_3

    iput-object v4, p0, Lfrn;->f:Lfsw;

    goto :goto_1

    :cond_3
    new-instance v1, Lfsw;

    .line 9
    invoke-direct {v1, v0, v4}, Lfsw;-><init>(Landroid/os/Bundle;[B)V

    iput-object v1, p0, Lfrn;->f:Lfsw;

    .line 10
    :goto_1
    const-string v0, "executionInfo"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_4

    iput-boolean v2, p0, Lfrn;->c:Z

    goto :goto_2

    .line 11
    :cond_4
    iput-boolean v3, p0, Lfrn;->c:Z

    .line 12
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_5

    iput-object v4, p0, Lfrn;->g:Lmjc;

    goto :goto_2

    :cond_5
    new-instance v1, Lmjc;

    .line 13
    invoke-direct {v1, v0}, Lmjc;-><init>(Landroid/os/Bundle;)V

    iput-object v1, p0, Lfrn;->g:Lmjc;

    .line 14
    :goto_2
    const-string v0, "confScore"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6

    return-void

    .line 15
    :cond_6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    move-result p1

    iput p1, p0, Lfrn;->d:F

    return-void
.end method
