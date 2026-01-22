.class public final Loqn;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# instance fields
.field final synthetic a:Loqj;

.field final synthetic b:Lokn;


# direct methods
.method public constructor <init>(Loqj;Lokn;)V
    .locals 0

    .line 1
    iput-object p1, p0, Loqn;->a:Loqj;

    .line 2
    .line 3
    iput-object p2, p0, Loqn;->b:Lokn;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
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
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, Loqn;->a:Loqj;

    .line 6
    .line 7
    iget-object p0, p0, Loqn;->b:Lokn;

    .line 8
    .line 9
    invoke-interface {p0}, Lokn;->bO()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    invoke-virtual {p1, p0}, Loqj;->a(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget-object p0, p0, Loqn;->a:Loqj;

    .line 18
    .line 19
    invoke-virtual {p0, p1}, Loqj;->b(Ljava/lang/Throwable;)V

    .line 20
    .line 21
    .line 22
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 23
    .line 24
    return-object p0
    .line 25
.end method
