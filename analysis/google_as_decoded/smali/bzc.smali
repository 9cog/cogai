.class public final Lbzc;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbrj;


# instance fields
.field final synthetic a:Lbzb;


# direct methods
.method public constructor <init>(Lbzb;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lbzc;->a:Lbzb;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final a()Lbri;
    .locals 4

    .line 1
    iget-object v0, p0, Lbzc;->a:Lbzb;

    .line 2
    .line 3
    iget-object v1, v0, Lbzb;->h:Lolm;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-static {v1}, Lokl;->o(Lolm;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    iput-object v1, v0, Lbzb;->h:Lolm;

    .line 12
    .line 13
    iget-object v2, v0, Lbzb;->g:Lobx;

    .line 14
    .line 15
    invoke-interface {v2}, Lobx;->a()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Ljcm;

    .line 20
    .line 21
    if-eqz v2, :cond_1

    .line 22
    .line 23
    iget-object v1, v0, Lbzb;->d:Lokh;

    .line 24
    .line 25
    new-instance v3, Lbza;

    .line 26
    .line 27
    invoke-direct {v3, v0}, Lbza;-><init>(Lbzb;)V

    .line 28
    .line 29
    .line 30
    invoke-interface {v2, v1, v3}, Ljcm;->a(Lokh;Loft;)Lolm;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    :cond_1
    iput-object v1, v0, Lbzb;->h:Lolm;

    .line 35
    .line 36
    iget-object p0, p0, Lbzc;->a:Lbzb;

    .line 37
    .line 38
    sget-object v0, Lbrm;->p:Lbrm;

    .line 39
    .line 40
    new-instance v1, Lbzl;

    .line 41
    .line 42
    invoke-direct {v1, p0}, Lbzl;-><init>(Lbyt;)V

    .line 43
    .line 44
    .line 45
    const/4 p0, 0x3

    .line 46
    new-array p0, p0, [Ldyt;

    .line 47
    .line 48
    const/4 v2, 0x0

    .line 49
    sget-object v3, Lbzm;->a:Ldyt;

    .line 50
    .line 51
    aput-object v3, p0, v2

    .line 52
    .line 53
    const/4 v2, 0x1

    .line 54
    sget-object v3, Lbzm;->b:Ldyt;

    .line 55
    .line 56
    aput-object v3, p0, v2

    .line 57
    .line 58
    const/4 v2, 0x2

    .line 59
    sget-object v3, Lbzm;->c:Ldyt;

    .line 60
    .line 61
    aput-object v3, p0, v2

    .line 62
    .line 63
    invoke-static {v0, v1, p0}, Leqr;->c(Lbrm;Lbqk;[Ldyt;)Lbrj;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    invoke-interface {p0}, Lbrj;->a()Lbri;

    .line 68
    .line 69
    .line 70
    move-result-object p0

    .line 71
    return-object p0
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

.method public final b()Lbrm;
    .locals 0

    .line 1
    sget-object p0, Lbrm;->p:Lbrm;

    .line 2
    .line 3
    return-object p0
    .line 4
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
