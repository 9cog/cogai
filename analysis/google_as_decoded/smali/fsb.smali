.class public final Lfsb;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public a:Z

.field public b:Z

.field public c:J

.field public d:I

.field public e:I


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

    const-string v0, "op"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    const-string v2, "value"

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez v1, :cond_0

    iput-boolean v4, p0, Lfsb;->a:Z

    goto :goto_1

    .line 3
    :cond_0
    iput-boolean v3, p0, Lfsb;->a:Z

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_1

    iput v4, p0, Lfsb;->d:I

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Lfss;->c(I)I

    move-result v0

    iput v0, p0, Lfsb;->d:I

    if-nez v0, :cond_2

    .line 6
    :goto_0
    iput-boolean v4, p0, Lfsb;->a:Z

    .line 7
    :cond_2
    :goto_1
    const-string v0, "status"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_3

    iput-boolean v4, p0, Lfsb;->b:Z

    goto :goto_3

    .line 8
    :cond_3
    iput-boolean v3, p0, Lfsb;->b:Z

    .line 9
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_4

    iput v4, p0, Lfsb;->e:I

    goto :goto_2

    .line 10
    :cond_4
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Lfss;->c(I)I

    move-result v0

    iput v0, p0, Lfsb;->e:I

    if-nez v0, :cond_5

    .line 11
    :goto_2
    iput-boolean v4, p0, Lfsb;->b:Z

    .line 12
    :cond_5
    :goto_3
    const-string v0, "durationMs"

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_6

    return-void

    .line 13
    :cond_6
    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getLong(Ljava/lang/String;)J

    move-result-wide v0

    iput-wide v0, p0, Lfsb;->c:J

    return-void
.end method
