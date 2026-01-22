.class public final synthetic Lieg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Lieg;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lieg;->a:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, Lieg;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    const-string v2, "DownloaderCallbackImpl"

    .line 7
    .line 8
    if-eq v0, v1, :cond_2

    .line 9
    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq v0, v1, :cond_1

    .line 12
    .line 13
    check-cast p1, Lhvy;

    .line 14
    .line 15
    if-nez p1, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lieg;->a:Ljava/lang/Object;

    .line 18
    .line 19
    const-string p1, "%s: Shared file not found, newFileKey = %s"

    .line 20
    .line 21
    invoke-static {p1, v2, p0}, Liey;->e(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    invoke-static {}, Lhuu;->a()Lkob;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    sget-object p1, Lhut;->w:Lhut;

    .line 29
    .line 30
    iput-object p1, p0, Lkob;->d:Ljava/lang/Object;

    .line 31
    .line 32
    invoke-virtual {p0}, Lkob;->a()Lhuu;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    invoke-static {p1}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 42
    .line 43
    .line 44
    move-result-object p0

    .line 45
    :goto_0
    return-object p0

    .line 46
    :cond_1
    check-cast p1, Ljava/lang/Void;

    .line 47
    .line 48
    iget-object p0, p0, Lieg;->a:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, Ljava/lang/Throwable;

    .line 51
    .line 52
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 53
    .line 54
    .line 55
    move-result-object p0

    .line 56
    return-object p0

    .line 57
    :cond_2
    check-cast p1, Ljava/lang/Boolean;

    .line 58
    .line 59
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    .line 61
    .line 62
    move-result p1

    .line 63
    if-nez p1, :cond_3

    .line 64
    .line 65
    iget-object p0, p0, Lieg;->a:Ljava/lang/Object;

    .line 66
    .line 67
    const-string p1, "%s: Unable to write back download info for file entry with %s"

    .line 68
    .line 69
    invoke-static {p1, v2, p0}, Liey;->e(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    invoke-static {}, Lhuu;->a()Lkob;

    .line 73
    .line 74
    .line 75
    move-result-object p0

    .line 76
    sget-object p1, Lhut;->I:Lhut;

    .line 77
    .line 78
    iput-object p1, p0, Lkob;->d:Ljava/lang/Object;

    .line 79
    .line 80
    invoke-virtual {p0}, Lkob;->a()Lhuu;

    .line 81
    .line 82
    .line 83
    move-result-object p0

    .line 84
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    sget-object p0, Lmai;->a:Lman;

    .line 90
    .line 91
    :goto_1
    return-object p0

    .line 92
    :cond_4
    check-cast p1, Ljava/io/IOException;

    .line 93
    .line 94
    iget-object p0, p0, Lieg;->a:Ljava/lang/Object;

    .line 95
    .line 96
    check-cast p0, Lhuu;

    .line 97
    .line 98
    invoke-virtual {p0, p1}, Lhuu;->addSuppressed(Ljava/lang/Throwable;)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Lmai;->a:Lman;

    .line 102
    .line 103
    return-object p0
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
