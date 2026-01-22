.class final Lnox;
.super Lnpp;
.source "PG"


# instance fields
.field final synthetic a:Lnkf;

.field final synthetic b:Lniy;

.field final synthetic c:Lnoz;


# direct methods
.method public constructor <init>(Lnoz;Lnkf;Lniy;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lnox;->a:Lnkf;

    .line 2
    .line 3
    iput-object p3, p0, Lnox;->b:Lniy;

    .line 4
    .line 5
    iput-object p1, p0, Lnox;->c:Lnoz;

    .line 6
    .line 7
    iget-object p1, p1, Lnoz;->b:Lnpa;

    .line 8
    .line 9
    iget-object p1, p1, Lnpa;->e:Lngt;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lnpp;-><init>(Lngt;)V

    .line 12
    .line 13
    .line 14
    return-void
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
.method public final a()V
    .locals 3

    .line 1
    sget v0, Lobq;->a:I

    .line 2
    .line 3
    iget-object v0, p0, Lnox;->c:Lnoz;

    .line 4
    .line 5
    iget-object v0, v0, Lnoz;->b:Lnpa;

    .line 6
    .line 7
    iget-object v0, v0, Lnpa;->f:Lnou;

    .line 8
    .line 9
    invoke-virtual {v0}, Lnou;->c()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, Lnox;->a:Lnkf;

    .line 13
    .line 14
    iget-object v1, p0, Lnox;->b:Lniy;

    .line 15
    .line 16
    iget-object v2, p0, Lnox;->c:Lnoz;

    .line 17
    .line 18
    iget-object v2, v2, Lnoz;->a:Lnkf;

    .line 19
    .line 20
    if-eqz v2, :cond_0

    .line 21
    .line 22
    new-instance v1, Lniy;

    .line 23
    .line 24
    invoke-direct {v1}, Lniy;-><init>()V

    .line 25
    .line 26
    .line 27
    move-object v0, v2

    .line 28
    :cond_0
    :try_start_0
    iget-object v2, p0, Lnox;->c:Lnoz;

    .line 29
    .line 30
    iget-object v2, v2, Lnoz;->c:Logl;

    .line 31
    .line 32
    invoke-virtual {v2, v0, v1}, Logl;->ad(Lnkf;Lniy;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    iget-object p0, p0, Lnox;->c:Lnoz;

    .line 36
    .line 37
    iget-object p0, p0, Lnoz;->b:Lnpa;

    .line 38
    .line 39
    iget-object p0, p0, Lnpa;->d:Lnoq;

    .line 40
    .line 41
    invoke-virtual {v0}, Lnkf;->h()Z

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    invoke-virtual {p0, v0}, Lnoq;->a(Z)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :catchall_0
    move-exception v1

    .line 50
    iget-object p0, p0, Lnox;->c:Lnoz;

    .line 51
    .line 52
    iget-object p0, p0, Lnoz;->b:Lnpa;

    .line 53
    .line 54
    iget-object p0, p0, Lnpa;->d:Lnoq;

    .line 55
    .line 56
    invoke-virtual {v0}, Lnkf;->h()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {p0, v0}, Lnoq;->a(Z)V

    .line 61
    .line 62
    .line 63
    throw v1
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
