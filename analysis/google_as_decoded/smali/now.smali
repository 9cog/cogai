.class final Lnow;
.super Lnpp;
.source "PG"


# instance fields
.field final synthetic a:Lnxt;

.field final synthetic b:Lnoz;


# direct methods
.method public constructor <init>(Lnoz;Lnxt;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lnow;->a:Lnxt;

    .line 2
    .line 3
    iput-object p1, p0, Lnow;->b:Lnoz;

    .line 4
    .line 5
    iget-object p1, p1, Lnoz;->b:Lnpa;

    .line 6
    .line 7
    iget-object p1, p1, Lnpa;->e:Lngt;

    .line 8
    .line 9
    invoke-direct {p0, p1}, Lnpp;-><init>(Lngt;)V

    .line 10
    .line 11
    .line 12
    return-void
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
.method public final a()V
    .locals 3

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lnow;->b:Lnoz;

    .line 4
    .line 5
    iget-object v0, v0, Lnoz;->a:Lnkf;

    .line 6
    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    :goto_0
    :try_start_0
    iget-object v0, p0, Lnow;->a:Lnxt;

    .line 10
    .line 11
    invoke-interface {v0}, Lnxt;->g()Ljava/io/InputStream;

    .line 12
    .line 13
    .line 14
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    :try_start_1
    iget-object v1, p0, Lnow;->b:Lnoz;

    .line 18
    .line 19
    iget-object v2, v1, Lnoz;->c:Logl;

    .line 20
    .line 21
    iget-object v1, v1, Lnoz;->b:Lnpa;

    .line 22
    .line 23
    iget-object v1, v1, Lnpa;->b:Lnjc;

    .line 24
    .line 25
    iget-object v1, v1, Lnjc;->e:Lnja;

    .line 26
    .line 27
    invoke-interface {v1, v0}, Lnja;->b(Ljava/io/InputStream;)Ljava/lang/Object;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-virtual {v2, v1}, Logl;->af(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    .line 33
    .line 34
    :try_start_2
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :catchall_0
    move-exception v1

    .line 39
    invoke-static {v0}, Lnrh;->g(Ljava/io/Closeable;)V

    .line 40
    .line 41
    .line 42
    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 43
    :cond_0
    return-void

    .line 44
    :catchall_1
    move-exception v0

    .line 45
    iget-object v1, p0, Lnow;->a:Lnxt;

    .line 46
    .line 47
    invoke-static {v1}, Lnrh;->f(Lnxt;)V

    .line 48
    .line 49
    .line 50
    iget-object p0, p0, Lnow;->b:Lnoz;

    .line 51
    .line 52
    sget-object v1, Lnkf;->c:Lnkf;

    .line 53
    .line 54
    invoke-virtual {v1, v0}, Lnkf;->e(Ljava/lang/Throwable;)Lnkf;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    const-string v1, "Failed to read message."

    .line 59
    .line 60
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p0, v0}, Lnoz;->b(Lnkf;)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_1
    iget-object p0, p0, Lnow;->a:Lnxt;

    .line 69
    .line 70
    invoke-static {p0}, Lnrh;->f(Lnxt;)V

    .line 71
    .line 72
    .line 73
    return-void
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
