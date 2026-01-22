.class public final Lfrs;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;

.field public c:Z

.field public d:Ljava/lang/String;

.field public e:I

.field public f:Z

.field public g:Z

.field public h:Lfst;

.field public i:I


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

    const-string v0, "id"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_0

    iput-boolean v3, p0, Lfrs;->a:Z

    goto :goto_0

    .line 3
    :cond_0
    iput-boolean v2, p0, Lfrs;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrs;->b:Ljava/lang/String;

    .line 5
    :goto_0
    const-string v0, "displayName"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    iput-boolean v3, p0, Lfrs;->c:Z

    goto :goto_1

    .line 6
    :cond_1
    iput-boolean v2, p0, Lfrs;->c:Z

    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lfrs;->d:Ljava/lang/String;

    .line 8
    :goto_1
    const-string v0, "invokeRankIndex"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, Lfrs;->e:I

    .line 10
    :cond_2
    const-string v0, "displayMode"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_3

    iput-boolean v3, p0, Lfrs;->f:Z

    goto :goto_3

    .line 11
    :cond_3
    iput-boolean v2, p0, Lfrs;->f:Z

    .line 12
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_4

    iput v3, p0, Lfrs;->i:I

    goto :goto_2

    :cond_4
    const-string v1, "value"

    .line 13
    invoke-virtual {v0, v1}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Ldor;->N(I)I

    move-result v0

    iput v0, p0, Lfrs;->i:I

    if-nez v0, :cond_5

    .line 14
    :goto_2
    iput-boolean v3, p0, Lfrs;->f:Z

    .line 15
    :cond_5
    :goto_3
    const-string v0, "actionIntent"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6

    iput-boolean v3, p0, Lfrs;->g:Z

    return-void

    :cond_6
    iput-boolean v2, p0, Lfrs;->g:Z

    .line 16
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_7

    const/4 p1, 0x0

    iput-object p1, p0, Lfrs;->h:Lfst;

    return-void

    :cond_7
    new-instance v0, Lfst;

    .line 17
    invoke-direct {v0, p1}, Lfst;-><init>(Landroid/os/Bundle;)V

    iput-object v0, p0, Lfrs;->h:Lfst;

    return-void
.end method
