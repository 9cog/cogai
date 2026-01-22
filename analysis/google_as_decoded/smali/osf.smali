.class public final Losf;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ljava/lang/String;

.field public static final b:J

.field public static final c:I

.field public static final d:I

.field public static final e:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    const-string v0, "kotlinx.coroutines.scheduler.default.name"

    .line 2
    .line 3
    invoke-static {v0}, Lors;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "DefaultDispatcher"

    .line 10
    .line 11
    :cond_0
    sput-object v0, Losf;->a:Ljava/lang/String;

    .line 12
    .line 13
    const-string v0, "kotlinx.coroutines.scheduler.resolution.ns"

    .line 14
    .line 15
    const-wide/32 v1, 0x186a0

    .line 16
    .line 17
    .line 18
    invoke-static {v0, v1, v2}, Lokl;->C(Ljava/lang/String;J)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    sput-wide v0, Losf;->b:J

    .line 23
    .line 24
    sget v0, Lors;->a:I

    .line 25
    .line 26
    const/4 v1, 0x2

    .line 27
    invoke-static {v0, v1}, Logl;->i(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/4 v1, 0x1

    .line 32
    const/16 v2, 0x8

    .line 33
    .line 34
    const-string v3, "kotlinx.coroutines.scheduler.core.pool.size"

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    invoke-static {v3, v0, v1, v4, v2}, Lokl;->B(Ljava/lang/String;IIII)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    sput v0, Losf;->c:I

    .line 42
    .line 43
    const v0, 0x1ffffe

    .line 44
    .line 45
    .line 46
    const/4 v1, 0x4

    .line 47
    const-string v2, "kotlinx.coroutines.scheduler.max.pool.size"

    .line 48
    .line 49
    invoke-static {v2, v0, v4, v0, v1}, Lokl;->B(Ljava/lang/String;IIII)I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    sput v0, Losf;->d:I

    .line 54
    .line 55
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 56
    .line 57
    const-wide/16 v1, 0x3c

    .line 58
    .line 59
    const-string v3, "kotlinx.coroutines.scheduler.keep.alive.sec"

    .line 60
    .line 61
    invoke-static {v3, v1, v2}, Lokl;->C(Ljava/lang/String;J)J

    .line 62
    .line 63
    .line 64
    move-result-wide v1

    .line 65
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    .line 66
    .line 67
    .line 68
    move-result-wide v0

    .line 69
    sput-wide v0, Losf;->e:J

    .line 70
    .line 71
    return-void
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
