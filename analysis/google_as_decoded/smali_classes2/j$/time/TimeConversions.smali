.class public Lj$/time/TimeConversions;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static convert(Ljava/time/ZonedDateTime;)Lj$/time/ZonedDateTime;
    .locals 8

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    .line 11
    :cond_0
    invoke-static {p0}, Lj$/nio/file/spi/a;->a(Ljava/time/ZonedDateTime;)I

    move-result v1

    .line 12
    invoke-static {p0}, Lj$/nio/file/spi/a;->z(Ljava/time/ZonedDateTime;)I

    move-result v2

    .line 13
    invoke-static {p0}, Lj$/nio/file/spi/a;->B(Ljava/time/ZonedDateTime;)I

    move-result v3

    .line 14
    invoke-static {p0}, Lj$/nio/file/spi/a;->C(Ljava/time/ZonedDateTime;)I

    move-result v4

    .line 15
    invoke-static {p0}, Lj$/nio/file/spi/a;->D(Ljava/time/ZonedDateTime;)I

    move-result v5

    .line 16
    invoke-static {p0}, Lj$/time/t;->a(Ljava/time/ZonedDateTime;)I

    move-result v6

    .line 17
    invoke-static {p0}, Lj$/time/t;->e(Ljava/time/ZonedDateTime;)I

    move-result v7

    .line 18
    invoke-static {p0}, Lj$/time/t;->c(Ljava/time/ZonedDateTime;)Ljava/time/ZoneId;

    move-result-object p0

    if-nez p0, :cond_1

    move-object p0, v0

    goto :goto_0

    .line 19
    :cond_1
    invoke-static {p0}, Lj$/nio/file/spi/a;->e(Ljava/time/ZoneId;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lj$/time/ZoneId;->of(Ljava/lang/String;)Lj$/time/ZoneId;

    move-result-object p0

    .line 20
    :goto_0
    invoke-static/range {v1 .. v7}, Lj$/time/LocalDateTime;->of(IIIIIII)Lj$/time/LocalDateTime;

    move-result-object v1

    .line 21
    invoke-static {v1, p0, v0}, Lj$/time/ZonedDateTime;->k0(Lj$/time/LocalDateTime;Lj$/time/ZoneId;Lj$/time/ZoneOffset;)Lj$/time/ZonedDateTime;

    move-result-object p0

    return-object p0
.end method

.method public static convert(Lj$/time/ZonedDateTime;)Ljava/time/ZonedDateTime;
    .locals 9

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    .line 1
    :cond_0
    invoke-virtual {p0}, Lj$/time/ZonedDateTime;->i0()I

    move-result v1

    .line 2
    invoke-virtual {p0}, Lj$/time/ZonedDateTime;->f0()I

    move-result v2

    .line 3
    invoke-virtual {p0}, Lj$/time/ZonedDateTime;->e0()I

    move-result v3

    .line 4
    invoke-virtual {p0}, Lj$/time/ZonedDateTime;->getHour()I

    move-result v4

    .line 5
    invoke-virtual {p0}, Lj$/time/ZonedDateTime;->getMinute()I

    move-result v5

    .line 6
    invoke-virtual {p0}, Lj$/time/ZonedDateTime;->h0()I

    move-result v6

    .line 7
    invoke-virtual {p0}, Lj$/time/ZonedDateTime;->g0()I

    move-result v7

    .line 8
    invoke-virtual {p0}, Lj$/time/ZonedDateTime;->y()Lj$/time/ZoneId;

    move-result-object p0

    if-nez p0, :cond_1

    :goto_0
    move-object v8, v0

    goto :goto_1

    .line 9
    :cond_1
    invoke-virtual {p0}, Lj$/time/ZoneId;->n()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lj$/time/t;->b(Ljava/lang/String;)Ljava/time/ZoneId;

    move-result-object v0

    goto :goto_0

    .line 10
    :goto_1
    invoke-static/range {v1 .. v8}, Lj$/time/t;->d(IIIIIIILjava/time/ZoneId;)Ljava/time/ZonedDateTime;

    move-result-object p0

    return-object p0
.end method
