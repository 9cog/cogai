.class final Lnut;
.super Lnii;
.source "PG"


# instance fields
.field public final f:Lnia;

.field public g:Lngi;

.field private h:Lnif;


# direct methods
.method public constructor <init>(Lnia;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lnii;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lngi;->d:Lngi;

    .line 5
    .line 6
    iput-object v0, p0, Lnut;->g:Lngi;

    .line 7
    .line 8
    iput-object p1, p0, Lnut;->f:Lnia;

    .line 9
    .line 10
    return-void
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
.end method


# virtual methods
.method public final a(Lnie;)Lnkf;
    .locals 4

    .line 1
    iget-object v0, p1, Lnie;->a:Ljava/util/List;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_2

    .line 8
    .line 9
    iget-object p1, p1, Lnie;->c:Ljava/lang/Object;

    .line 10
    .line 11
    instance-of v1, p1, Lnup;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    check-cast p1, Lnup;

    .line 16
    .line 17
    iget-object v1, p1, Lnup;->a:Ljava/lang/Boolean;

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    new-instance v1, Ljava/util/ArrayList;

    .line 28
    .line 29
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 30
    .line 31
    .line 32
    iget-object p1, p1, Lnup;->b:Ljava/lang/Long;

    .line 33
    .line 34
    new-instance p1, Ljava/util/Random;

    .line 35
    .line 36
    invoke-direct {p1}, Ljava/util/Random;-><init>()V

    .line 37
    .line 38
    .line 39
    invoke-static {v1, p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;Ljava/util/Random;)V

    .line 40
    .line 41
    .line 42
    move-object v0, v1

    .line 43
    :cond_0
    iget-object p1, p0, Lnut;->h:Lnif;

    .line 44
    .line 45
    if-nez p1, :cond_1

    .line 46
    .line 47
    iget-object p1, p0, Lnut;->f:Lnia;

    .line 48
    .line 49
    new-instance v1, Lnhv;

    .line 50
    .line 51
    invoke-direct {v1}, Lnhv;-><init>()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v1, v0}, Lnhv;->c(Ljava/util/List;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1}, Lnhv;->a()Lnhx;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {p1, v0}, Lnia;->b(Lnhx;)Lnif;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    new-instance v0, Lnuo;

    .line 66
    .line 67
    invoke-direct {v0, p0, p1}, Lnuo;-><init>(Lnut;Lnif;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v0}, Lnif;->c(Lnih;)V

    .line 71
    .line 72
    .line 73
    iput-object p1, p0, Lnut;->h:Lnif;

    .line 74
    .line 75
    sget-object v0, Lngi;->a:Lngi;

    .line 76
    .line 77
    new-instance v1, Lnuq;

    .line 78
    .line 79
    invoke-static {p1}, Lnic;->c(Lnif;)Lnic;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-direct {v1, v2}, Lnuq;-><init>(Lnic;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0, v0, v1}, Lnut;->f(Lngi;Lnig;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p1}, Lnif;->a()V

    .line 90
    .line 91
    .line 92
    goto :goto_0

    .line 93
    :cond_1
    invoke-virtual {p1, v0}, Lnif;->d(Ljava/util/List;)V

    .line 94
    .line 95
    .line 96
    :goto_0
    sget-object p0, Lnkf;->b:Lnkf;

    .line 97
    .line 98
    return-object p0

    .line 99
    :cond_2
    iget-object v0, p1, Lnie;->a:Ljava/util/List;

    .line 100
    .line 101
    sget-object v1, Lnkf;->k:Lnkf;

    .line 102
    .line 103
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iget-object p1, p1, Lnie;->b:Lnfs;

    .line 108
    .line 109
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object p1

    .line 113
    new-instance v2, Ljava/lang/StringBuilder;

    .line 114
    .line 115
    const-string v3, "NameResolver returned no usable address. addrs="

    .line 116
    .line 117
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    .line 122
    .line 123
    const-string v0, ", attrs="

    .line 124
    .line 125
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {v1, p1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 136
    .line 137
    .line 138
    move-result-object p1

    .line 139
    invoke-virtual {p0, p1}, Lnut;->b(Lnkf;)V

    .line 140
    .line 141
    .line 142
    return-object p1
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

.method public final b(Lnkf;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lnut;->h:Lnif;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lnif;->b()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lnut;->h:Lnif;

    .line 10
    .line 11
    :cond_0
    sget-object v0, Lngi;->c:Lngi;

    .line 12
    .line 13
    new-instance v1, Lnuq;

    .line 14
    .line 15
    invoke-static {p1}, Lnic;->b(Lnkf;)Lnic;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v1, p1}, Lnuq;-><init>(Lnic;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, v0, v1}, Lnut;->f(Lngi;Lnig;)V

    .line 23
    .line 24
    .line 25
    return-void
.end method

.method public final d()V
    .locals 0

    .line 1
    iget-object p0, p0, Lnut;->h:Lnif;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lnif;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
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
.end method

.method public final e()V
    .locals 0

    .line 1
    iget-object p0, p0, Lnut;->h:Lnif;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lnif;->b()V

    .line 6
    .line 7
    .line 8
    :cond_0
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
.end method

.method public final f(Lngi;Lnig;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnut;->g:Lngi;

    .line 2
    .line 3
    iget-object p0, p0, Lnut;->f:Lnia;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lnia;->f(Lngi;Lnig;)V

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
.end method
