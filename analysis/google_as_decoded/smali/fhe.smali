.class public final Lfhe;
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
    .locals 3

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
    sget-object p0, Lfgw;->a:Lfgw;

    .line 12
    .line 13
    invoke-static {p0, p2}, Lmnz;->parseFrom(Lmnz;[B)Lmnz;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    check-cast p0, Lfgw;

    .line 18
    .line 19
    const-string p1, "parseFrom(...)"

    .line 20
    .line 21
    invoke-static {p0, p1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    new-instance p1, Lfhf;

    .line 25
    .line 26
    iget-object p2, p0, Lfgw;->c:Ljava/lang/String;

    .line 27
    .line 28
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 29
    .line 30
    .line 31
    move-result-object p2

    .line 32
    const-string p3, "parse(...)"

    .line 33
    .line 34
    invoke-static {p2, p3}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    iget-object p3, p0, Lfgw;->d:Ljava/lang/String;

    .line 38
    .line 39
    const-string v0, "getPackageName(...)"

    .line 40
    .line 41
    invoke-static {p3, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    iget v0, p0, Lfgw;->e:I

    .line 45
    .line 46
    iget-wide v1, p0, Lfgw;->f:J

    .line 47
    .line 48
    invoke-static {v1, v2}, Lj$/time/Instant;->ofEpochMilli(J)Lj$/time/Instant;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    const-string v1, "ofEpochMilli(...)"

    .line 53
    .line 54
    invoke-static {p0, v1}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    invoke-direct {p1, p2, p3, v0, p0}, Lfhf;-><init>(Landroid/net/Uri;Ljava/lang/String;ILj$/time/Instant;)V

    .line 58
    .line 59
    .line 60
    return-object p1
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
