.class final Lhri;
.super Llzy;
.source "PG"

# interfaces
.implements Lmap;


# instance fields
.field public volatile a:Lmap;


# direct methods
.method public constructor <init>(Lman;Lmap;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llzy;-><init>(Lman;)V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lhri;->a:Lmap;

    .line 5
    .line 6
    new-instance p2, Lhrh;

    .line 7
    .line 8
    invoke-direct {p2, p0}, Lhrh;-><init>(Lhri;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Llzj;->a:Llzj;

    .line 12
    .line 13
    invoke-interface {p1, p2, p0}, Lman;->c(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 14
    .line 15
    .line 16
    return-void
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
.method public final bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Ljava/util/concurrent/Delayed;

    .line 2
    .line 3
    iget-object p0, p0, Lhri;->a:Lmap;

    .line 4
    .line 5
    invoke-interface {p0, p1}, Lmap;->compareTo(Ljava/lang/Object;)I

    .line 6
    .line 7
    .line 8
    move-result p0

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final getDelay(Ljava/util/concurrent/TimeUnit;)J
    .locals 0

    .line 1
    iget-object p0, p0, Lhri;->a:Lmap;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lmap;->getDelay(Ljava/util/concurrent/TimeUnit;)J

    .line 4
    .line 5
    .line 6
    move-result-wide p0

    .line 7
    return-wide p0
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
