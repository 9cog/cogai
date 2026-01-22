.class final Lgp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfr;


# instance fields
.field final synthetic a:Lgq;


# direct methods
.method public constructor <init>(Lgq;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lgp;->a:Lgq;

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
.method public final a(Lfg;Z)V
    .locals 2

    .line 1
    instance-of v0, p1, Lga;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Lfg;->a()Lfg;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {v0, v1}, Lfg;->i(Z)V

    .line 11
    .line 12
    .line 13
    :cond_0
    iget-object p0, p0, Lgp;->a:Lgq;

    .line 14
    .line 15
    iget-object p0, p0, Leu;->e:Lfr;

    .line 16
    .line 17
    if-eqz p0, :cond_1

    .line 18
    .line 19
    invoke-interface {p0, p1, p2}, Lfr;->a(Lfg;Z)V

    .line 20
    .line 21
    .line 22
    :cond_1
    return-void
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

.method public final b(Lfg;)Z
    .locals 1

    .line 1
    iget-object p0, p0, Lgp;->a:Lgq;

    .line 2
    .line 3
    iget-object v0, p0, Lgq;->c:Lfg;

    .line 4
    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v0, p1

    .line 9
    check-cast v0, Lga;

    .line 10
    .line 11
    iget-object v0, v0, Lga;->l:Lfi;

    .line 12
    .line 13
    iget-object p0, p0, Leu;->e:Lfr;

    .line 14
    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lfr;->b(Lfg;)Z

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x0

    .line 23
    return p0
    .line 24
    .line 25
.end method
