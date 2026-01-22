.class public final synthetic Liav;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 1

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    sget-boolean p0, Liba;->a:Z

    .line 4
    .line 5
    invoke-static {p1}, Lgsc;->H(Ljava/lang/Iterable;)Lggp;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    new-instance p1, Liaw;

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    invoke-direct {p1, v0}, Liaw;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sget-object v0, Llzj;->a:Llzj;

    .line 16
    .line 17
    invoke-virtual {p0, p1, v0}, Lggp;->m(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lman;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
    .line 22
    .line 23
    .line 24
    .line 25
.end method
