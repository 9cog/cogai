.class public final synthetic Lgui;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lof;


# instance fields
.field public final synthetic a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgui;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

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
.method public final a(Ljava/lang/Object;)V
    .locals 5

    .line 1
    check-cast p1, Loe;

    .line 2
    .line 3
    iget v0, p1, Loe;->a:I

    .line 4
    .line 5
    const/4 v1, -0x1

    .line 6
    if-ne v0, v1, :cond_2

    .line 7
    .line 8
    iget-object p1, p1, Loe;->b:Landroid/content/Intent;

    .line 9
    .line 10
    if-eqz p1, :cond_2

    .line 11
    .line 12
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-string v1, "picker_result_action"

    .line 23
    .line 24
    const/4 v2, 0x0

    .line 25
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    const-string v2, "selected_language_name"

    .line 34
    .line 35
    const-string v3, ""

    .line 36
    .line 37
    invoke-virtual {v1, v2, v3}, Landroid/os/Bundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    const-string v2, "selected_language_pack_size"

    .line 42
    .line 43
    const-wide/16 v3, 0x0

    .line 44
    .line 45
    invoke-virtual {p1, v2, v3, v4}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    .line 46
    .line 47
    .line 48
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    const/4 v2, 0x1

    .line 53
    xor-int/2addr p1, v2

    .line 54
    invoke-static {p1}, Lhgz;->T(Z)V

    .line 55
    .line 56
    .line 57
    if-eq v0, v2, :cond_1

    .line 58
    .line 59
    const/4 p1, 0x2

    .line 60
    if-eq v0, p1, :cond_0

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    iget-object p0, p0, Lgui;->a:Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;

    .line 64
    .line 65
    invoke-virtual {p0, v1}, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->r(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_1
    sget-object p0, Lcom/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity;->q:Llph;

    .line 70
    .line 71
    invoke-virtual {p0}, Llns;->c()Lloq;

    .line 72
    .line 73
    .line 74
    move-result-object p0

    .line 75
    check-cast p0, Llpe;

    .line 76
    .line 77
    const-string p1, "setAsDefaultTargetLanguage"

    .line 78
    .line 79
    const/16 v0, 0x141

    .line 80
    .line 81
    const-string v2, "com/google/android/apps/miphone/aiai/translate/settings/settingsui/captions/LiveCaptionLanguagePortalActivity"

    .line 82
    .line 83
    const-string v3, "LiveCaptionLanguagePortalActivity.java"

    .line 84
    .line 85
    invoke-interface {p0, v2, p1, v0, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    check-cast p0, Llpe;

    .line 90
    .line 91
    const-string p1, "setAsDefaultTargetLanguage() %s"

    .line 92
    .line 93
    invoke-interface {p0, p1, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 94
    .line 95
    .line 96
    :cond_2
    :goto_0
    return-void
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
