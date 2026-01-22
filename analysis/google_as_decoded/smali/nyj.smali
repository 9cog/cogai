.class final Lnyj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnti;


# instance fields
.field final synthetic a:Lnym;


# direct methods
.method public constructor <init>(Lnym;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnyj;->a:Lnym;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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
.method public final a()Lnpg;
    .locals 13

    .line 1
    iget-object p0, p0, Lnyj;->a:Lnym;

    .line 2
    .line 3
    iget-wide v0, p0, Lnym;->g:J

    .line 4
    .line 5
    const-wide v2, 0x7fffffffffffffffL

    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    cmp-long v0, v0, v2

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    move v7, v0

    .line 18
    iget-object v2, p0, Lnym;->d:Lnud;

    .line 19
    .line 20
    iget-object v3, p0, Lnym;->e:Lnud;

    .line 21
    .line 22
    iget-object v5, p0, Lnym;->f:Lnzj;

    .line 23
    .line 24
    new-instance v0, Lnyl;

    .line 25
    .line 26
    invoke-virtual {p0}, Lnym;->c()Ljavax/net/ssl/SSLSocketFactory;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    iget v6, p0, Lnym;->i:I

    .line 31
    .line 32
    iget-wide v8, p0, Lnym;->g:J

    .line 33
    .line 34
    iget-wide v10, p0, Lnym;->h:J

    .line 35
    .line 36
    iget-object v12, p0, Lnym;->j:Lnzl;

    .line 37
    .line 38
    move-object v1, v0

    .line 39
    invoke-direct/range {v1 .. v12}, Lnyl;-><init>(Lnud;Lnud;Ljavax/net/ssl/SSLSocketFactory;Lnzj;IZJJLnzl;)V

    .line 40
    .line 41
    .line 42
    return-object v0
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
