.class final Lasv;
.super Lofb;
.source "PG"

# interfaces
.implements Lofx;


# instance fields
.field a:I

.field final synthetic b:Licw;

.field private final synthetic c:I


# direct methods
.method public constructor <init>(Licw;Loei;I)V
    .locals 0

    .line 1
    iput p3, p0, Lasv;->c:I

    iput-object p1, p0, Lasv;->b:Licw;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    return-void
.end method

.method public constructor <init>(Licw;Loei;I[B)V
    .locals 0

    .line 2
    iput p3, p0, Lasv;->c:I

    iput-object p1, p0, Lasv;->b:Licw;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, Lofb;-><init>(ILoei;)V

    return-void
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lasv;->c:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lokh;

    .line 6
    .line 7
    check-cast p2, Loei;

    .line 8
    .line 9
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    sget-object p1, Locn;->a:Locn;

    .line 14
    .line 15
    check-cast p0, Lasv;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, Lasv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0

    .line 22
    :cond_0
    check-cast p1, Lokh;

    .line 23
    .line 24
    check-cast p2, Loei;

    .line 25
    .line 26
    invoke-virtual {p0, p1, p2}, Loev;->c(Ljava/lang/Object;Loei;)Loei;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    sget-object p1, Locn;->a:Locn;

    .line 31
    .line 32
    check-cast p0, Lasv;

    .line 33
    .line 34
    invoke-virtual {p0, p1}, Lasv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0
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
    .locals 5

    .line 1
    iget v0, p0, Lasv;->c:I

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_2

    .line 5
    .line 6
    sget-object v0, Loeq;->a:Loeq;

    .line 7
    .line 8
    iget v2, p0, Lasv;->a:I

    .line 9
    .line 10
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object p1, p0, Lasv;->b:Licw;

    .line 17
    .line 18
    iput v1, p0, Lasv;->a:I

    .line 19
    .line 20
    invoke-virtual {p1, p0}, Licw;->a(Loei;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    if-ne p1, v0, :cond_1

    .line 25
    .line 26
    return-object v0

    .line 27
    :cond_1
    :goto_0
    return-object p1

    .line 28
    :cond_2
    sget-object v0, Loeq;->a:Loeq;

    .line 29
    .line 30
    iget v2, p0, Lasv;->a:I

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    if-eqz v2, :cond_3

    .line 34
    .line 35
    :try_start_0
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V
    :try_end_0
    .catch Lasm; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :catchall_0
    move-exception p1

    .line 40
    goto :goto_2

    .line 41
    :catch_0
    move-exception p1

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    invoke-static {p1}, Lobr;->k(Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    :try_start_1
    iget-object p1, p0, Lasv;->b:Licw;

    .line 47
    .line 48
    iget-object v2, p1, Licw;->f:Ljava/lang/Object;

    .line 49
    .line 50
    new-instance v4, Lasv;

    .line 51
    .line 52
    invoke-direct {v4, p1, v3, v1, v3}, Lasv;-><init>(Licw;Loei;I[B)V

    .line 53
    .line 54
    .line 55
    iput v1, p0, Lasv;->a:I

    .line 56
    .line 57
    invoke-static {v2, v4, p0}, Logo;->u(Loeo;Lofx;Loei;)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    if-ne p1, v0, :cond_4

    .line 62
    .line 63
    goto :goto_5

    .line 64
    :cond_4
    :goto_1
    check-cast p1, Lwn;
    :try_end_1
    .catch Lasm; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 65
    .line 66
    goto :goto_4

    .line 67
    :goto_2
    sget-object v0, Lata;->a:Ljava/lang/String;

    .line 68
    .line 69
    invoke-static {}, Lapt;->b()V

    .line 70
    .line 71
    .line 72
    const-string v1, "Unexpected error in WorkerWrapper"

    .line 73
    .line 74
    invoke-static {v0, v1, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    .line 75
    .line 76
    .line 77
    new-instance p1, Lasr;

    .line 78
    .line 79
    invoke-direct {p1, v3}, Lasr;-><init>([B)V

    .line 80
    .line 81
    .line 82
    goto :goto_4

    .line 83
    :catch_1
    new-instance p1, Lasr;

    .line 84
    .line 85
    invoke-direct {p1, v3}, Lasr;-><init>([B)V

    .line 86
    .line 87
    .line 88
    goto :goto_4

    .line 89
    :goto_3
    new-instance v0, Last;

    .line 90
    .line 91
    iget p1, p1, Lasm;->a:I

    .line 92
    .line 93
    invoke-direct {v0, p1}, Last;-><init>(I)V

    .line 94
    .line 95
    .line 96
    move-object p1, v0

    .line 97
    :goto_4
    iget-object p0, p0, Lasv;->b:Licw;

    .line 98
    .line 99
    new-instance v0, Lasu;

    .line 100
    .line 101
    invoke-direct {v0, p1, p0}, Lasu;-><init>(Lwn;Licw;)V

    .line 102
    .line 103
    .line 104
    iget-object p0, p0, Licw;->a:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p0, Lagp;

    .line 107
    .line 108
    invoke-virtual {p0, v0}, Lagp;->f(Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const-string p0, "workDatabase.runInTransa\u2026          }\n            )"

    .line 113
    .line 114
    invoke-static {v0, p0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 115
    .line 116
    .line 117
    :goto_5
    return-object v0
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
    iget p1, p0, Lasv;->c:I

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    new-instance p1, Lasv;

    .line 6
    .line 7
    iget-object p0, p0, Lasv;->b:Licw;

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {p1, p0, p2, v0, v1}, Lasv;-><init>(Licw;Loei;I[B)V

    .line 12
    .line 13
    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Lasv;

    .line 16
    .line 17
    iget-object p0, p0, Lasv;->b:Licw;

    .line 18
    .line 19
    const/4 v0, 0x0

    .line 20
    invoke-direct {p1, p0, p2, v0}, Lasv;-><init>(Licw;Loei;I)V

    .line 21
    .line 22
    .line 23
    return-object p1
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
