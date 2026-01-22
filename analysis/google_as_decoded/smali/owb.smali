.class public final Lowb;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lofi;


# instance fields
.field final synthetic a:Lowj;

.field private final b:Lowm;


# direct methods
.method public constructor <init>(Lowj;Lowm;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lowb;->a:Lowj;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, Lowb;->b:Lowm;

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
.end method


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
    .locals 5

    .line 1
    sget-object v0, Lovo;->c:Lovo;

    .line 2
    .line 3
    sget-object v1, Lovo;->c:Lovo;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :try_start_0
    iget-object v3, p0, Lowb;->b:Lowm;

    .line 7
    .line 8
    const/4 v4, 0x1

    .line 9
    invoke-virtual {v3, v4, p0}, Lowm;->a(ZLowb;)Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    :cond_0
    iget-object v3, p0, Lowb;->b:Lowm;

    .line 16
    .line 17
    const/4 v4, 0x0

    .line 18
    invoke-virtual {v3, v4, p0}, Lowm;->a(ZLowb;)Z

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    if-nez v3, :cond_0

    .line 23
    .line 24
    sget-object v0, Lovo;->a:Lovo;

    .line 25
    .line 26
    sget-object v1, Lovo;->i:Lovo;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    iget-object v3, p0, Lowb;->a:Lowj;

    .line 29
    .line 30
    invoke-virtual {v3, v0, v1, v2}, Lowj;->c(Lovo;Lovo;Ljava/io/IOException;)V

    .line 31
    .line 32
    .line 33
    goto :goto_1

    .line 34
    :catchall_0
    move-exception v3

    .line 35
    goto :goto_2

    .line 36
    :catch_0
    move-exception v2

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    :try_start_1
    new-instance v3, Ljava/io/IOException;

    .line 39
    .line 40
    const-string v4, "Required SETTINGS preface not received"

    .line 41
    .line 42
    invoke-direct {v3, v4}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw v3
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 46
    :goto_0
    :try_start_2
    sget-object v0, Lovo;->b:Lovo;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 47
    .line 48
    iget-object v1, p0, Lowb;->a:Lowj;

    .line 49
    .line 50
    invoke-virtual {v1, v0, v0, v2}, Lowj;->c(Lovo;Lovo;Ljava/io/IOException;)V

    .line 51
    .line 52
    .line 53
    :goto_1
    iget-object p0, p0, Lowb;->b:Lowm;

    .line 54
    .line 55
    invoke-static {p0}, Loty;->q(Ljava/io/Closeable;)V

    .line 56
    .line 57
    .line 58
    sget-object p0, Locn;->a:Locn;

    .line 59
    .line 60
    return-object p0

    .line 61
    :goto_2
    iget-object v4, p0, Lowb;->a:Lowj;

    .line 62
    .line 63
    invoke-virtual {v4, v0, v1, v2}, Lowj;->c(Lovo;Lovo;Ljava/io/IOException;)V

    .line 64
    .line 65
    .line 66
    iget-object p0, p0, Lowb;->b:Lowm;

    .line 67
    .line 68
    invoke-static {p0}, Loty;->q(Ljava/io/Closeable;)V

    .line 69
    .line 70
    .line 71
    throw v3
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
.end method
