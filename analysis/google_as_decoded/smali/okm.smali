.class public final Lokm;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Loko;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    const-string v0, "kotlinx.coroutines.main.delay"

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Lokl;->A(Ljava/lang/String;Z)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    sget-object v0, Lkotlinx/coroutines/DefaultExecutor;->a:Lkotlinx/coroutines/DefaultExecutor;

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    sget-object v0, Loks;->a:Lokd;

    .line 14
    .line 15
    sget-object v0, Lorl;->a:Lolx;

    .line 16
    .line 17
    invoke-virtual {v0}, Lolx;->h()Lolx;

    .line 18
    .line 19
    .line 20
    instance-of v1, v0, Loko;

    .line 21
    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    sget-object v0, Lkotlinx/coroutines/DefaultExecutor;->a:Lkotlinx/coroutines/DefaultExecutor;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    check-cast v0, Loko;

    .line 28
    .line 29
    :goto_0
    sput-object v0, Lokm;->a:Loko;

    .line 30
    .line 31
    return-void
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
