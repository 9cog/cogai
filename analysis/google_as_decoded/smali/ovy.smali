.class public final Lovy;
.super Loua;
.source "PG"


# instance fields
.field final synthetic d:Lowj;

.field final synthetic e:Lowq;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lowj;Lowq;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lovy;->d:Lowj;

    .line 2
    .line 3
    iput-object p3, p0, Lovy;->e:Lowq;

    .line 4
    .line 5
    invoke-direct {p0, p1}, Loua;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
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


# virtual methods
.method public final a()J
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lovy;->d:Lowj;

    .line 2
    .line 3
    iget-object v0, v0, Lowj;->b:Lovw;

    .line 4
    .line 5
    iget-object v1, p0, Lovy;->e:Lowq;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lovw;->f(Lowq;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catch_0
    move-exception v0

    .line 12
    iget-object v1, p0, Lovy;->d:Lowj;

    .line 13
    .line 14
    sget-object v2, Loxc;->b:Loxc;

    .line 15
    .line 16
    iget-object v1, v1, Lowj;->d:Ljava/lang/String;

    .line 17
    .line 18
    const-string v3, "Http2Connection.Listener failure for "

    .line 19
    .line 20
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    const/4 v3, 0x4

    .line 29
    invoke-virtual {v2, v1, v3, v0}, Loxc;->l(Ljava/lang/String;ILjava/lang/Throwable;)V

    .line 30
    .line 31
    .line 32
    :try_start_1
    iget-object p0, p0, Lovy;->e:Lowq;

    .line 33
    .line 34
    sget-object v1, Lovo;->b:Lovo;

    .line 35
    .line 36
    invoke-virtual {p0, v1, v0}, Lowq;->g(Lovo;Ljava/io/IOException;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 37
    .line 38
    .line 39
    :catch_1
    :goto_0
    const-wide/16 v0, -0x1

    .line 40
    .line 41
    return-wide v0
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
