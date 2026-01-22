.class final Lgm;
.super Ljl;
.source "PG"


# instance fields
.field final synthetic a:Lgn;


# direct methods
.method public constructor <init>(Lgn;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lgm;->a:Lgn;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Ljl;-><init>(Landroid/view/View;)V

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
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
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
.end method


# virtual methods
.method public final a()Lfw;
    .locals 0

    .line 1
    iget-object p0, p0, Lgm;->a:Lgn;

    .line 2
    .line 3
    iget-object p0, p0, Lgn;->a:Lgq;

    .line 4
    .line 5
    iget-object p0, p0, Lgq;->i:Lgo;

    .line 6
    .line 7
    if-nez p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return-object p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lfq;->a()Lfo;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
    .line 16
    .line 17
    .line 18
.end method

.method public final b()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lgm;->a:Lgn;

    .line 2
    .line 3
    iget-object p0, p0, Lgn;->a:Lgq;

    .line 4
    .line 5
    invoke-virtual {p0}, Lgq;->m()Z

    .line 6
    .line 7
    .line 8
    const/4 p0, 0x1

    .line 9
    return p0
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

.method public final c()Z
    .locals 1

    .line 1
    iget-object p0, p0, Lgm;->a:Lgn;

    .line 2
    .line 3
    iget-object p0, p0, Lgn;->a:Lgq;

    .line 4
    .line 5
    iget-object v0, p0, Lgq;->k:Lgl;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lgq;->k()Z

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x1

    .line 15
    return p0
    .line 16
    .line 17
    .line 18
.end method
