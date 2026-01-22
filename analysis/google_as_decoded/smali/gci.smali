.class public final synthetic Lgci;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lfrm;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lfrm;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgci;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lgci;->b:Lfrm;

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
.method public final run()V
    .locals 5

    .line 1
    sget-object v0, Lfmz;->a:Lfmz;

    .line 2
    .line 3
    invoke-virtual {v0}, Lmnz;->createBuilder()Lmns;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lfmw;->a:Lfmw;

    .line 8
    .line 9
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 10
    .line 11
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Lmns;->o()V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 21
    .line 22
    move-object v3, v2

    .line 23
    check-cast v3, Lfmz;

    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    iput-object v1, v3, Lfmz;->d:Ljava/lang/Object;

    .line 29
    .line 30
    const/4 v1, 0x5

    .line 31
    iput v1, v3, Lfmz;->c:I

    .line 32
    .line 33
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Lmns;->o()V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object v1, p0, Lgci;->b:Lfrm;

    .line 43
    .line 44
    iget-object p0, p0, Lgci;->a:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 47
    .line 48
    move-object v3, v2

    .line 49
    check-cast v3, Lfmz;

    .line 50
    .line 51
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    iget v4, v3, Lfmz;->b:I

    .line 55
    .line 56
    or-int/lit8 v4, v4, 0x8

    .line 57
    .line 58
    iput v4, v3, Lfmz;->b:I

    .line 59
    .line 60
    iput-object p0, v3, Lfmz;->g:Ljava/lang/String;

    .line 61
    .line 62
    iget-object p0, v1, Lfrm;->b:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 65
    .line 66
    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_2

    .line 69
    .line 70
    invoke-virtual {v0}, Lmns;->o()V

    .line 71
    .line 72
    .line 73
    :cond_2
    iget-object v2, v0, Lmns;->b:Lmnz;

    .line 74
    .line 75
    move-object v3, v2

    .line 76
    check-cast v3, Lfmz;

    .line 77
    .line 78
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    iget v4, v3, Lfmz;->b:I

    .line 82
    .line 83
    or-int/lit8 v4, v4, 0x2

    .line 84
    .line 85
    iput v4, v3, Lfmz;->b:I

    .line 86
    .line 87
    iput-object p0, v3, Lfmz;->e:Ljava/lang/String;

    .line 88
    .line 89
    iget-wide v3, v1, Lfrm;->c:J

    .line 90
    .line 91
    invoke-virtual {v2}, Lmnz;->isMutable()Z

    .line 92
    .line 93
    .line 94
    move-result p0

    .line 95
    if-nez p0, :cond_3

    .line 96
    .line 97
    invoke-virtual {v0}, Lmns;->o()V

    .line 98
    .line 99
    .line 100
    :cond_3
    iget-object p0, v0, Lmns;->b:Lmnz;

    .line 101
    .line 102
    check-cast p0, Lfmz;

    .line 103
    .line 104
    iget v1, p0, Lfmz;->b:I

    .line 105
    .line 106
    or-int/lit8 v1, v1, 0x4

    .line 107
    .line 108
    iput v1, p0, Lfmz;->b:I

    .line 109
    .line 110
    iput-wide v3, p0, Lfmz;->f:J

    .line 111
    .line 112
    invoke-virtual {v0}, Lmns;->j()Lmnz;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    check-cast p0, Lfmz;

    .line 117
    .line 118
    return-void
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
