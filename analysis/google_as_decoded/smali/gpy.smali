.class public final Lgpy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lned;


# direct methods
.method public static b(Lgpu;)Lgps;
    .locals 2

    .line 1
    new-instance v0, Lgpx;

    .line 2
    .line 3
    invoke-direct {v0}, Lgpx;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-interface {p0, v0}, Lgpu;->a(Lgpt;)Lj$/util/Optional;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    invoke-static {v0}, Lj$/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    new-instance v1, Lgpw;

    .line 14
    .line 15
    invoke-direct {v1, v0}, Lgpw;-><init>(Lgpx;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v1}, Lj$/util/Optional;->ifPresent(Ljava/util/function/Consumer;)V

    .line 19
    .line 20
    .line 21
    return-object v0
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
    .line 4
    .line 5
    .line 6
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
.end method
