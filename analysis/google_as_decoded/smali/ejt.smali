.class public final Lejt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lejd;


# static fields
.field private static final a:Llph;


# instance fields
.field private final b:Lnco;

.field private final c:Lhdy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    sget-object v0, Lilj;->d:Llph;

    .line 2
    .line 3
    sput-object v0, Lejt;->a:Llph;

    .line 4
    .line 5
    return-void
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

.method public constructor <init>(Lhdy;Lnco;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lejt;->b:Lnco;

    .line 5
    .line 6
    iput-object p1, p0, Lejt;->c:Lhdy;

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
.method public final a(Llwl;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lejt;->c:Lhdy;

    .line 2
    .line 3
    invoke-interface {v0}, Lhdy;->f()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lgnm;

    .line 8
    .line 9
    iget-boolean v0, v0, Lgnm;->G:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lejt;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {p0}, Llns;->d()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    check-cast p0, Llpe;

    .line 20
    .line 21
    const-string p1, "log"

    .line 22
    .line 23
    const/16 v0, 0x1d

    .line 24
    .line 25
    const-string v1, "com/google/android/apps/miphone/aiai/common/pir/logging/impl/ClearcutPirEventLogger"

    .line 26
    .line 27
    const-string v2, "ClearcutPirEventLogger.java"

    .line 28
    .line 29
    invoke-interface {p0, v1, p1, v0, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string p1, "Clearcut logging is disabled, skipping."

    .line 36
    .line 37
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_0
    iget-object p0, p0, Lejt;->b:Lnco;

    .line 42
    .line 43
    invoke-interface {p0}, Lnco;->a()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    check-cast p0, Ldor;

    .line 48
    .line 49
    sget-object p0, Lfmz;->a:Lfmz;

    .line 50
    .line 51
    invoke-virtual {p0}, Lmnz;->createBuilder()Lmns;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 56
    .line 57
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_1

    .line 62
    .line 63
    invoke-virtual {p0}, Lmns;->o()V

    .line 64
    .line 65
    .line 66
    :cond_1
    iget-object v0, p0, Lmns;->b:Lmnz;

    .line 67
    .line 68
    check-cast v0, Lfmz;

    .line 69
    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    iput-object p1, v0, Lfmz;->d:Ljava/lang/Object;

    .line 74
    .line 75
    const/16 p1, 0xb

    .line 76
    .line 77
    iput p1, v0, Lfmz;->c:I

    .line 78
    .line 79
    invoke-virtual {p0}, Lmns;->j()Lmnz;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    check-cast p0, Lfmz;

    .line 84
    .line 85
    return-void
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
