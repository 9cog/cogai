.class public final Lepr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lof;


# direct methods
.method public constructor <init>()V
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
.method public final bridge synthetic a(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Loe;

    .line 2
    .line 3
    iget p0, p1, Loe;->a:I

    .line 4
    .line 5
    if-eqz p0, :cond_4

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    const-string v0, "com/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity$1"

    .line 9
    .line 10
    const-string v1, "CaptionsSettingsActivity.java"

    .line 11
    .line 12
    if-eq p0, p1, :cond_3

    .line 13
    .line 14
    const/4 v2, 0x2

    .line 15
    if-eq p0, v2, :cond_4

    .line 16
    .line 17
    const/4 v2, 0x3

    .line 18
    if-eq p0, v2, :cond_2

    .line 19
    .line 20
    const/4 p1, 0x4

    .line 21
    if-eq p0, p1, :cond_1

    .line 22
    .line 23
    const/4 p1, 0x5

    .line 24
    if-eq p0, p1, :cond_0

    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 28
    .line 29
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Llpe;

    .line 34
    .line 35
    const-string p1, "onPresentSurveyFailed"

    .line 36
    .line 37
    const/16 v2, 0x314

    .line 38
    .line 39
    invoke-interface {p0, v0, p1, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    check-cast p0, Llpe;

    .line 44
    .line 45
    const-string p1, "SettingActivity(): Present survey failed"

    .line 46
    .line 47
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :cond_1
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 52
    .line 53
    invoke-virtual {p0}, Llns;->h()Lloq;

    .line 54
    .line 55
    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Llpe;

    .line 58
    .line 59
    const-string p1, "onSurveyRequestFailed"

    .line 60
    .line 61
    const/16 v2, 0x30f

    .line 62
    .line 63
    invoke-interface {p0, v0, p1, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    check-cast p0, Llpe;

    .line 68
    .line 69
    const-string p1, "SettingActivity(): Survey request"

    .line 70
    .line 71
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    return-void

    .line 75
    :cond_2
    invoke-static {p1}, Ldor;->t(Z)V

    .line 76
    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    sget-object p0, Lcom/google/android/apps/miphone/aiai/captions/settingsui/settingsactivity/CaptionsSettingsActivity;->p:Llph;

    .line 80
    .line 81
    invoke-virtual {p0}, Llns;->f()Lloq;

    .line 82
    .line 83
    .line 84
    move-result-object p0

    .line 85
    check-cast p0, Llpe;

    .line 86
    .line 87
    const-string p1, "onSurveyFinished"

    .line 88
    .line 89
    const/16 v2, 0x31e

    .line 90
    .line 91
    invoke-interface {p0, v0, p1, v2, v1}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    check-cast p0, Llpe;

    .line 96
    .line 97
    const-string p1, "SettingActivity(): Survey finished"

    .line 98
    .line 99
    invoke-interface {p0, p1}, Llpe;->s(Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_4
    const/4 p0, 0x0

    .line 104
    invoke-static {p0}, Ldor;->t(Z)V

    .line 105
    .line 106
    .line 107
    return-void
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
