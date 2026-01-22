.class public final Leyh;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lewm;


# direct methods
.method public constructor <init>()V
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
.method public final bridge synthetic b(Landroid/content/Context;[BLfau;)Lewl;
    .locals 0

    .line 1
    const-string p0, "context"

    .line 2
    .line 3
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "blob"

    .line 7
    .line 8
    invoke-static {p2, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lfgn;->a:Lfgn;

    .line 12
    .line 13
    invoke-static {p0, p2}, Lmnz;->parseFrom(Lmnz;[B)Lmnz;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lfgn;

    .line 18
    .line 19
    const-string p1, "parseFrom(...)"

    .line 20
    .line 21
    invoke-static {p0, p1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    iget-wide p1, p0, Lfgn;->e:J

    .line 25
    .line 26
    invoke-static {p1, p2}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    const-string p2, "ofEpochMilli(...)"

    .line 31
    .line 32
    invoke-static {p1, p2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    iget-boolean p2, p0, Lfgn;->c:Z

    .line 36
    .line 37
    if-eqz p2, :cond_0

    .line 38
    .line 39
    new-instance p2, Leyi;

    .line 40
    .line 41
    iget-object p0, p0, Lfgn;->d:Ljava/lang/String;

    .line 42
    .line 43
    const-string p3, "getDeviceAddress(...)"

    .line 44
    .line 45
    invoke-static {p0, p3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    invoke-direct {p2, p0, p1}, Leyi;-><init>(Ljava/lang/String;Lj$/time/Instant;)V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_0
    new-instance p2, Leyj;

    .line 53
    .line 54
    invoke-direct {p2, p1}, Leyj;-><init>(Lj$/time/Instant;)V

    .line 55
    .line 56
    .line 57
    :goto_0
    return-object p2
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
