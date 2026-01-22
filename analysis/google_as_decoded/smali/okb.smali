.class public final Lokb;
.super Ljava/lang/Object;
.source "PG"


# direct methods
.method public static final a(Loeo;Loeo;Z)Loeo;
    .locals 3

    .line 1
    invoke-static {p0}, Lokb;->d(Loeo;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Lokb;->d(Loeo;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-interface {p0, p1}, Loeo;->plus(Loeo;)Loeo;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_1
    :goto_0
    new-instance v0, Logw;

    .line 20
    .line 21
    invoke-direct {v0}, Logw;-><init>()V

    .line 22
    .line 23
    .line 24
    iput-object p1, v0, Logw;->a:Ljava/lang/Object;

    .line 25
    .line 26
    sget-object p1, Loep;->a:Loep;

    .line 27
    .line 28
    new-instance v2, Lojz;

    .line 29
    .line 30
    invoke-direct {v2, v0, p2}, Lojz;-><init>(Logw;Z)V

    .line 31
    .line 32
    .line 33
    invoke-interface {p0, p1, v2}, Loeo;->fold(Ljava/lang/Object;Lofx;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    check-cast p0, Loeo;

    .line 38
    .line 39
    if-eqz v1, :cond_2

    .line 40
    .line 41
    iget-object p1, v0, Logw;->a:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast p1, Loeo;

    .line 44
    .line 45
    sget-object p2, Loep;->a:Loep;

    .line 46
    .line 47
    sget-object v1, Loka;->b:Loka;

    .line 48
    .line 49
    invoke-interface {p1, p2, v1}, Loeo;->fold(Ljava/lang/Object;Lofx;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object p1

    .line 53
    iput-object p1, v0, Logw;->a:Ljava/lang/Object;

    .line 54
    .line 55
    :cond_2
    iget-object p1, v0, Logw;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast p1, Loeo;

    .line 58
    .line 59
    invoke-interface {p0, p1}, Loeo;->plus(Loeo;)Loeo;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public static final b(Lokh;Loeo;)Loeo;
    .locals 2

    .line 1
    invoke-interface {p0}, Lokh;->bJ()Loeo;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    const/4 v0, 0x1

    .line 6
    invoke-static {p0, p1, v0}, Lokb;->a(Loeo;Loeo;Z)Loeo;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-boolean p1, Lokk;->a:Z

    .line 11
    .line 12
    if-eqz p1, :cond_0

    .line 13
    .line 14
    new-instance p1, Lokf;

    .line 15
    .line 16
    sget-object v0, Lokk;->c:Ljava/util/concurrent/atomic/AtomicLong;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    invoke-direct {p1, v0, v1}, Lokf;-><init>(J)V

    .line 23
    .line 24
    .line 25
    invoke-interface {p0, p1}, Loeo;->plus(Loeo;)Loeo;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    move-object p1, p0

    .line 31
    :goto_0
    sget-object v0, Loks;->a:Lokd;

    .line 32
    .line 33
    if-eq p0, v0, :cond_1

    .line 34
    .line 35
    sget-object v0, Loek;->b:Loej;

    .line 36
    .line 37
    invoke-interface {p0, v0}, Loeo;->get(Loem;)Loel;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    if-nez p0, :cond_1

    .line 42
    .line 43
    sget-object p0, Loks;->a:Lokd;

    .line 44
    .line 45
    invoke-interface {p1, p0}, Loeo;->plus(Loeo;)Loeo;

    .line 46
    .line 47
    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_1
    return-object p1
.end method

.method public static final c(Loei;Loeo;Ljava/lang/Object;)Lomk;
    .locals 2

    .line 1
    instance-of v0, p0, Loey;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    sget-object v0, Loml;->a:Loml;

    .line 8
    .line 9
    invoke-interface {p1, v0}, Loeo;->get(Loem;)Loel;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-eqz v0, :cond_4

    .line 14
    .line 15
    :cond_1
    instance-of v0, p0, Lokq;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_2
    invoke-interface {p0}, Loey;->d()Loey;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_3

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_3
    instance-of v0, p0, Lomk;

    .line 28
    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    move-object v1, p0

    .line 32
    check-cast v1, Lomk;

    .line 33
    .line 34
    :goto_0
    if-eqz v1, :cond_4

    .line 35
    .line 36
    invoke-virtual {v1, p1, p2}, Lomk;->R(Loeo;Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    :cond_4
    return-object v1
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
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public static final d(Loeo;)Z
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    sget-object v1, Loka;->a:Loka;

    .line 7
    .line 8
    invoke-interface {p0, v0, v1}, Loeo;->fold(Ljava/lang/Object;Lofx;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Ljava/lang/Boolean;

    .line 13
    .line 14
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 15
    .line 16
    .line 17
    move-result p0

    .line 18
    return p0
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
