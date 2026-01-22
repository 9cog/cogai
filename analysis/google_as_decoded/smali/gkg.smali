.class public final synthetic Lgkg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljkw;


# direct methods
.method public synthetic constructor <init>(Ljkw;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgkg;->a:Ljkw;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    check-cast p1, Ljava/lang/String;

    .line 2
    .line 3
    sget-object v0, Lgkj;->a:Llph;

    .line 4
    .line 5
    sget-object v0, Lgkk;->a:Lgkk;

    .line 6
    .line 7
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iget-object p0, p0, Lgkg;->a:Ljkw;

    .line 12
    .line 13
    iget-object v1, p0, Ljkw;->a:Ljava/util/Locale;

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 20
    .line 21
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lmns;->o()V

    .line 28
    .line 29
    .line 30
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 31
    .line 32
    move-object v3, v2

    .line 33
    check-cast v3, Lgkk;

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    iget v4, v3, Lgkk;->b:I

    .line 39
    .line 40
    or-int/lit8 v4, v4, 0x1

    .line 41
    .line 42
    iput v4, v3, Lgkk;->b:I

    .line 43
    .line 44
    iput-object v1, v3, Lgkk;->c:Ljava/lang/String;

    .line 45
    .line 46
    iget v1, p0, Ljkw;->b:I

    .line 47
    .line 48
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 49
    .line 50
    .line 51
    move-result v2

    .line 52
    if-nez v2, :cond_1

    .line 53
    .line 54
    invoke-virtual {v0}, Lmns;->o()V

    .line 55
    .line 56
    .line 57
    :cond_1
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 58
    .line 59
    move-object v3, v2

    .line 60
    check-cast v3, Lgkk;

    .line 61
    .line 62
    iget v4, v3, Lgkk;->b:I

    .line 63
    .line 64
    or-int/lit8 v4, v4, 0x2

    .line 65
    .line 66
    iput v4, v3, Lgkk;->b:I

    .line 67
    .line 68
    iput v1, v3, Lgkk;->d:I

    .line 69
    .line 70
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-nez v1, :cond_2

    .line 75
    .line 76
    invoke-virtual {v0}, Lmns;->o()V

    .line 77
    .line 78
    .line 79
    :cond_2
    iget-object v1, v0, Lmns;->b:Lmnz;

    .line 80
    .line 81
    move-object v2, v1

    .line 82
    check-cast v2, Lgkk;

    .line 83
    .line 84
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    iget v3, v2, Lgkk;->b:I

    .line 88
    .line 89
    or-int/lit8 v3, v3, 0x4

    .line 90
    .line 91
    iput v3, v2, Lgkk;->b:I

    .line 92
    .line 93
    iput-object p1, v2, Lgkk;->e:Ljava/lang/String;

    .line 94
    .line 95
    iget-wide v2, p0, Ljkw;->e:J

    .line 96
    .line 97
    invoke-virtual {v1}, Lmnz;->isMutable()Z

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    if-nez p1, :cond_3

    .line 102
    .line 103
    invoke-virtual {v0}, Lmns;->o()V

    .line 104
    .line 105
    .line 106
    :cond_3
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 107
    .line 108
    check-cast p1, Lgkk;

    .line 109
    .line 110
    iget v1, p1, Lgkk;->b:I

    .line 111
    .line 112
    or-int/lit8 v1, v1, 0x8

    .line 113
    .line 114
    iput v1, p1, Lgkk;->b:I

    .line 115
    .line 116
    iput-wide v2, p1, Lgkk;->f:J

    .line 117
    .line 118
    invoke-virtual {p0}, Ljkw;->c()Z

    .line 119
    .line 120
    .line 121
    move-result p0

    .line 122
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 123
    .line 124
    invoke-virtual {p1}, Lmnz;->isMutable()Z

    .line 125
    .line 126
    .line 127
    move-result p1

    .line 128
    if-nez p1, :cond_4

    .line 129
    .line 130
    invoke-virtual {v0}, Lmns;->o()V

    .line 131
    .line 132
    .line 133
    :cond_4
    iget-object p1, v0, Lmns;->b:Lmnz;

    .line 134
    .line 135
    check-cast p1, Lgkk;

    .line 136
    .line 137
    iget v1, p1, Lgkk;->b:I

    .line 138
    .line 139
    or-int/lit8 v1, v1, 0x10

    .line 140
    .line 141
    iput v1, p1, Lgkk;->b:I

    .line 142
    .line 143
    iput-boolean p0, p1, Lgkk;->g:Z

    .line 144
    .line 145
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    check-cast p0, Lgkk;

    .line 150
    .line 151
    return-object p0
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
