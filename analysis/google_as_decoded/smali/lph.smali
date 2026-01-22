.class public final Llph;
.super Llpf;
.source "PG"


# direct methods
.method public constructor <init>(Llpp;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llpf;-><init>(Llpp;)V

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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public static o(Ljava/lang/String;)Llph;
    .locals 1

    .line 1
    new-instance v0, Llph;

    .line 2
    .line 3
    invoke-static {p0}, Llqn;->d(Ljava/lang/String;)Llpp;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Llph;-><init>(Llpp;)V

    .line 8
    .line 9
    .line 10
    return-object v0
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

.method public static p(Ljava/lang/String;)Llph;
    .locals 2

    .line 1
    new-instance v0, Llph;

    .line 2
    .line 3
    sget-object v1, Llrd;->c:Llrb;

    .line 4
    .line 5
    invoke-virtual {v1, p0}, Llrb;->a(Ljava/lang/String;)Llpp;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p0}, Llph;-><init>(Llpp;)V

    .line 10
    .line 11
    .line 12
    return-object v0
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

.method public static q()Llph;
    .locals 2

    .line 1
    invoke-static {}, Llqn;->g()Llqm;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const-class v1, Llph;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Llqm;->b(Ljava/lang/Class;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    new-instance v1, Llph;

    .line 12
    .line 13
    invoke-static {v0}, Llqn;->d(Ljava/lang/String;)Llpp;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    invoke-direct {v1, v0}, Llph;-><init>(Llpp;)V

    .line 18
    .line 19
    .line 20
    return-object v1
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


# virtual methods
.method public final bridge synthetic a(Ljava/util/logging/Level;)Lloq;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Llph;->n(Ljava/util/logging/Level;)Llpe;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final n(Ljava/util/logging/Level;)Llpe;
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Llns;->k(Ljava/util/logging/Level;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Llns;->i()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v1, p1, v0}, Llqn;->n(Ljava/lang/String;Ljava/util/logging/Level;Z)Z

    .line 10
    .line 11
    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    sget-object p0, Llph;->b:Llop;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, Llpg;

    .line 18
    .line 19
    invoke-direct {v0, p0, p1}, Llpg;-><init>(Llph;Ljava/util/logging/Level;)V

    .line 20
    .line 21
    .line 22
    return-object v0
    .line 23
    .line 24
    .line 25
.end method
