.class public final synthetic Ljkx;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Ljkx;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ljkx;->a:Ljava/lang/Object;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .line 1
    iget v0, p0, Ljkx;->b:I

    .line 2
    .line 3
    const-string v1, "com/google/android/libraries/speech/modeldownload/languagepacks/LanguagePackDownloadSettingsState"

    .line 4
    .line 5
    const-string v2, "LanguagePackDownloadSettingsState.java"

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    check-cast p1, Ljnm;

    .line 10
    .line 11
    sget-object v0, Ljky;->a:Llph;

    .line 12
    .line 13
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Llpe;

    .line 18
    .line 19
    const-string v3, "setBackgroundDownloadCondition"

    .line 20
    .line 21
    const/16 v4, 0x3f

    .line 22
    .line 23
    invoke-interface {v0, v1, v3, v4, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Llpe;

    .line 28
    .line 29
    iget v1, p1, Ljnm;->c:I

    .line 30
    .line 31
    invoke-static {v1}, Ljnl;->b(I)Ljnl;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-nez v1, :cond_0

    .line 36
    .line 37
    sget-object v1, Ljnl;->a:Ljnl;

    .line 38
    .line 39
    :cond_0
    iget-object p0, p0, Ljkx;->a:Ljava/lang/Object;

    .line 40
    .line 41
    check-cast p0, Ljnl;

    .line 42
    .line 43
    iget v1, v1, Ljnl;->e:I

    .line 44
    .line 45
    iget v2, p0, Ljnl;->e:I

    .line 46
    .line 47
    const-string v3, "Updating LanguagePack background download condition from %d -> %d"

    .line 48
    .line 49
    invoke-interface {v0, v3, v1, v2}, Llpe;->x(Ljava/lang/String;II)V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p1}, Lmnz;->toBuilder()Lmns;

    .line 53
    .line 54
    .line 55
    move-result-object p1

    .line 56
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 57
    .line 58
    invoke-virtual {v0}, Lmnz;->isMutable()Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-nez v0, :cond_1

    .line 63
    .line 64
    invoke-virtual {p1}, Lmns;->o()V

    .line 65
    .line 66
    .line 67
    :cond_1
    iget-object v0, p1, Lmns;->b:Lmnz;

    .line 68
    .line 69
    check-cast v0, Ljnm;

    .line 70
    .line 71
    iget p0, p0, Ljnl;->e:I

    .line 72
    .line 73
    iput p0, v0, Ljnm;->c:I

    .line 74
    .line 75
    iget p0, v0, Ljnm;->b:I

    .line 76
    .line 77
    or-int/lit8 p0, p0, 0x1

    .line 78
    .line 79
    iput p0, v0, Ljnm;->b:I

    .line 80
    .line 81
    invoke-virtual {p1}, Lmns;->j()Lmnz;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Ljnm;

    .line 86
    .line 87
    return-object p0

    .line 88
    :cond_2
    check-cast p1, Ljnm;

    .line 89
    .line 90
    iget p1, p1, Ljnm;->c:I

    .line 91
    .line 92
    invoke-static {p1}, Ljnl;->b(I)Ljnl;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-nez p1, :cond_3

    .line 97
    .line 98
    sget-object p1, Ljnl;->a:Ljnl;

    .line 99
    .line 100
    :cond_3
    sget-object v0, Ljnl;->a:Ljnl;

    .line 101
    .line 102
    invoke-virtual {p1, v0}, Ljnl;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_5

    .line 107
    .line 108
    iget-object p0, p0, Ljkx;->a:Ljava/lang/Object;

    .line 109
    .line 110
    check-cast p0, Ljky;

    .line 111
    .line 112
    iget-object p0, p0, Ljky;->b:Landroid/content/Context;

    .line 113
    .line 114
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 115
    .line 116
    .line 117
    move-result-object p0

    .line 118
    const-string p1, "repair_mode_active"

    .line 119
    .line 120
    const/4 v0, 0x0

    .line 121
    invoke-static {p0, p1, v0}, Landroid/provider/Settings$Global;->getInt(Landroid/content/ContentResolver;Ljava/lang/String;I)I

    .line 122
    .line 123
    .line 124
    move-result p0

    .line 125
    if-lez p0, :cond_4

    .line 126
    .line 127
    sget-object p0, Ljnl;->b:Ljnl;

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_4
    sget-object p0, Ljnl;->c:Ljnl;

    .line 131
    .line 132
    :goto_0
    move-object p1, p0

    .line 133
    sget-object p0, Ljky;->a:Llph;

    .line 134
    .line 135
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 136
    .line 137
    .line 138
    move-result-object p0

    .line 139
    check-cast p0, Llpe;

    .line 140
    .line 141
    const-string v0, "getBackgroundDownloadCondition"

    .line 142
    .line 143
    const/16 v3, 0x2f

    .line 144
    .line 145
    invoke-interface {p0, v1, v0, v3, v2}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    check-cast p0, Llpe;

    .line 150
    .line 151
    const-string v0, "Defaulting LP download condition to %s as user has not edited settings."

    .line 152
    .line 153
    invoke-interface {p0, v0, p1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 154
    .line 155
    .line 156
    :cond_5
    return-object p1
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
