.class public final Lbno;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llob;


# instance fields
.field public final b:Landroid/app/usage/UsageStatsManager;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "com/google/android/apps/miphone/aiai/actions/ranking/impl/UsageStatsManagerWrapperImpl"

    .line 2
    .line 3
    invoke-static {v0}, Llob;->m(Ljava/lang/String;)Llob;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lbno;->a:Llob;

    .line 8
    .line 9
    return-void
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

.method public constructor <init>(Landroid/app/usage/UsageStatsManager;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lbno;->b:Landroid/app/usage/UsageStatsManager;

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
.method public final a(JJ)Ljava/util/List;
    .locals 10

    .line 1
    iget-object v0, p0, Lbno;->b:Landroid/app/usage/UsageStatsManager;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    move-wide v2, p1

    .line 5
    move-wide v4, p3

    .line 6
    invoke-virtual/range {v0 .. v5}, Landroid/app/usage/UsageStatsManager;->queryUsageStats(IJJ)Ljava/util/List;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    new-instance p1, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    if-eqz p2, :cond_7

    .line 24
    .line 25
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    check-cast p2, Landroid/app/usage/UsageStats;

    .line 30
    .line 31
    new-instance p3, Lbmi;

    .line 32
    .line 33
    invoke-direct {p3}, Lbmi;-><init>()V

    .line 34
    .line 35
    .line 36
    const-string p4, ""

    .line 37
    .line 38
    invoke-virtual {p3, p4}, Lbmi;->d(Ljava/lang/String;)V

    .line 39
    .line 40
    .line 41
    const-wide/16 v0, 0x0

    .line 42
    .line 43
    invoke-virtual {p3, v0, v1}, Lbmi;->a(J)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p3, v0, v1}, Lbmi;->b(J)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p3, v0, v1}, Lbmi;->c(J)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p3, v0, v1}, Lbmi;->e(J)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p2}, Landroid/app/usage/UsageStats;->getPackageName()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object p4

    .line 59
    invoke-virtual {p3, p4}, Lbmi;->d(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p2}, Landroid/app/usage/UsageStats;->getLastTimeUsed()J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    invoke-virtual {p3, v0, v1}, Lbmi;->c(J)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p2}, Landroid/app/usage/UsageStats;->getTotalTimeInForeground()J

    .line 70
    .line 71
    .line 72
    move-result-wide v0

    .line 73
    invoke-virtual {p3, v0, v1}, Lbmi;->e(J)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p2}, Landroid/app/usage/UsageStats;->getFirstTimeStamp()J

    .line 77
    .line 78
    .line 79
    move-result-wide v0

    .line 80
    invoke-virtual {p3, v0, v1}, Lbmi;->a(J)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p2}, Landroid/app/usage/UsageStats;->getLastTimeStamp()J

    .line 84
    .line 85
    .line 86
    move-result-wide v0

    .line 87
    invoke-virtual {p3, v0, v1}, Lbmi;->b(J)V

    .line 88
    .line 89
    .line 90
    iget-byte p2, p3, Lbmi;->f:B

    .line 91
    .line 92
    const/16 p4, 0xf

    .line 93
    .line 94
    if-ne p2, p4, :cond_1

    .line 95
    .line 96
    iget-object v1, p3, Lbmi;->a:Ljava/lang/String;

    .line 97
    .line 98
    if-nez v1, :cond_0

    .line 99
    .line 100
    goto :goto_1

    .line 101
    :cond_0
    new-instance p2, Lbmj;

    .line 102
    .line 103
    iget-wide v2, p3, Lbmi;->b:J

    .line 104
    .line 105
    iget-wide v4, p3, Lbmi;->c:J

    .line 106
    .line 107
    iget-wide v6, p3, Lbmi;->d:J

    .line 108
    .line 109
    iget-wide v8, p3, Lbmi;->e:J

    .line 110
    .line 111
    move-object v0, p2

    .line 112
    invoke-direct/range {v0 .. v9}, Lbmj;-><init>(Ljava/lang/String;JJJJ)V

    .line 113
    .line 114
    .line 115
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :cond_1
    :goto_1
    new-instance p0, Ljava/lang/StringBuilder;

    .line 120
    .line 121
    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    .line 122
    .line 123
    .line 124
    iget-object p1, p3, Lbmi;->a:Ljava/lang/String;

    .line 125
    .line 126
    if-nez p1, :cond_2

    .line 127
    .line 128
    const-string p1, " packageName"

    .line 129
    .line 130
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 131
    .line 132
    .line 133
    :cond_2
    iget-byte p1, p3, Lbmi;->f:B

    .line 134
    .line 135
    and-int/lit8 p1, p1, 0x1

    .line 136
    .line 137
    if-nez p1, :cond_3

    .line 138
    .line 139
    const-string p1, " beginTimeStamp"

    .line 140
    .line 141
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    :cond_3
    iget-byte p1, p3, Lbmi;->f:B

    .line 145
    .line 146
    and-int/lit8 p1, p1, 0x2

    .line 147
    .line 148
    if-nez p1, :cond_4

    .line 149
    .line 150
    const-string p1, " endTimeStamp"

    .line 151
    .line 152
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    .line 154
    .line 155
    :cond_4
    iget-byte p1, p3, Lbmi;->f:B

    .line 156
    .line 157
    and-int/lit8 p1, p1, 0x4

    .line 158
    .line 159
    if-nez p1, :cond_5

    .line 160
    .line 161
    const-string p1, " lastTimeUsed"

    .line 162
    .line 163
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    .line 165
    .line 166
    :cond_5
    iget-byte p1, p3, Lbmi;->f:B

    .line 167
    .line 168
    and-int/lit8 p1, p1, 0x8

    .line 169
    .line 170
    if-nez p1, :cond_6

    .line 171
    .line 172
    const-string p1, " totalTimeInForeground"

    .line 173
    .line 174
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 178
    .line 179
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object p0

    .line 183
    const-string p2, "Missing required properties:"

    .line 184
    .line 185
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    move-result-object p0

    .line 189
    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 190
    .line 191
    .line 192
    throw p1

    .line 193
    :cond_7
    return-object p1
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method
