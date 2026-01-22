.class public abstract Loez;
.super Loev;
.source "PG"


# direct methods
.method public constructor <init>(Loei;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Loev;-><init>(Loei;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-interface {p1}, Loei;->e()Loeo;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, Loep;->a:Loep;

    .line 11
    .line 12
    if-ne p0, p1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 16
    .line 17
    const-string p1, "Coroutines with restricted suspension must have EmptyCoroutineContext"

    .line 18
    .line 19
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 20
    .line 21
    .line 22
    throw p0

    .line 23
    :cond_1
    :goto_0
    return-void
    .line 24
    .line 25
.end method


# virtual methods
.method public final e()Loeo;
    .locals 0

    .line 1
    sget-object p0, Loep;->a:Loep;

    .line 2
    .line 3
    return-object p0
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
