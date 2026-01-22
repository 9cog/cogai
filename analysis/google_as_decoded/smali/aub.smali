.class final Laub;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Laow;

.field final synthetic c:Lauc;

.field private synthetic d:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Laow;Lauc;Loei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Laub;->b:Laow;

    .line 2
    .line 3
    iput-object p2, p0, Laub;->c:Lauc;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lofb;-><init>(ILoei;)V

    .line 7
    .line 8
    .line 9
    return-void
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
.method public final bridge synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lonn;

    .line 2
    .line 3
    check-cast p2, Loei;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    sget-object p1, Locn;->a:Locn;

    .line 10
    .line 11
    check-cast p0, Laub;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Laub;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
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
.end method

.method public final b(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Loeq;->a:Loeq;

    .line 2
    .line 3
    iget v1, p0, Laub;->a:I

    .line 4
    .line 5
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    iget-object p1, p0, Laub;->d:Ljava/lang/Object;

    .line 12
    .line 13
    check-cast p1, Lonn;

    .line 14
    .line 15
    iget-object v1, p0, Laub;->b:Laow;

    .line 16
    .line 17
    invoke-virtual {v1}, Laow;->a()Landroid/net/NetworkRequest;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    if-nez v1, :cond_1

    .line 22
    .line 23
    invoke-static {p1}, Logo;->y(Lonq;)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Locn;->a:Locn;

    .line 27
    .line 28
    return-object p0

    .line 29
    :cond_1
    iget-object v2, p0, Laub;->c:Lauc;

    .line 30
    .line 31
    new-instance v3, Latz;

    .line 32
    .line 33
    const/4 v4, 0x0

    .line 34
    invoke-direct {v3, v2, p1, v4}, Latz;-><init>(Lauc;Lonn;Loei;)V

    .line 35
    .line 36
    .line 37
    const/4 v2, 0x3

    .line 38
    invoke-static {p1, v4, v4, v3, v2}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    new-instance v3, Laua;

    .line 43
    .line 44
    invoke-direct {v3, v2, p1}, Laua;-><init>(Lolm;Lonn;)V

    .line 45
    .line 46
    .line 47
    invoke-static {}, Lapt;->b()V

    .line 48
    .line 49
    .line 50
    sget-wide v4, Laul;->a:J

    .line 51
    .line 52
    iget-object v2, p0, Laub;->c:Lauc;

    .line 53
    .line 54
    iget-object v2, v2, Lauc;->a:Landroid/net/ConnectivityManager;

    .line 55
    .line 56
    invoke-virtual {v2, v1, v3}, Landroid/net/ConnectivityManager;->registerNetworkCallback(Landroid/net/NetworkRequest;Landroid/net/ConnectivityManager$NetworkCallback;)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Laub;->c:Lauc;

    .line 60
    .line 61
    new-instance v2, Laty;

    .line 62
    .line 63
    invoke-direct {v2, v1, v3}, Laty;-><init>(Lauc;Laua;)V

    .line 64
    .line 65
    .line 66
    const/4 v1, 0x1

    .line 67
    iput v1, p0, Laub;->a:I

    .line 68
    .line 69
    invoke-static {p1, v2, p0}, Logo;->z(Lonn;Lofi;Loei;)Ljava/lang/Object;

    .line 70
    .line 71
    .line 72
    move-result-object p0

    .line 73
    if-ne p0, v0, :cond_2

    .line 74
    .line 75
    return-object v0

    .line 76
    :cond_2
    :goto_0
    sget-object p0, Locn;->a:Locn;

    .line 77
    .line 78
    return-object p0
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
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method

.method public final c(Ljava/lang/Object;Loei;)Loei;
    .locals 2

    .line 1
    new-instance v0, Laub;

    .line 2
    .line 3
    iget-object v1, p0, Laub;->b:Laow;

    .line 4
    .line 5
    iget-object p0, p0, Laub;->c:Lauc;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p2}, Laub;-><init>(Laow;Lauc;Loei;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, v0, Laub;->d:Ljava/lang/Object;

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
.end method
