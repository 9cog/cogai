.class final Lmeg;
.super Lmdp;
.source "PG"


# instance fields
.field final synthetic c:Lmei;


# direct methods
.method public constructor <init>(Lmei;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lmeg;->c:Lmei;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lmdp;-><init>(Lmei;)V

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
.method public final bridge synthetic a()Lmdl;
    .locals 4

    .line 1
    invoke-super {p0}, Lmdp;->j()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lmeg;->c:Lmei;

    .line 5
    .line 6
    iget-object v0, v0, Lmei;->d:Lmef;

    .line 7
    .line 8
    const-string v1, "Success"

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lmef;->a(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lmeg;->c:Lmei;

    .line 14
    .line 15
    new-instance v1, Lmeo;

    .line 16
    .line 17
    iget-object v2, v0, Lmei;->f:Lmeu;

    .line 18
    .line 19
    invoke-direct {v1, v2}, Lmeo;-><init>(Lmeu;)V

    .line 20
    .line 21
    .line 22
    iget-object v0, v0, Lmei;->a:Lmbc;

    .line 23
    .line 24
    invoke-virtual {v0, v1}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    sget-object v0, Llwk;->a:Llwk;

    .line 28
    .line 29
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    sget-object v1, Llwi;->a:Llwi;

    .line 34
    .line 35
    invoke-virtual {v1}, Lmnz;->createBuilder()Lmns;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    sget-object v2, Llwh;->a:Llwh;

    .line 40
    .line 41
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 42
    .line 43
    invoke-virtual {v3}, Lmnz;->isMutable()Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    if-nez v3, :cond_0

    .line 48
    .line 49
    invoke-virtual {v1}, Lmns;->o()V

    .line 50
    .line 51
    .line 52
    :cond_0
    iget-object v3, v1, Lmns;->b:Lmnz;

    .line 53
    .line 54
    check-cast v3, Llwi;

    .line 55
    .line 56
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    iput-object v2, v3, Llwi;->c:Ljava/lang/Object;

    .line 60
    .line 61
    const/4 v2, 0x1

    .line 62
    iput v2, v3, Llwi;->b:I

    .line 63
    .line 64
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 65
    .line 66
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 67
    .line 68
    .line 69
    move-result v2

    .line 70
    if-nez v2, :cond_1

    .line 71
    .line 72
    invoke-virtual {v0}, Lmns;->o()V

    .line 73
    .line 74
    .line 75
    :cond_1
    iget-object v2, p0, Lmeg;->c:Lmei;

    .line 76
    .line 77
    iget-object v3, v0, Lmns;->b:Lmnz;

    .line 78
    .line 79
    check-cast v3, Llwk;

    .line 80
    .line 81
    invoke-virtual {v1}, Lmns;->j()Lmnz;

    .line 82
    .line 83
    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Llwi;

    .line 86
    .line 87
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    iput-object v1, v3, Llwk;->d:Ljava/lang/Object;

    .line 91
    .line 92
    const/4 v1, 0x7

    .line 93
    iput v1, v3, Llwk;->c:I

    .line 94
    .line 95
    invoke-virtual {v2, v0}, Lmei;->h(Lmns;)V

    .line 96
    .line 97
    .line 98
    iget-object p0, p0, Lmeg;->c:Lmei;

    .line 99
    .line 100
    iget-object v0, p0, Lmei;->g:Lmen;

    .line 101
    .line 102
    iget-object p0, p0, Lmei;->f:Lmeu;

    .line 103
    .line 104
    invoke-interface {v0, p0}, Lmen;->d(Lmeu;)V

    .line 105
    .line 106
    .line 107
    const/4 p0, 0x0

    .line 108
    return-object p0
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

.method public final c()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Success"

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

.method public final e()Llwb;
    .locals 0

    .line 1
    sget-object p0, Llwb;->i:Llwb;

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
