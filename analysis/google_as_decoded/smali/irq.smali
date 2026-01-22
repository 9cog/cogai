.class public final synthetic Lirq;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Liru;

.field public final synthetic b:Losh;


# direct methods
.method public synthetic constructor <init>(Losh;Liru;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lirq;->b:Losh;

    .line 5
    .line 6
    iput-object p2, p0, Lirq;->a:Liru;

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
.method public final a(Ljava/lang/Object;)Lman;
    .locals 9

    .line 1
    iget-object v0, p0, Lirq;->a:Liru;

    .line 2
    .line 3
    iget-object v1, v0, Liru;->a:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p1, Link;

    .line 6
    .line 7
    check-cast v1, Lirl;

    .line 8
    .line 9
    invoke-virtual {v1}, Lirl;->d()Liny;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Liny;->f()Lino;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Lino;->o()Lily;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1}, Lino;->k()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v2, v1}, Liln;->a(Lily;Ljava/lang/String;)Lily;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    iget-object p0, p0, Lirq;->b:Losh;

    .line 30
    .line 31
    iget-object v3, p0, Losh;->e:Ljava/lang/Object;

    .line 32
    .line 33
    check-cast v3, Lips;

    .line 34
    .line 35
    invoke-virtual {v3, v1}, Lips;->a(Lily;)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const-string v4, "fetchOnePackMaybeRetry"

    .line 40
    .line 41
    const-string v5, "com/google/android/libraries/micore/superpacks/packs/FetchPipeline"

    .line 42
    .line 43
    const-string v6, "FetchPipeline.java"

    .line 44
    .line 45
    const/4 v7, 0x2

    .line 46
    if-gt v3, v7, :cond_0

    .line 47
    .line 48
    sget-object p1, Lilj;->c:Llph;

    .line 49
    .line 50
    invoke-virtual {p1}, Llns;->f()Lloq;

    .line 51
    .line 52
    .line 53
    move-result-object p1

    .line 54
    check-cast p1, Llpe;

    .line 55
    .line 56
    const/16 v8, 0x13f

    .line 57
    .line 58
    invoke-interface {p1, v5, v4, v8, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Llpe;

    .line 63
    .line 64
    invoke-virtual {v2}, Lily;->e()Ljava/lang/String;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object v4

    .line 76
    const-string v5, "Retrying fetching pack %s after validation failure, counts: %d, maxAllowed: %d"

    .line 77
    .line 78
    invoke-interface {p1, v5, v2, v3, v4}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    iget-object p1, p0, Losh;->e:Ljava/lang/Object;

    .line 82
    .line 83
    sget-object v2, Lits;->f:Lits;

    .line 84
    .line 85
    check-cast p1, Lips;

    .line 86
    .line 87
    const/4 v3, 0x0

    .line 88
    invoke-virtual {p1, v1, v2, v3}, Lips;->r(Lily;Lits;Z)Z

    .line 89
    .line 90
    .line 91
    invoke-virtual {p0, v0}, Losh;->f(Liru;)Lman;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    goto :goto_0

    .line 96
    :cond_0
    sget-object p0, Lilj;->c:Llph;

    .line 97
    .line 98
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object p0

    .line 102
    check-cast p0, Llpe;

    .line 103
    .line 104
    const/16 v0, 0x14e

    .line 105
    .line 106
    invoke-interface {p0, v5, v4, v0, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object p0

    .line 110
    check-cast p0, Llpe;

    .line 111
    .line 112
    invoke-virtual {v2}, Lily;->e()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    const-string v1, "Max validation retry count of %d met for pack %s, failing fetch"

    .line 117
    .line 118
    invoke-interface {p0, v1, v3, v0}, Llpe;->z(Ljava/lang/String;ILjava/lang/Object;)V

    .line 119
    .line 120
    .line 121
    invoke-static {p1}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 122
    .line 123
    .line 124
    move-result-object p0

    .line 125
    :goto_0
    return-object p0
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
