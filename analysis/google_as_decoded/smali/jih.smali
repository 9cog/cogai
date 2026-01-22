.class public final synthetic Ljih;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    check-cast p1, Ljhg;

    .line 2
    .line 3
    iget p0, p1, Ljhg;->a:I

    .line 4
    .line 5
    const/16 v0, 0x734a

    .line 6
    .line 7
    if-ne p0, v0, :cond_2

    .line 8
    .line 9
    sget-object p0, Ljhk;->a:Ljhk;

    .line 10
    .line 11
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    sget-object p1, Ljhi;->a:Ljhi;

    .line 16
    .line 17
    invoke-virtual {p1}, Lmnz;->createBuilder()Lmns;

    .line 18
    .line 19
    .line 20
    move-result-object p1

    .line 21
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 22
    .line 23
    .line 24
    move-result-wide v0

    .line 25
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 26
    .line 27
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 32
    .line 33
    invoke-virtual {p1}, Lmns;->o()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v2, p1, Lmns;->b:Lmnz;

    .line 37
    .line 38
    check-cast v2, Ljhi;

    .line 39
    .line 40
    iget v3, v2, Ljhi;->b:I

    .line 41
    .line 42
    or-int/lit8 v3, v3, 0x8

    .line 43
    .line 44
    iput v3, v2, Ljhi;->b:I

    .line 45
    .line 46
    iput-wide v0, v2, Ljhi;->c:J

    .line 47
    .line 48
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 49
    .line 50
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 51
    .line 52
    .line 53
    move-result v0

    .line 54
    if-nez v0, :cond_1

    .line 55
    .line 56
    invoke-virtual {p0}, Lmns;->o()V

    .line 57
    .line 58
    .line 59
    :cond_1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 60
    .line 61
    check-cast v0, Ljhk;

    .line 62
    .line 63
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    check-cast p1, Ljhi;

    .line 68
    .line 69
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 70
    .line 71
    .line 72
    iput-object p1, v0, Ljhk;->c:Ljhi;

    .line 73
    .line 74
    iget p1, v0, Ljhk;->b:I

    .line 75
    .line 76
    or-int/lit8 p1, p1, 0x1

    .line 77
    .line 78
    iput p1, v0, Ljhk;->b:I

    .line 79
    .line 80
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    check-cast p0, Ljhk;

    .line 85
    .line 86
    return-object p0

    .line 87
    :cond_2
    throw p1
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
