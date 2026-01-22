.class public final synthetic Lgdl;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field private final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgdl;->a:I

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .line 1
    iget p0, p0, Lgdl;->a:I

    .line 2
    .line 3
    const-string v0, "com/google/android/apps/miphone/aiai/screencontent/screenmanager/impl/ScreenProcessorManagerImpl"

    .line 4
    .line 5
    const-string v1, "ScreenProcessorManagerImpl.java"

    .line 6
    .line 7
    if-eqz p0, :cond_1

    .line 8
    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eq p0, v2, :cond_0

    .line 12
    .line 13
    check-cast p1, Ljava/util/concurrent/TimeoutException;

    .line 14
    .line 15
    sget-object p0, Lgdt;->a:Llph;

    .line 16
    .line 17
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Llpe;

    .line 22
    .line 23
    const-string p1, "getBitmapFuture"

    .line 24
    .line 25
    const/16 v2, 0x33c

    .line 26
    .line 27
    invoke-interface {p0, v0, p1, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    check-cast p0, Llpe;

    .line 32
    .line 33
    const-string p1, "Timed out waiting for Bitmap to be updated."

    .line 34
    .line 35
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 36
    .line 37
    .line 38
    return-object v3

    .line 39
    :cond_0
    check-cast p1, Ljava/util/concurrent/CancellationException;

    .line 40
    .line 41
    sget-object p0, Lgdt;->a:Llph;

    .line 42
    .line 43
    return-object v3

    .line 44
    :cond_1
    check-cast p1, Ljava/util/concurrent/TimeoutException;

    .line 45
    .line 46
    sget-object p0, Lgdt;->a:Llph;

    .line 47
    .line 48
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    check-cast p0, Llpe;

    .line 53
    .line 54
    const-string p1, "getScreenContentFuture"

    .line 55
    .line 56
    const/16 v2, 0x307

    .line 57
    .line 58
    invoke-interface {p0, v0, p1, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 59
    .line 60
    .line 61
    move-result-object p0

    .line 62
    check-cast p0, Llpe;

    .line 63
    .line 64
    const-string p1, "Chips Timed out waiting for ScreenContent to be ready."

    .line 65
    .line 66
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 67
    .line 68
    .line 69
    sget-object p0, Leka;->a:Leka;

    .line 70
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
